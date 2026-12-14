# CaraCore Farol — especificação técnica

Documento técnico da oficina aberta até 2028. Para a visão para leigos, volte ao
[README.md](README.md). O histórico datado fica em
[docs/REGISTRO.md](docs/REGISTRO.md) e o plano de desenvolvimento, com fases,
telas-alvo e critérios de pronto, fica em
[docs/PLANO_DESENVOLVIMENTO.md](docs/PLANO_DESENVOLVIMENTO.md). A memória aberta
e portável do projeto — fronteiras, matriz de protocolos e regras de trabalho
para qualquer pessoa, ferramenta ou agente — fica em [AGENTS.md](AGENTS.md).

## 1. Escopo e estado

O **CaraCore Farol** é uma dupla: uma perna móvel no Android e uma perna fixa no
desktop, ligadas em modelo **ponto a ponto (peer-to-peer / P2P) local-first**:
o par Vagalume ↔ Farol é direto, sem servidor central da Cara Core. O único
apoio externo é opcional e usa a conta de e-mail do próprio usuário.

| Lado | Nome | Papel | Base técnica | Estado |
| --- | --- | --- | --- | --- |
| **Android** | **Vagalume** | perna móvel; reúne **Eco + Gasparzinho** | módulo **Java** no Gradle, com SMS nativo, varredura BLE/Wi-Fi e socket/ponte serial Bluetooth **RFCOMM / SPP** | módulo Java compila e testa; aplicativo ainda não publicado |
| **Desktop** | **Farol** | perna fixa; reúne **Gaspar + HUD** | receptor Bluetooth **RFCOMM / SPP**, rastreador assíncrono de correio fora de banda (transporte **SMTP/IMAP previsto**), persistência **SQLite WAL** e HUD/protetor de tela | núcleo Java 21 sob Gradle implementado e testado; aplicativo desktop não publicado |

As frentes originais continuam rastreáveis:

| Frente | Papel original | Onde vive agora |
| --- | --- | --- |
| **Eco** | varredura e presença local | leitura de rádio do **Vagalume** |
| **Gasparzinho** | ponte móvel com o aparelho | SMS nativo e enlace do **Vagalume** |
| **Gaspar** | painel de desktop | correio, base local e HUD do **Farol** |

- Licença: `GPL-3.0-or-later`, com DCO (`git commit -s`) a partir de
  2026-12-13.
- Horizonte de trabalho: **2028**.
- Estado desta base: as duas frentes são **Java**, compiladas pelo mesmo build
  **Gradle multi-projeto**. O núcleo do Farol tem 28 testes; o módulo do
  Vagalume compila e testa em Java puro, sem Android SDK. **Nenhum aplicativo
  Android ou desktop foi publicado**; o aplicativo Android completo continua
  desenho-alvo. Nada neste documento deve ser lido como binário disponível.

## 2. Zero hardware extra

- **Ponto a ponto (peer-to-peer / P2P) local-first:** o par direto é o
  Vagalume (Android) ↔ Farol (desktop), pelo Bluetooth clássico RFCOMM / SPP.
  Não há servidor central proprietário; o correio do próprio usuário é apoio
  opcional para atravessar redes e NATs.
- **Zero hardware externo:** nenhum acessório do projeto é necessário; o
  Vagalume usa os rádios do celular e o Farol usa o Bluetooth do computador.
- **Vagalume (Android):** smartphone padrão, com SMS nativo pelo chip,
  Bluetooth e Wi-Fi. O código da frente móvel é **Java**, no módulo `android/`
  do mesmo build, sem placa, dongle, modem ou roteador Wi-Fi dedicado.
- **Farol (Desktop):** Windows 10/11 ou Linux com Bluetooth; o projeto não pede
  hardware adicional. O rádio do próprio computador faz o enlace.
- Enlace pelo perfil serial Bluetooth clássico (**RFCOMM / SPP**), após um
  pareamento único feito pelo usuário. É o mesmo perfil usado por teclados e
  impressoras Bluetooth.
- **Enlace bidirecional:** o perfil serial é um canal duplex, e o contrato da
  dupla usa os dois sentidos. O Vagalume sobe `EVENTO`/`SMS`; quem recebe desce
  `ACK` com o mesmo `identificador`; `PING` pode ser iniciado por qualquer lado.
  Nada disso acopla a dupla a regra de negócio de terceiros: continua P2P
  local-first, sem servidor central.
- A varredura **BLE/Wi-Fi** usa o rádio do próprio celular; não exige
  associação a uma rede, internet ou roteador configurado. O que essa varredura
  entrega, e o que ela não entrega, está na seção 9.3.
