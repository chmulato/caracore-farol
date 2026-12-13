# CaraCore Farol — especificação técnica

Documento técnico da oficina aberta até 2028. Para a visão para leigos, volte ao
[README.md](README.md). O histórico datado fica em
[docs/REGISTRO.md](docs/REGISTRO.md).

## 1. Escopo e estado

O **CaraCore Farol** unifica três frentes da Cara Core Informática:

| Frente | Papel original | Papel no Farol |
| --- | --- | --- |
| **Eco** | varredura e presença local | leitura do rádio local no Android |
| **Gasparzinho** | ponte móvel com o aparelho | SMS nativo e enlace com o desktop |
| **Gaspar** | painel de desktop | correio de rastreio, base local e HUD |

- Licença: `GPL-3.0-or-later`, com DCO (`git commit -s`) a partir de
  2026-12-13.
- Horizonte de trabalho: **2028**.
- Estado desta base: núcleo Java 21 testado. Os aplicativos Android e desktop
  ainda não foram publicados; nada neste documento deve ser lido como binário
  disponível.

## 2. Zero hardware extra

- Smartphone **Android padrão**: SMS nativo, Bluetooth e Wi-Fi.
- Desktop **Windows 10/11** ou **Linux**.
- Enlace pelo perfil serial Bluetooth clássico (**RFCOMM / SPP**), após um
  pareamento único feito pelo usuário. É o mesmo perfil usado por teclados e
  impressoras Bluetooth.
- Sem placa adicional, dongle USB, modem ou roteador Wi-Fi dedicado.
- A varredura Wi-Fi usa o rádio do próprio celular; não exige associação a uma
  rede, internet ou roteador configurado. O que essa varredura entrega, e o que
  ela não entrega, está na seção 9.3.
- O rastreio **SMTP/IMAP fora de banda** é a segunda via: roda fora do caminho
  crítico da ponte e não depende do Bluetooth para existir.

## 3. Arquitetura

```text
+--------------------------------+
|  Smartphone Android            |
|  - varredura de radio local    |
|  - SMS nativo                  |
|  - ponte Bluetooth RFCOMM/SPP  |
+---------------+----------------+
                |
                |  Bluetooth pareado (SPP, stream)
                v
+--------------------------------+
|  Desktop Windows/Linux         |
|  - canal SPP pareado           |
|  - rastreador SMTP/IMAP        |
|  - persistencia SQLite WAL     |
|  - HUD com feixe Azul/Amarelo/ |
|    Vermelho e protetor de tela |
+--------------------------------+
```

| Camada | Responsabilidade |
| --- | --- |
| **Android** | varredura de rádio local, SMS nativo e ponte RFCOMM/SPP |
| **Desktop** | recebe o stream pareado, opera o correio assíncrono fora de banda, persiste em SQLite WAL e desenha a camada visual/HUD |

Os pacotes `ponte`, `correio` e `comum` são portáveis entre desktop e Android:
não abrem janela, não enviam SMS e não discam. Os pacotes `hud` e `persistencia`
são, hoje, **só de desktop**: o HUD usa Java2D (`java.awt`) e a base usa JDBC
(`sqlite-jdbc`), que não existem no Android. No Android, o HUD pede renderer
próprio (Canvas/Compose) e a persistência pede Room/SQLite; os contratos de
quadro, de correio e de CRC continuam os mesmos.

## 4. Contratos implementados

### 4.1 Ponte Bluetooth SPP

Um quadro por linha, ASCII, terminado em `\n`:

```text
FAROL/1|TIPO|ID|QUANDO_MS|CRC32|CORPO_BASE64
```

- `TIPO`: `SMS`, `PING`, `ACK` ou `EVENTO`.
- `ID`: `[A-Za-z0-9._-]{1,64}`; também é a chave de idempotência.
- `QUANDO_MS`: instante em milissegundos, positivo.
- `CRC32`: oito dígitos hexadecimais sobre o cabeçalho e o corpo em Base64.
- `CORPO_BASE64`: texto UTF-8 em Base64, até 2.048 bytes antes da codificação.

Quadro com CRC divergente, cabeçalho desconhecido, tipo inválido ou campo
faltando é recusado. O CRC32 protege contra corrupção de linha; **não é
autenticação** — a confiança vem do pareamento Bluetooth.

### 4.2 Correio de rastreio (SMTP/IMAP)

O assunto carrega o marcador; o corpo leva o texto:

```text
FAROL/1/TIPO/ID/QUANDO_MS/CRC32
```

- O prefixo reconhecido é `FAROL/1/`.
- O CRC32 cobre `FAROL/1/TIPO/ID/QUANDO_MS`.
- Mensagem de terceiro é ignorada na coleta por não casar com o marcador. O
  marcador, porém, não é autenticado: quem tiver acesso à caixa postal e
  conhecer o formato pode forjar um evento. A confiança do correio é a da conta
  de e-mail; um HMAC por instalação é evolução prevista, ainda não implementada.
