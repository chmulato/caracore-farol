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
  rede, internet ou roteador configurado.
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

O núcleo Java deste repositório é comum às duas pontas: ele não abre janela, não
envia SMS e não disca. Os aplicativos consomem os contratos abaixo.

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
- Mensagem de terceiro é ignorada na coleta.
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

## 10. Contribuição e registro

- DCO obrigatório (`git commit -s`) a partir de 2026-12-13, conforme
  [CONTRIBUTING.md](CONTRIBUTING.md).
- Todo arquivo de código leva o cabeçalho SPDX e o copyright exigidos.
- Decisões e entregas datadas ficam em [docs/REGISTRO.md](docs/REGISTRO.md).
- Roadmap: 2026 (base e testes), 2027 (aplicativos em aparelho real) e 2028
  (consolidação e homologação pública). Datas são alvo de trabalho, não promessa
  de release.