- O rastreio por **correio fora de banda** (transporte SMTP/IMAP previsto) é a
  segunda via do Farol: roda fora do caminho crítico da ponte, não depende do
  Bluetooth para existir e serve para atravessar redes/NATs quando o enlace
  direto não alcança — sempre pela conta de e-mail do próprio usuário, nunca por
  servidor da Cara Core.

## 3. Arquitetura

```text
+--------------------------------------+
| Vagalume (Android)                   |
| Java (Gradle)                        |
| - SMS nativo                         |
| - varredura BLE/Wi-Fi                |
| - socket/ponte RFCOMM/SPP            |
+------------------+-------------------+
                   |
                   | Bluetooth pareado (SPP, stream duplex nos dois sentidos)
                   v
+--------------------------------------+
| Farol (Desktop)                      |
| Windows 10/11 ou Linux               |
| - receptor/emissor RFCOMM/SPP        |
| - rastreador de correio fora de banda |
| - persistencia SQLite WAL            |
| - HUD e protetor de tela             |
|   Azul/Amarelo/Vermelho              |
+--------------------------------------+
```

| Lado | Tecnologia prevista | Responsabilidade |
| --- | --- | --- |
| **Android — Vagalume** | Java no Gradle; SMS nativo; varredura BLE/Wi-Fi; socket/ponte serial Bluetooth RFCOMM/SPP **duplex** | ler o que o Android permite, conversar com o SMS do chip, enviar eventos pela ponte pareada e tratar `PING`/`ACK` no sentido inverso |
| **Desktop — Farol** | núcleo Java 21; transceptor RFCOMM/SPP; correio fora de banda (SMTP/IMAP previsto); SQLite WAL; HUD Java2D | receber e responder no stream pareado, operar o correio assíncrono nos dois sentidos, persistir e desenhar a camada visual |

Os pacotes `ponte`, `correio` e `comum` são portáveis entre desktop e Android:
não abrem janela, não enviam SMS e não discam. Os pacotes `hud` e `persistencia`
são, hoje, **só de desktop**: o HUD usa Java2D (`java.awt`) e a base usa JDBC
(`sqlite-jdbc`), que não existem no Android. No Android, o HUD pede renderer
próprio (Canvas/Compose) e a persistência pede Room/SQLite; os contratos de
quadro, de correio e de CRC continuam os mesmos.

O transporte da dupla é Bluetooth **clássico** RFCOMM/SPP. A varredura BLE é
apenas leitura de anúncios próximos; não é o canal que leva os quadros.

### 3.1 Arranjo do repositório

O repositório separa as duas pernas e mantém a governança na raiz:

| Caminho | Conteúdo |
| --- | --- |
| raiz | `LICENSE`, `CONTRIBUTING.md`, `AGENTS.md`, `README.md`, `README_nerd.md`, `docs/`, `assets/`, `.gitignore`, `settings.gradle`, `build.gradle` e o wrapper (`gradlew`, `gradlew.bat`, `gradle/`) |
| `desktop/` | módulo Gradle do **Farol**: `build.gradle`, `src/main/java` e `src/test/java`; `./gradlew test` na raiz monta este módulo |
| `android/` | módulo Gradle do **Vagalume** em Java (`java-library`): `build.gradle`, `src/main/java` e `src/test/java`; compila e testa sem Android SDK |

O módulo desktop mantém os 23 arquivos Java com SPDX e os 28 testes; o módulo
android soma duas fontes Java com SPDX e 1 teste. O aplicativo Android completo
continua desenho-alvo.

### 3.2 Matriz oficial de protocolos abertos

A dupla só se comunica por **padrões abertos**, sem aprisionamento a fornecedor.
A matriz abaixo é a referência do projeto (espelho navegável em `AGENTS.md`); a
numeração de camada é também a ordem de dependência do desenho.

| Camada | Protocolo | Padrão | Estado na base |
| --- | --- | --- | --- |
| **1 — enlace local direto** | Bluetooth clássico **RFCOMM / SPP**, canal pareado Android ↔ PC | perfil serial Bluetooth (RFCOMM carrying SPP) | **contrato implementado** em `ponte/` (`EnvelopePonte`, `CodificadorSpp`, `TipoDeMensagem`, `QuadroInvalidoException`); socket e pareamento reais são Fase 2 |
| **1 — enlace local direto (mesma LAN)** | **TCP** direto + descoberta por **mDNS / DNS-SD** | RFC 6762 e RFC 6763 | **previsto** — nenhum código de rede LAN nesta base |
| **2 — travessia WAN fora de banda** | **SMTPS** (envio) + **IMAPS** (recepção/monitoramento) da conta do usuário | SMTP (RFC 5321) via SUBMISSION (RFC 6409) com TLS; IMAP (RFC 3501) com IDLE (RFC 2177) com TLS | **contrato implementado, transporte não**: `correio/` tem marcador, interface e rastreador; não há cliente SMTP/IMAP |
| **3 — contingência de última milha** | **SMS nativo** pelo modem do próprio celular | 3GPP **TS 23.040** (SMS sobre GSM), API de telefonia do Android | **previsto** — o tipo `SMS` existe no envelope; nenhuma rotina de telefonia escrita |