- O transporte fica atrás da interface `CanalDeCorreio` (`enviar` e `receber`),
  de modo que SMTP e IMAP sejam trocáveis sem mudar o protocolo.

### 4.3 Persistência SQLite WAL

`BaseFarol` abre um arquivo SQLite local com:

```sql
PRAGMA journal_mode=WAL;
PRAGMA synchronous=NORMAL;
PRAGMA busy_timeout=5000;
```

Esquema:

```sql
CREATE TABLE eventos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    identificador TEXT NOT NULL UNIQUE,
    tipo TEXT NOT NULL,
    estado TEXT NOT NULL,
    quando_ms INTEGER NOT NULL,
    corpo TEXT NOT NULL
);
CREATE INDEX idx_eventos_quando ON eventos (quando_ms DESC, id DESC);
```

- `INSERT OR IGNORE` + `UNIQUE` tornam o reenvio idempotente.
- Leitura ordenada por instante e, em empate, pelo registro mais novo.
- A base de produção mora no aparelho/computador do usuário. Este repositório
  nunca versiona base real, `-wal` ou `-shm`.
- O arquivo deve ficar em disco local. Pasta sincronizada (OneDrive, Dropbox) ou
  compartilhamento de rede quebra as garantias do WAL, porque `-wal` e `-shm`
  dependem de memória compartilhada e de bloqueio de arquivo confiáveis.

## 5. HUD e protetor de tela

| Estado | Cor | RGB | Uso |
| --- | --- | --- | --- |
| `AZUL` | azul | `#1565C0` | enlace saudável, sem pendência |
| `AMARELO` | amarelo | `#F9A825` | fila ou enlace instável |
| `VERMELHO` | vermelho | `#C62828` | ponte perdida ou erro que exige ação |

- O feixe gira em passos padrão de **12°** (30 quadros por volta).
- O pintor Java2D desenha fundo `#0B132B`, feixe com abertura de **36°**, raio de
  **0,42** do menor lado e núcleo de **0,05**.
- O protetor de tela ativa após **120 s** de inatividade e reinicia a contagem a
  cada interação.
- A renderização é testada em imagem `BufferedImage` headless, sem abrir janela.

## 6. Base implementada

Requisitos: **JDK 21** e **Maven 3.9+**.

```bash
mvn test
```

| Pacote | Conteúdo |
| --- | --- |
| `br.com.caracore.farol.hud` | estados, cores, feixe, protetor de tela e pintor Java2D |
| `br.com.caracore.farol.ponte` | envelope, tipos e codificador SPP |
| `br.com.caracore.farol.correio` | marcador, canal e rastreador SMTP/IMAP |
| `br.com.caracore.farol.persistencia` | evento e base SQLite WAL |
| `br.com.caracore.farol.comum` | CRC32 hexadecimal |

A suíte cobre 28 casos: HUD e renderização, ida e volta do quadro SPP com UTF-8,
recusa de quadro adulterado, envio e coleta de correio e SQLite WAL real em
diretório temporário.

## 7. Endereços públicos e CDNs (sem DNS próprio)

Ainda **não existe DNS dedicado** do Farol (por exemplo,
`farol.caracore.com.br` não está configurado). Até essa decisão, use os
endereços padrão abaixo:

| Uso | Endereço |
| --- | --- |
| Página do projeto (GitHub Pages) | <https://chmulato.github.io/caracore-farol/> |
| Mascote na página | <https://chmulato.github.io/caracore-farol/assets/mascote-farol.svg> |
| Repositório | <https://github.com/chmulato/caracore-farol> |
| Git (clone) | <https://github.com/chmulato/caracore-farol.git> |
| Arquivo bruto (GitHub) | <https://raw.githubusercontent.com/chmulato/caracore-farol/master/assets/mascote-farol.svg> |
| CDN alternativa (jsDelivr) | <https://cdn.jsdelivr.net/gh/chmulato/caracore-farol@master/assets/mascote-farol.svg> |
| Vitrine/downloads | <https://download.caracore.com.br> |
| Site institucional | <https://www.caracore.com.br> |

Enquanto não houver etiqueta de versão, os endereços apontam para a branch
`master`, que é móvel. Para cache imutável, troque `master` pela etiqueta
`@vX.Y.Z` quando ela existir. Se um DNS próprio for aprovado, ele entra apenas
nesta seção.

A página é publicada pelo GitHub Pages a partir de `master`/`docs`, sem `CNAME`
e sem domínio próprio. Para não depender de CDN externo, o mascote usado pela
página é uma cópia idêntica do vetor: `docs/assets/mascote-farol.svg`.

Uso em HTML:

```html
<img src="https://raw.githubusercontent.com/chmulato/caracore-farol/master/assets/mascote-farol.svg"
     alt="CaraCore Farol" width="180">
```

## 8. Mascote e marca

- Arquivo: [`assets/mascote-farol.svg`](assets/mascote-farol.svg), vetorial e sem
  dependência externa.