O **envelope é único** e independente do meio: `tipo` (`SMS`, `PING`, `ACK`,
`EVENTO`), `identificador` (`[A-Za-z0-9._-]{1,64}`, chave de idempotência),
`quandoMillis` (instante positivo) e `corpo` (UTF-8 até 2.048 bytes). Cada
transporte apenas o serializa: linha `FAROL/1|TIPO|ID|QUANDO_MS|CRC32|CORPO_BASE64`
no SPP, assunto `FAROL/1/TIPO/ID/QUANDO_MS/CRC32` no correio e resumo curto com o
mesmo `ID` no SMS — o orçamento de 140 octetos por segmento (160 caracteres
GSM-7 ou 70 UCS-2, ~459 GSM-7 em 3 segmentos concatenados) obriga a contingência
a transportar resumo, nunca o corpo cheio. Nenhum transporte carrega regra de
negócio de aplicativos clientes: a dupla é plano de transporte e sinalização e
devolve o envelope limpo a quem consome.

### 3.3 Camada de consumidores: PDV, Ink Agenda, Hub e CSO Transportes

A infraestrutura foi desenhada para servir **quatro produtos da casa** sem que
nenhum deles entre no protocolo. O produto aparece **só** como texto livre dentro
de `corpo` (até 2.048 bytes, resumido na contingência por SMS) e como
`identificador` escolhido por ele — a integração é **por chamada à interface**,
não por campo novo. As frentes F1–F4 e o critério de pronto de cada uma estão na
seção 4.1 de [docs/PLANO_DESENVOLVIMENTO.md](docs/PLANO_DESENVOLVIMENTO.md).

| Produto | Capacidade agregada que o faz escolher a dupla | Frente | Estado |
| --- | --- | --- | --- |
| **CaraCore PDV** (caixa local-first) | fila local resiliente a queda de rede/internet, sinalização discreta na tela sem interromper a venda, contingência fora de banda/SMS, zero hardware extra no balcão | F1, F3 | oferta descrita; adaptador **fora** deste repositório |
| **Ink Agenda** (agenda + financeiro) | avisos e alertas locais sem nuvem paga, operação discreta em equipe de ~10 pessoas, tolerância a oscilação de rede no estúdio, isolamento total dos dados de cliente e cobrança | F1, F3 | idem |
| **CaraCore Hub** (guarda-pacotes / PUDO) | despacho rápido de aviso de chegada, confirmação de retorno por `ACK`/`PING` para fechar dúvida no balcão ou portaria, travessia por correio atrás de NAT/firewall, operação local sem central proprietária | F1, F2, F3 | idem |
| **CaraCore CSO Transportes** (entrega) | canal direto base ↔ celular do entregador, contingência por SMS nativo (3GPP **TS 23.040**) em área de sombra sem dados móveis, leitura visual imediata do estado (Azul/Amarelo/Vermelho) na base | F1, F2, F3 | idem |

O que **não** trafega: item de venda, valor, cupom, nome de cliente, compromisso,
código de rastreio, morador, placa, rota, frete ou carga. A cor do feixe descreve
o **enlace** (Azul saudável, Amarelo negociando ou alternando rota, Vermelho
contingência/alerta), nunca estado de negócio. Nenhum dos quatro produtos está
neste repositório, nenhum é requisito de build, e a dupla continua P2P
local-first: sem servidor central da casa, sem conta obrigatória, sem telemetria
para fora.

### 3.4 Vantagem principal por produto e escopo enxuto

A §3.3 diz o que a dupla **oferece**; aqui entra **uma** vantagem por produto — o
motivo objetivo de usar a dupla em cada casa — e a régua que impede o produto de
inchar. Tabela com ensaio e detalhes na seção 4.3 de
[docs/PLANO_DESENVOLVIMENTO.md](docs/PLANO_DESENVOLVIMENTO.md).

| Produto | A vantagem principal | Ensaio medível que a prova |
| --- | --- | --- |
| **CaraCore PDV** | caixa que não trava quando a rede cai, com o estado do enlace ao celular sinalizado no computador sem atrapalhar a venda | venda simulada com rede e enlace em queda: nada perdido, nenhum diálogo sobre a venda |
| **Ink Agenda** | avisos locais e discretos sem nuvem paga, para equipe de ~10 pessoas com agenda e financeiro no próprio ambiente | aviso com a internet desligada; sem janela ativa, sem som, sem trocar de tela |
| **CaraCore Hub** | aviso de chegada com retorno de confirmação, reduzindo a dúvida no balcão, condomínio ou ponto de retirada | `ACK` com o mesmo `identificador` e reentrega que não gera segunda anotação |
| **CaraCore CSO Transportes** | elo direto entre base e celular de quem está na rua, com contingência por SMS nativo quando a internet móvel falha | sinal em área de sombra sem dados móveis, com a cor correta na base |

- **Escopo enxuto:** recurso novo precisa apontar para uma das quatro vantagens ou
  para uma frente F1–F4 (F4 é a frente de dependências); sem isso, fica fora do
  escopo até 2028. Onde este arquivo fala de código de produto — laço automático,
  fila, transporte — o recorte continua sendo **F1–F3**, porque F4 não gera
  código de produto.
- **Agnosticismo preservado:** vantagem de produto não entra no envelope, na base
  `eventos`, no assunto do correio nem nas telas da dupla — que seguem tratando de
  enlace, pareamento, histórico e contingência.
- **Etapa:** esta é a fixação das **vantagens de negócio**. A etapa seguinte grava
  as **regras tecnológicas de construção** (assinatura que o consumidor chama,
  teste por vantagem, portão anti-regressão, ordem das ondas). Nada disso existe
  ainda em código: censo dos tokens de fila, gerador de identificador e laço
  automático = **0 ocorrências** em `desktop/src` e `android/src` (ver §4.4).

## 4. Contratos implementados

As seções 4.1 e 4.2 detalham as camadas 1 e 2 da matriz da seção 3.2. As camadas
sem código hoje (TCP/mDNS na LAN e SMS nativo) têm contrato definido aqui e
implementação prevista no plano, com fase e critério de pronto.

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

O mesmo quadro trafega **nos dois sentidos** do enlace — o perfil serial é duplex
e o `CodificadorSpp` é simétrico (`codificar`, `decodificar`, `decodificarLote`):

| Tipo | Direção | Uso |
| --- | --- | --- |
| `EVENTO` | Vagalume → Farol | fato observado que entra na base local |
| `SMS` | Vagalume → Farol | evento lido no chip do aparelho do usuário |
| `PING` | Vagalume ↔ Farol | sonda de enlace; qualquer ponta pode iniciar |
| `ACK` | receptor → emissor | confirmação com o **mesmo** `identificador` do quadro confirmado |

A confirmação é por envelope, não por conexão: reentrega em qualquer camada não
duplica evento porque o `identificador` é a chave de idempotência da base. O
laço automático de resposta (`PING` → `ACK` sem intervenção) ainda não tem
código: é trabalho da Fase 2 do plano.

Quadro com CRC divergente, cabeçalho desconhecido, tipo inválido ou campo
faltando é recusado. O CRC32 protege contra corrupção de linha; **não é
autenticação** — a confiança vem do pareamento Bluetooth.

### 4.2 Correio de rastreio (SMTP/IMAP previsto)

O correio é a via **ponto a ponto (peer-to-peer / P2P) local-first** de apoio:
a conversa continua entre o **Vagalume** e o **Farol**, sem servidor central
proprietário. Quando o alcance direto do Bluetooth clássico (RFCOMM / SPP) não
basta, o e-mail da conta do próprio usuário atravessa redes e NATs como segunda
via.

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
- O núcleo atual implementa o marcador, o protocolo e o `RastreadorCorreio`
  sobre a interface `CanalDeCorreio` (`enviar` e `receber`). Os dois métodos
  existem porque o canal de apoio também é **bidirecional**: a ponta que fala
  envia o envelope marcado e a que atende coleta e filtra; `ACK` viaja pelo mesmo
  caminho com o mesmo `identificador`. O transporte
  **SMTP/IMAP é previsto atrás dessa interface e ainda não está implementado**;
  não há cliente de rede de e-mail nesta base.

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

### 4.4 Fronteira do consumidor: o que o produto recebe

Superfície real em `ebc0166` (medida no código, com os 29 casos verdes):

| Entrega | Assinatura existente | Para que serve ao produto |
| --- | --- | --- |
| envelope limpo | `record EnvelopePonte(TipoDeMensagem tipo, String identificador, long quandoMillis, String corpo)` | o fato bruto, sem nenhum campo de PDV, agenda, encomenda ou frota |
| confirmação de gravação | `boolean BaseFarol.registrar(EventoFarol)` | `true` = gravou agora, `false` = reentrega do mesmo `identificador`: o produto sabe se duplicou |
| consulta | `List<EventoFarol> ultimos(int limite)`, `long total()`, `String modoDeJornal()` | histórico e contagem para a própria tela do consumidor |
| estado do enlace | `enum EstadoDoFarol { AZUL, AMARELO, VERMELHO }` + `CoresDoFarol.corDo` | sinal visual do **enlace**, não do negócio |
| correio fora de banda | `interface CanalDeCorreio { enviar(EnvelopeDeCorreio); receber(); }` + `RastreadorCorreio.enviar/coletar/sincronizar` | segunda via pela conta do usuário |