- Cabeçalho SPDX `GPL-3.0-or-later` e copyright da Cara Core Informática.
- As cores do mascote são as mesmas do HUD (`#1565C0`, `#F9A825`, `#C62828`).
- **CaraCore Farol** é denominação própria, sem vínculo com personagens,
  empresas ou marcas de terceiros. A GPL cobre o arquivo vetorial; a marca, o
  nome e a identidade visual permanecem reservados.

## 9. Segurança, privacidade e limites

- **Local-first:** não há conta, nuvem obrigatória ou telemetria no desenho.
- O SMS e os eventos ficam no aparelho do usuário; a base real não entra no
  repositório.
- O CRC32 é integridade de linha, não assinatura. A proteção do enlace depende
  do pareamento Bluetooth e do controle físico dos aparelhos.
- O rastreio por e-mail é fora de banda e opcional; o conteúdo sai da máquina
  apenas quando o usuário configura esse canal.
- O projeto está em base inicial: não há binário, instalador ou homologação de
  aparelho físico nesta etapa.

### 9.1 Limites do Android

O aplicativo Android ainda não existe; estes são os limites que o desenho
precisa respeitar:

- **Permissões em tempo de execução:** `BLUETOOTH_SCAN` e `BLUETOOTH_CONNECT`
  (Android 12+), `NEARBY_WIFI_DEVICES` e `POST_NOTIFICATIONS` (Android 13+).
  Ler SMS exige `READ_SMS`/`RECEIVE_SMS`; enviar exige `SEND_SMS`.
- **Segundo plano:** Android 14+ exige serviço em primeiro plano com tipo
  `connectedDevice` e a permissão `FOREGROUND_SERVICE_CONNECTED_DEVICE`, além
  de uma das permissões de Bluetooth. Sem isso, o enlace cai com a tela apagada.
- **Doze e economia de bateria:** o sistema e as camadas de fabricante podem
  suspender o processo. O guia de primeira execução precisa pedir dispensa de
  otimização de bateria e ensinar como reverter.
- **Reconexão:** o enlace pode cair ao sair do alcance, ao trocar de rede ou
  após suspensão. O cliente deve reconectar com espera crescente (backoff) e
  tratar soquete obsoleto; não se promete "pareou e está pronto" sem esse
  mecanismo.
- **Tela apagada:** há relatos de enlace bloqueado com a tela desligada mesmo
  com serviço em primeiro plano; o teste em aparelho real precisa cobrir isso.
- **Fabricantes:** gerenciadores de bateria agressivos exigem whitelist manual;
  a matriz de homologação deve listar os modelos testados.

### 9.2 SMS e correio

- **SMS:** o Farol lê o chip do usuário e não envia disparo em massa. Enviar SMS
  tem custo por mensagem, depende do plano e da operadora, e chips pessoais
  podem ser limitados por antispam. Desde 11/2026 a Anatel endureceu a
  rastreabilidade e o bloqueio de SMS; o desenho mantém o Bluetooth como via
  principal e o SMS apenas como fonte de eventos.
- **Google Play:** as permissões de SMS são restritas a aplicativos que sejam o
  handler padrão de SMS ou se enquadrem em isenções. A distribuição prevista é
  por download direto (APK), o que evita essa regra, mas exige guia de
  instalação e de atualização.
- **Correio:** SMTP/IMAP exigem conta configurada, com senha de app ou OAuth2
  conforme o provedor, e podem sofrer filtro antispam, atraso e bloqueio. O
  conteúdo sai do aparelho quando o canal é ativado. O marcador `FAROL/1` não é
  autenticado (ver 4.2).

### 9.3 Wi-Fi

- O Android entrega a lista de redes visíveis, não captura de quadros: não há
  modo monitor nem visão de aparelhos que não se anunciam.
- Varreduras são limitadas: cerca de quatro por 2 minutos em primeiro plano e
  uma a cada 30 minutos em segundo plano. O desenho deve varrer por intervalo,
  não continuamente.
- MACs de redes e de aparelhos são aleatórios; "movimento" só pode ser inferido
  por variação de sinal ou por sensores do próprio celular. O Eco lê o que o
  Android permite — não é radar.

### 9.4 Disco local para a base

- O SQLite em WAL exige sistema de arquivos local. Em pasta sincronizada
  (OneDrive, Dropbox) ou compartilhamento de rede, `-wal` e `-shm` não têm as
  garantias de memória compartilhada e de bloqueio; a base pode corromper.
- O instalador e o guia devem recusar ou avisar quando o caminho escolhido for
  sincronizado.

## 10. Contribuição e registro

- DCO obrigatório (`git commit -s`) a partir de 2026-12-13, conforme
  [CONTRIBUTING.md](CONTRIBUTING.md).
- Todo arquivo de código leva o cabeçalho SPDX e o copyright exigidos.
- Decisões e entregas datadas ficam em [docs/REGISTRO.md](docs/REGISTRO.md).
- Roadmap: 2026 (base e testes), 2027 (aplicativos em aparelho real) e 2028
  (consolidação e homologação pública). Datas são alvo de trabalho, não promessa
  de release.