Previsto (nome de classe **proposto**, ainda não existe): `ponte/RoteadorDeEnvelopes`
— laço que grava, devolve `ACK` com o mesmo `identificador` e atende `PING` —,
`persistencia/FilaDeReenvio` com `PENDENTE`/`ENVIADO`/`CONFIRMADO`, teto de
tentativas e escolha de rota, e `ponte/GeradorDeIdentificador`. O censo em
`desktop/src` e `android/src` para `UUID`, `ThreadLocalRandom`, `tentativa`,
`backoff`, `reenvio`, `PENDENTE`, `CONFIRMADO` é **0 ocorrência**, então nada
disso pode ser descrito como implementado.

### 4.5 Regras tecnológicas por vantagem (R1–R4)

A especificação traduz as quatro vantagens em construção verificável: **assinatura
chamada**, **teste nomeado**, **portão medido**. Tabela completa, justificativas e
ordem das ondas (O-1…O-4) estão na seção 4.4 de `docs/PLANO_DESENVOLVIMENTO.md`;
`AGENTS.md` §4.3 guarda o resumo. Medido em `3da744e`.

| Regra | Assinatura que o consumidor chama | Teste que prova | Portão |
| --- | --- | --- | --- |
| **R1** PDV | existe: `boolean BaseFarol.registrar(EventoFarol)`; proposto: `FilaDeReenvio.oferecer(EnvelopePonte)`, `Optional<EnvelopePonte> FilaDeReenvio.proxima(Rota, long agoraMs)` | `FilaDeReenvioTest.oferecerSemRotaDisponivelNadaSePerde`, `RoteadorDeEnvelopesTest.reentregaDoMesmoIdentificadorNaoDuplica` | banco **real** em `@TempDir` (mesma régua de `BaseFarolTest`), mínimo 29 casos, `:desktop:runtimeClasspath` = 1 módulo |
| **R2** Ink Agenda | existe: `EstadoDoFarol`, `CoresDoFarol.corDo`, `PintorDoFarol.pintar(Graphics2D, HudDoFarol, int, int)`; proposto: `EstadoDoFarol MaquinaDeCores.avaliar(FatosDoEnlace)` | `MaquinaDeCoresTest.silencioAcimaDoLimiteVaiAVermelho`, `PintorDoFarolTest.mudancaDeCorNaoAbreJanelaNemRoubaFoco` | varredura estática **0** em `hud/` + `ponte/` para `beep`, `requestFocus`, `toFront`, `Desktop.getDesktop`, `System.getenv`, `java.net`, `BluetoothAdapter` (medido hoje: todos 0) |
| **R3** Hub | propostos: `ResultadoRecebido RoteadorDeEnvelopes.receber(EnvelopePonte)` (`GRAVOU`/`DUPLICADO` + `ACK`), `String GeradorDeIdentificador.deterministico(fonte, chave)` | `RoteadorDeEnvelopesTest.ackDevolveOMesmoIdentificador`, `.mesmoIdentificadorPorDuasRotasGeraUmaAnotacao`, `ProtocoloDeCorreioTest.assuntoPreservaIdentificador` | o mesmo `identificador` sobrevive a SPP **e** a assunto de correio; `UNIQUE(identificador)` + `INSERT OR IGNORE` intactos |
| **R4** CSO | propostos: `Rota SeletorDeRota.escolher(FatosDoEnlace)`, `Resumo ResumoDeEnvelope.resumir(EnvelopePonte, Orcamento)` | `ResumoDeEnvelopeTest.cabeUmSegmentoGsm7`, `.ucs2NaoPassaDe70Caracteres`, `.tresSegmentosAte459ComUdh`, `.corpoGrandeMarcaResumoEJamaisCorteMudo` | orçamento em **byte** (140 octetos: 160 GSM-7 / 70 UCS-2 / ~459 em 3 segmentos) cobrado em teste puro, sem modem; **um** destinatário por envio |

Censo de **0 ocorrência** em `desktop/src` + `android/src` para os nomes
propostos: `RoteadorDeEnvelopes`, `FilaDeReenvio`, `GeradorDeIdentificador`,
`ResumoDeEnvelope`, `SeletorDeRota`, `MaquinaDeCores`, `FatosDoEnlace`,
`Orcamento`. Limite de módulo medido em `android/build.gradle`: o `:android` só
declara as duas dependências de teste e **nenhuma** dependência de projeto, então
o resumo do R4 — que recebe o `EnvelopePonte` do `:desktop` — mora no `:desktop`
até a frente de telefonia abrir o item de custo correspondente.

Regras transversais aceitas como portão de qualquer onda: **T1** nenhum campo novo
em `EnvelopePonte` por pedido de produto (mudança exige item na seção 3.2 e na
§4.1 deste arquivo, parágrafo novo na §6.1 e autorização do dono; contagem de
campos em teste é tautológica e não conta como prova); **T2** classe de tela não
abre soquete nem escreve no
banco; **T3** transporte novo reusa `CodificadorSpp` sem tocar o envelope; **T4**
biblioteca nova só com a §6.1 preenchida; **T5** a vantagem só se homologa com o
ensaio rodado em aparelho físico — sem isso, o registro diz **não medido**.

## 5. HUD e protetor de tela

| Estado | Cor | RGB | Uso |
| --- | --- | --- | --- |
| `AZUL` | azul | `#1565C0` | pareado e saudável: Vagalume e Farol estão se entendendo |
| `AMARELO` | amarelo | `#F9A825` | negociando ou buscando par: o enlace ainda está sendo ajustado |
| `VERMELHO` | vermelho | `#C62828` | alerta: enlace perdido ou contingência por SMS |

- O feixe gira em passos padrão de **12°** (30 quadros por volta).
- O pintor Java2D desenha fundo `#0B132B`, feixe com abertura de **36°**, raio de
  **0,42** do menor lado e núcleo de **0,05**.
- O protetor de tela ativa após **120 s** de inatividade e reinicia a contagem a
  cada interação.
- A renderização é testada em imagem `BufferedImage` headless, sem abrir janela.

## 6. Base implementada

Requisitos: **JDK 21** e o **Gradle Wrapper** versionado (distribuição 8.11.1).
O comando é executado na raiz do repositório e monta as duas frentes.

```bash
./gradlew test
```

No Windows, `gradlew.bat test`. Para compilar e testar tudo, `./gradlew build`.

| Pacote | Conteúdo |
| --- | --- |
| `br.com.caracore.farol.hud` | estados, cores, feixe, protetor de tela e pintor Java2D |
| `br.com.caracore.farol.ponte` | envelope, tipos e codificador SPP |
| `br.com.caracore.farol.correio` | marcador, protocolo e rastreador; transporte SMTP/IMAP previsto atrás de `CanalDeCorreio`, ainda não implementado |
| `br.com.caracore.farol.persistencia` | evento e base SQLite WAL |
| `br.com.caracore.farol.comum` | CRC32 hexadecimal |

O `RastreadorCorreio` já implementa o marcador, o protocolo e a sincronização
sobre `CanalDeCorreio`; o transporte **SMTP/IMAP é apenas previsto** e ainda não
existe cliente de rede de e-mail no código.

A suíte do Farol cobre 28 casos: HUD e renderização, ida e volta do quadro SPP
com UTF-8, recusa de quadro adulterado, envio e coleta de correio e SQLite WAL
real em diretório temporário. O módulo `android/` acrescenta 1 caso que confirma
a identidade do Vagalume; `./gradlew test` fecha 29 casos, 0 falhas e 0 erros.

### 6.1 Dependências externas do build

Duas contagens diferentes, medidas em 2026-12-14 e conferidas com
`./gradlew :desktop:dependencies --configuration runtimeClasspath` e
`testRuntimeClasspath` (e o equivalente em `:android`):

- **3 coordenadas declaradas** nos arquivos Gradle — o que a casa escolhe e
  nomeia.
- **10 nós no grafo resolvido** do `testRuntimeClasspath` do `:desktop`: **9 com
  jar** na classe de execução de teste + `org.junit:junit-bom:5.10.2`, que só
  aparece como restrição de versão (POM, sem jar). O `runtimeClasspath` do
  `:desktop` tem **1** módulo e nenhuma transitiva; o `testRuntimeClasspath` do
  `:android` tem **8 com jar** + a BOM (**9 nós**), porque lá não há SQLite.

**Declaradas (3):**

| Artefato | Escopo Gradle | Licença (POM) | Papel |
| --- | --- | --- | --- |
| `org.xerial:sqlite-jdbc:3.51.2.0` | `implementation` (só `:desktop`) | Apache-2.0 | caderneta local do Farol (SQLite em WAL, idempotência por identificador) |
| `org.junit.jupiter:junit-jupiter:5.10.2` | `testImplementation` (os dois módulos) | EPL-2.0 | os 29 casos; nada vai para o produto |
| `org.junit.platform:junit-platform-launcher` | `testRuntimeOnly` (os dois módulos) | EPL-2.0 | lançador que o `useJUnitPlatform()` exige; versão **não declarada**, resolvida em **1.10.2** pela BOM do Jupiter |

**Resolvidas além das declaradas (6 com jar + 1 POM):** `junit-jupiter-api`,
`junit-jupiter-params` e `junit-jupiter-engine` (todos **5.10.2**),
`junit-platform-commons` e `junit-platform-engine` (ambos **1.10.2**),
`org.opentest4j:opentest4j:1.3.0` e `org.junit:junit-bom:5.10.2` (só restrição).
Nenhum deles é escolha de funcionalidade: vêm pela BOM do Jupiter. Licenças lidas
no POM em cache: **EPL-2.0** para os seis itens JUnit; para
`org.opentest4j:opentest4j` o cache tem **apenas o jar** (nenhum POM), então a
licença **não foi lida aqui** — conferir quando (e se) esse artefato passar a
importar para distribuição. Nada disso sai do escopo de teste, salvo o SQLite.

A justificativa escrita exigida pela regra de dependências — problema resolvido,
alternativas consideradas e custo de manutenção de cada uma — está na
**seção 6.1** de [docs/PLANO_DESENVOLVIMENTO.md](docs/PLANO_DESENVOLVIMENTO.md),
junto da regra que barra biblioteca nova sem esse registro.

O diretório `android/` é o módulo Java do **Vagalume** (`java-library`): compila
e testa no mesmo build, sem Android SDK. A transição para o Android Gradle Plugin
troca apenas o `build.gradle` do módulo: o plugin `com.android.application`
substitui `java-library`, `sourceCompatibility`/`targetCompatibility` passam a
apontar para as versões aceitas pelo AGP e as fontes continuam em
`src/main/java`, sem mudar de linguagem.

## 7. Domínio próprio, endereços públicos e CDNs

O domínio próprio **`farol.caracore.com.br`** está configurado. No DNS de
`caracore.com.br` (Registro.br), o registro `CNAME` aponta para
`chmulato.github.io`; no repositório, `docs/CNAME` declara o mesmo nome ao
GitHub Pages. A página é servida em <https://farol.caracore.com.br/>, e os
endereços `chmulato.github.io` passam a redirecionar para o domínio próprio.

| Uso | Endereço |
| --- | --- |
| Página do projeto | <https://farol.caracore.com.br/> |
| Dupla na página | <https://farol.caracore.com.br/assets/dupla-vagalume-farol.svg> |
| Vagalume na página | <https://farol.caracore.com.br/assets/vagalume.svg> |
| Mascote na página | <https://farol.caracore.com.br/assets/mascote-farol.svg> |
| Alternativa (GitHub Pages) | <https://chmulato.github.io/caracore-farol/> |
| Repositório | <https://github.com/chmulato/caracore-farol> |
| Git (clone) | <https://github.com/chmulato/caracore-farol.git> |
| Arquivo bruto (GitHub) | <https://raw.githubusercontent.com/chmulato/caracore-farol/master/assets/mascote-farol.svg> |
| CDN alternativa (jsDelivr) | <https://cdn.jsdelivr.net/gh/chmulato/caracore-farol@master/assets/mascote-farol.svg> |
| Vitrine/downloads | <https://download.caracore.com.br> |
| Site institucional | <https://www.caracore.com.br> |

Enquanto não houver etiqueta de versão, os endereços apontam para a branch
`master`, que é móvel. Para cache imutável, troque `master` pela etiqueta
`@vX.Y.Z` quando ela existir.

A página é publicada pelo GitHub Pages a partir de `master`/`docs`, com
`docs/CNAME` fixando `farol.caracore.com.br`. O certificado TLS do domínio é
emitido pelo próprio GitHub Pages; o HTTPS forçado é ligado quando ele fica
pronto. Para não depender de CDN externo, os vetores usados pela página são
cópias idênticas dos originais: `docs/assets/mascote-farol.svg`,
`docs/assets/vagalume.svg` e `docs/assets/dupla-vagalume-farol.svg`.

Uso em HTML:

```html
<img src="https://raw.githubusercontent.com/chmulato/caracore-farol/master/assets/mascote-farol.svg"
     alt="CaraCore Farol" width="180">
```

## 8. Ativos visuais e marca

- [`assets/mascote-farol.svg`](assets/mascote-farol.svg): mascote do Farol,
  vetorial e sem dependência externa.
- [`assets/vagalume.svg`](assets/vagalume.svg): representação própria do
  Vagalume, a perna móvel no Android.
- [`assets/dupla-vagalume-farol.svg`](assets/dupla-vagalume-farol.svg): a dupla
  completa, com o Vagalume no celular e o Farol no computador ligados pela
  conversa Bluetooth.
- Todos levam cabeçalho SPDX `GPL-3.0-or-later`, copyright da Cara Core
  Informática e aviso de marca própria, sem vínculo com personagens, empresas ou
  marcas de terceiros.
- As cores dos vetores são as mesmas do HUD (`#1565C0`, `#F9A825`, `#C62828`).
- As cópias em `docs/assets/` são idênticas às de `assets/` e existem para a
  página funcionar sem CDN externo.
- **CaraCore Farol**, **Vagalume** e **Farol** são denominações próprias. A GPL
  cobre os arquivos vetoriais; a marca, o nome e a identidade visual permanecem
  reservados.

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
  Ler SMS exige `READ_SMS`/`RECEIVE_SMS`; enviar exige `SEND_SMS`. A varredura
  BLE usa `BLUETOOTH_SCAN` e entrega apenas anúncios visíveis; não autoriza
  conectar a aparelhos desconhecidos.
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
- **SMS como camada 3 (contingência):** o formato é o nativo do modem,
  3GPP **TS 23.040** sobre GSM, com orçamento de 140 octetos por segmento
  (160 caracteres GSM-7, 70 caracteres UCS-2 ou ~459 GSM-7 em três segmentos
  concatenados). Nesse papel o SMS **sai** do aparelho como aviso mínimo de
  última milha, transportando resumo e `identificador` do envelope — nunca o
  corpo de 2.048 bytes. Os dois papéis convivem: fonte de eventos (leitura) e
  contingência curta (envio pontual, com custo declarado ao usuário).
- **Google Play:** as permissões de SMS são restritas a aplicativos que sejam o
  handler padrão de SMS ou se enquadrem em isenções. A distribuição prevista é
  por download direto (APK), o que evita essa regra, mas exige guia de
  instalação e de atualização.
- **Correio:** o transporte SMTP/IMAP, quando implementado, exigirá conta
  configurada, com senha de app ou OAuth2
  conforme o provedor, e podem sofrer filtro antispam, atraso e bloqueio. O
  conteúdo sai do aparelho quando o canal é ativado. O marcador `FAROL/1` não é
  autenticado (ver 4.2).

### 9.3 Bluetooth e Wi-Fi

- O transporte da dupla é Bluetooth clássico **RFCOMM/SPP**. A varredura BLE é
  leitura de anúncios próximos, não é radar e não substitui o enlace pareado.
- O Android entrega a lista de redes visíveis, não captura de quadros: não há
  modo monitor nem visão de aparelhos que não se anunciam. O mesmo vale para
  BLE: só aparecem aparelhos que anunciam.
- Varreduras são limitadas: cerca de quatro por 2 minutos em primeiro plano e
  uma a cada 30 minutos em segundo plano. O desenho deve varrer por intervalo,
  não continuamente.
- MACs de redes e de aparelhos são aleatórios; "movimento" só pode ser inferido
  por variação de sinal ou por sensores do próprio celular. O Vagalume lê o que
  o Android permite — não é radar.
- A **varredura de redes visíveis não é canal de dados**: o mesmo plano 1 da
  matriz prevê, quando os dois estiverem na mesma LAN, **TCP direto** com
  descoberta por **mDNS / DNS-SD** (RFC 6762 e RFC 6763) no lugar do pareamento
  físico. Isso é camada 1 (enlace local), não travessia WAN, e continua sem
  servidor da Cara Core. Nenhum código de LAN existe nesta base.

### 9.4 Disco local para a base

- O SQLite em WAL exige sistema de arquivos local. Em pasta sincronizada
  (OneDrive, Dropbox) ou compartilhamento de rede, `-wal` e `-shm` não têm as
  garantias de memória compartilhada e de bloqueio; a base pode corromper.
- O instalador e o guia devem recusar ou avisar quando o caminho escolhido for
  sincronizado.

## 10. Contribuição e registro

- A memória aberta e portável do projeto — fronteiras, matriz de protocolos,
  separação envelope × transporte e regras de trabalho para qualquer pessoa,
  ferramenta ou agente — está em [AGENTS.md](AGENTS.md). Decisão que não esteja
  lá (ou neste documento) não conta como decidida.
- DCO obrigatório (`git commit -s`) a partir de 2026-12-13, conforme
  [CONTRIBUTING.md](CONTRIBUTING.md).
- Todo arquivo de código leva o cabeçalho SPDX e o copyright exigidos.
- Decisões e entregas datadas ficam em [docs/REGISTRO.md](docs/REGISTRO.md).
- O plano de desenvolvimento, com os marcos até 2028, está em
  [docs/PLANO_DESENVOLVIMENTO.md](docs/PLANO_DESENVOLVIMENTO.md).
- Roadmap: 2026 (base e testes), 2027 (aplicativos Vagalume e Farol em aparelho
  real) e 2028 (consolidação e homologação pública). Datas são alvo de trabalho,
  não promessa de release.
