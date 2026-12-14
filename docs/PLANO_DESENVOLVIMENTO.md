<!--
  SPDX-License-Identifier: GPL-3.0-or-later
  Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato
-->

# Plano de desenvolvimento — CaraCore Farol (até 2028)

Documento de trabalho da oficina aberta até 2028. Complementa a
[especificação técnica](../README_nerd.md) e o [histórico datado](REGISTRO.md).
Toda contribuição entra por `git commit -s`, com a assinatura DCO
(`Signed-off-by:`) descrita em [CONTRIBUTING.md](../CONTRIBUTING.md).

## 1. Visão e princípios

- Dupla **Vagalume** (Android) + **Farol** (Desktop), em modelo **ponto a ponto
  (peer-to-peer / P2P) local-first**: o par é direto, sem servidor central
  proprietário.
- **Zero hardware extra:** o Vagalume usa os rádios do celular e o Farol usa o
  Bluetooth do computador; nenhum dongle, placa ou roteador dedicado.
- **Sem conta obrigatória e sem telemetria.** O apoio externo é opcional e usa
  a conta de e-mail do próprio usuário.
- **Sem inflação de dependências:** cada biblioteca nova exige justificativa
  escrita (problema resolvido, alternativa considerada e custo de manutenção).
- **Separação estrita de camadas de texto:** `README.md` e `docs/index.html`
  falam com leigos, sem jargão; `README_nerd.md`, este plano e
  `docs/REGISTRO.md` concentram o detalhe técnico.
- **Critério de pronto único:** testes verdes, sem regressão, DCO assinado e
  registro datado em `docs/REGISTRO.md`. Nenhuma fase fecha por aparência.
- **Memória aberta e portável:** toda regra de arquitetura, decisão de protocolo
  e contrato entre as pontas vive em Markdown versionado no Git
  (`AGENTS.md`, este plano, `README_nerd.md`, `docs/REGISTRO.md`). Pasta de
  ferramenta de IA ou de IDE não é fonte de verdade e nada crítico fica só lá.
- **Só padrões abertos:** cada camada de comunicação é padrão público e
  implementável sem serviço proprietário da casa (ver seção 3.3).
- **Sem regra de domínio no protocolo:** a dupla entrega **capacidades e
  contratos agnósticos** — fila idempotente, sinalização bidirecional,
  contingência e sinal visual — para PDV, Ink Agenda, Hub e CSO Transportes.
  Nenhum campo de venda, agenda, encomenda ou transporte entra no envelope (ver
  seção 4.2).

## 2. Linha de base (2026-12-13, `431c95f`)

| Item | Estado medido |
| --- | --- |
| Build | Gradle multi-projeto (wrapper 8.11.1) com `:desktop` e `:android`, Java 21 |
| Suíte | 29 casos verdes (28 do Farol + 1 do Vagalume), 0 falhas e 0 erros |
| Farol | núcleo Java com HUD (Azul/Amarelo/Vermelho), ponte SPP, correio e SQLite WAL |
| Correio | `RastreadorCorreio` sobre `CanalDeCorreio`; transporte **SMTP/IMAP previsto, não implementado** |
| Vagalume | módulo `java-library` em Java, sem Android SDK; AGP previsto para quando fizer sentido |
| Site | GitHub Pages em `farol.caracore.com.br` via `docs/CNAME`, HTTPS forçado |
| Aplicativos | **nenhum** aplicativo Android ou desktop publicado; sem binário |

A matriz de protocolos abertos e a separação envelope × transporte foram
consolidadas em `AGENTS.md` na raiz em 2026-12-14; a tabela acima continua a
fotografia medida em `431c95f`.

## 3. Desenho das telas e estados (MVC leve)

O MVC aqui é **leve e pragmático**: o modelo não conhece a tela, a tela não abre
socket e o controle apenas traduz eventos em ações. As telas ainda não existem;
o desenho abaixo é alvo, coerente com o núcleo já testado.

### 3.1 Farol (Desktop)

| Camada | Responsabilidade |
| --- | --- |
| **Modelo** | estado da dupla (`EstadoDoFarol`), cor/sinal do feixe (`CoresDoFarol`), eventos persistidos (`BaseFarol`) e fila de correio (`RastreadorCorreio`) |
| **Visão** | janela enxuta; desenha o feixe e o estado, sem regra de negócio |
| **Controle** | recebe eventos da ponte e do relógio, decide transição de estado, grava e repinta |

Telas previstas:

1. **Painel principal** — feixe giratório, estado atual, última atividade e
   contagem de eventos do dia.
2. **Pareamento e conexão** — dispositivo pareado, estado do enlace, botão de
   reconectar e aviso de queda.
3. **Histórico e registro local** — lista ordenada por instante, filtro por
   tipo (`SMS`, `PING`, `ACK`, `EVENTO`) e exportação simples.

Estados e transições:

| Estado | Cor | Entra quando | Sai quando |
| --- | --- | --- | --- |
| `AZUL` | `#1565C0` | enlace ativo e eventos fluindo | perda de enlace ou silêncio acima do limite |
| `AMARELO` | `#F9A825` | buscando par ou negociando | enlace confirmado ou falha definitiva |
| `VERMELHO` | `#C62828` | enlace perdido ou contingência por SMS | reconexão confirmada |

### 3.2 Vagalume (Android)

| Camada | Responsabilidade |
| --- | --- |
| **Modelo** | sessão da dupla, permissões concedidas, estado do enlace e eventos pendentes |
| **Visão** | telas enxutas, presas ao ciclo de vida do aparelho |
| **Controle** | reage a permissões, Bluetooth, tela e bateria; delega rede e base para fora da tela |

Telas previstas:

1. **Status da dupla** — pareado ou não, última troca, cor do estado.
2. **Pareamento e conexão** — escolha do Farol, reconexão com espera crescente.
3. **Configurações e contingência** — permissões, dispensa de otimização de
   bateria, SMS e correio opcional.

Regras de plataforma: serviço em primeiro plano com tipo `connectedDevice`,
tratamento de Doze e de gestores de bateria de fabricante, e reconexão com
sobreposição (backoff). A comunicação e a persistência ficam fora da tela;
UI nunca abre soquete.

### 3.3 Matriz de protocolos abertos e envelope único

Referência consolidada em `AGENTS.md`; aqui entra o efeito sobre as fases. A
dupla conversa **só** por padrões abertos, sem servidor proprietário da casa e
sem aprisionamento a fornecedor.

| Camada | Protocolo e padrão | Hoje | Fase |
| --- | --- | --- | --- |
| **1 — enlace local direto** | Bluetooth clássico **RFCOMM / SPP** (perfil serial pareado Android ↔ PC) | contrato implementado e testado em `ponte/` (`EnvelopePonte`, `CodificadorSpp`); soquete e pareamento ainda não existem | 1 (contrato) → 2 (aparelho real) |
| **1 — mesma LAN** | **TCP** direto + descoberta **mDNS / DNS-SD** (RFC 6762, RFC 6763) | previsto; nenhum código de rede LAN na base | 2 (opcional à ponte serial) |
| **2 — travessia WAN fora de banda** | **SMTPS** (envio) + **IMAPS** (recepção/IDLE) da conta do usuário (RFC 5321/6409 e RFC 3501/2177 sobre TLS) | marcador, `CanalDeCorreio` e `RastreadorCorreio` prontos; **transporte ausente** | 3 |
| **3 — contingência de última milha** | **SMS nativo** pelo modem do celular (3GPP **TS 23.040**) | tipo `SMS` existe no envelope; nenhuma rotina de telefonia escrita | 3 |

**Envelope único, transporte plugável.** Um só formato lógico — `tipo`
(`SMS`/`PING`/`ACK`/`EVENTO`), `identificador` idempotente
(`[A-Za-z0-9._-]{1,64}`), `quandoMillis` e `corpo` UTF-8 de até 2.048 bytes —
serializado de forma diferente por camada: linha ASCII com CRC32 no SPP, assunto
`FAROL/1/...` no correio e resumo curto com o mesmo `identificador` no SMS
(orçamento de 140 octetos por segmento: 160 caracteres GSM-7, 70 UCS-2, ~459
GSM-7 em três segmentos concatenados). Regras que atravessam as fases:

1. Transporte novo **não** muda o envelope nem a chave de idempotência.
2. A carga tem de sobreviver ao caminho mais estreito (SMS): corpo grande é
   sempre resumido, nunca truncado silenciosamente.
3. CRC32 é integridade, não autenticação; a evolução de autenticação é HMAC por
   instalação (Fase 3).
4. Nenhum campo de regra de negócio de aplicativos clientes entra no envelope:
   a dupla é plano de transporte/sinalização e devolve o envelope limpo ao
   consumidor.

**Direcionalidade: a dupla é bidirecional.** A comunicação entre **Vagalume** e
**Farol** suporta sinalização nos dois sentidos — troca de envelopes/eventos e
sinais de controle e de confirmação — e o modelo P2P local-first não muda por
isso: continua sem servidor central, sem conta obrigatória e sem acoplamento a
regra de negócio de outros sistemas. Os quatro tipos já definidos em
`br.com.caracore.farol.ponte.TipoDeMensagem`:

| Tipo | Direção | Papel |
| --- | --- | --- |
| `EVENTO` | Vagalume → Farol | fato observado que entra na caderneta do Farol |
| `SMS` | Vagalume → Farol | evento lido no chip do próprio aparelho (fonte de eventos) |
| `PING` | Vagalume ↔ Farol (qualquer ponta pode iniciar) | sonda de enlace, alimenta a cor do feixe |
| `ACK` | receptor → emissor | confirmação de recebimento com o **mesmo** `identificador` |

O contrato é simétrico nos dois canais já testados: `CodificadorSpp` codifica e
decodifica (inclusive em lote) e o `RastreadorCorreio` envia e coleta. A
confirmação é por **envelope**, não por conexão — quem recebe grava o
`identificador` e devolve `ACK` com o mesmo `identificador` —, de modo que
reentrega por qualquer camada não duplica evento. O que ainda **não** existe é o
laço automático de resposta (rotina que escuta `PING` e devolve `ACK` sem
intervenção) e o soquete que leve esses quadros; ambos são trabalho de Fase 2.

## 4. Fases e marcos até 2028

As datas são alvo de trabalho, não promessa de release.

### Fase 0 — Fundação (2026, concluída)

- Gradle multi-projeto, núcleo Java 21 testado, Pages e domínio próprio.
- **Pronto quando:** `./gradlew test` verde, SPDX 25/25, registro datado.

### Fase 1 — Núcleo visível do Farol (2027, 1º semestre)

- Tela do painel principal sobre o HUD existente, histórico local e tratamento
  de queda do enlace; testes de modelo e de pintura headless.
- A **Fase 1 congela o envelope único** da seção 3.3 (campos, idempotência e
  limite de corpo) como contrato interno do painel, do histórico e da fila, de
  modo que as camadas 1, 2 e 3 pluguem depois sem reescrever o modelo.
- **Pronto quando:** painel abre, transita entre as três cores e lê a base real
  sem regressão da suíte.

### Fase 2 — Integração entre as pontas (2027, 2º semestre)

- Módulo Vagalume com o protocolo de quadro, pareamento **RFCOMM/SPP** e
  persistência equivalente; entrada do Android Gradle Plugin somente quando o
  SDK fizer parte do fluxo.
- Mesma camada 1, rota alternativa na LAN: **TCP direto** com descoberta
  **mDNS / DNS-SD**, acionada quando os dois estiverem na mesma rede e o
  pareamento serial não for necessário. Continua sendo enlace local, sem
  servidor da casa.
- **Pronto quando:** duas pontas trocam quadros **nos dois sentidos** em aparelho
  físico — subida de `EVENTO`/`SMS` e descida de `ACK` com o mesmo
  `identificador`, com `PING` iniciável por qualquer lado —, com reconexão e
  idempotência provadas.

### Fase 3 — Contingência fora de banda (2028, 1º semestre)

- Transporte **SMTPS** (envio) e **IMAPS** (recepção com IDLE) atrás de
  `CanalDeCorreio`, com configuração guiada e proteção contra forja (evolução de
  HMAC por instalação).
- Camada 3 de última milha: **SMS nativo** (3GPP TS 23.040) levando **resumo +
  `identificador`** do envelope, dentro do orçamento de 140 octetos por
  segmento, com custo declarado ao usuário e sem disparo em massa.
- **Pronto quando:** mensagem atravessa rede/NAT pela conta do usuário e o
  marcador é verificado; falha de rede não derruba o enlace Bluetooth; o aviso
  mínimo de contingência sai sem dados móveis e sem internet.

### Fase 4 — Maturação e empacotamento (2028, 2º semestre)

- Instaladores do Farol, APK do Vagalume, guia de atualização, matriz de
  homologação por fabricante e revisão de segurança.
- **Pronto quando:** instalação limpa e atualização preservam a base, com
  documentação de limites e nenhum segredo versionado.

### 4.1 Frentes de construção da infraestrutura (F1–F4)

O núcleo Java 21 + Gradle 8.11.1 (`:desktop` e `:android`) entrega aos quatro
produtos da casa **infraestrutura de comunicação**, não funcionalidade deles. As
frentes abaixo dizem **o que construir**, com o estado medido em `ebc0166` (25
fontes Java, 29 casos) e a prova que fecha cada frente. Nome de classe aqui é
**proposto**: nada fora da linha "existe" foi escrito.

| Frente | O que construir | Existe hoje (medido) | Fase | Prova de pronto |
| --- | --- | --- | --- | --- |
| **F1 — contrato agnóstico e sinalização bidirecional** | `GeradorDeIdentificador` e `RoteadorDeEnvelopes` em `ponte/`: fonte única do `identificador`, laço que grava, devolve `ACK` com o **mesmo** `identificador` e atende `PING` sem intervenção. Um só roteador servindo SPP, TCP, correio e SMS — o transporte chama o roteador, o roteador não conhece transporte | `EnvelopePonte` valida os quatro campos (corpo ≤ 2.048 B, `identificador` `[A-Za-z0-9._-]{1,64}`); `CodificadorSpp` é simétrico; `BaseFarol.registrar` usa `INSERT OR IGNORE` e devolve `true`/`false`. **Não há** gerador de identificador nem laço automático: censo `UUID`, `ThreadLocalRandom`, `tentativa`, `backoff`, `reenvio` = **0 ocorrências** em `desktop/src` e `android/src` | 1 (contrato interno do painel) → 2 (laço em aparelho real) | teste com duas instâncias do roteador trocando o mesmo envelope 3×: **1** registro na base e **1** `ACK` por `identificador`; suíte cresce sem regressão dos 29 casos |
| **F2 — camadas de transporte aberto** | `PonteSpp` (abrir enlace pareado + reconexão com espera crescente) em `:desktop/ponte/`; `CanalTcp` + descoberta **mDNS/DNS-SD** reusando `CodificadorSpp` **sem mudar o envelope**; `CanalSmtpImaps` implementando os dois métodos de `CanalDeCorreio`; no `:android`, `SmsNativo` levando **resumo + `identificador`** dentro do orçamento de 140 octetos | só contrato: interface `CanalDeCorreio` tem `enviar`/`receber`, `RastreadorCorreio` monta e filtra pelo marcador do assunto; **zero** cliente SMTP/IMAPS, **zero** soquete, **zero** rotina de telefonia | 2 (camada 1) → 3 (camadas 2 e 3) | o mesmo quadro percorre os quatro canais e o `identificador` chega **idêntico**; nenhum campo de produto aparece no quadro, no SQL ou no assunto |
| **F3 — fila local, política de fallback e telemetria visual** | `FilaDeReenvio` sobre a base WAL com estado por envelope (`PENDENTE`/`ENVIADO`/`CONFIRMADO`), teto de tentativas com espera crescente e escolha de rota por disponibilidade medida (serial → LAN → correio → SMS); transição de `EstadoDoFarol` **dirigida por fato** do enlace, com contagem do dia lida por `BaseFarol.total`/`ultimos` | `BaseFarol` abre SQLite com `journal_mode=WAL`, `synchronous=NORMAL`, `busy_timeout=5000` e índice único no identificador; `EstadoDoFarol` tem `AZUL`/`AMARELO`/`VERMELHO` com `CoresDoFarol.corDo`; **não existe** fila, política de reenvio nem relógio de transição | 1 (fila e cor) → 2 (rota alternativa) → 3 (contingência) | cair a rota ativa **não** perde envelope (nada marcado como confirmado sem `ACK`); reentrega não duplica; a cor muda só por fato medido, provado em teste headless do pintor |
| **F4 — justificativa formal das dependências (D2)** | manter a §6.1 como portão: cada artefato com problema resolvido, alternativas consideradas, custo de manutenção e licença lida no POM | **fechada em `ebc0166`**: **3 coordenadas declaradas** (`sqlite-jdbc 3.51.2.0` Apache-2.0; `junit-jupiter 5.10.2`; `junit-platform-launcher` 1.10.2, EPL-2.0) num **grafo resolvido de 10 nós** do `:desktop:testRuntimeClasspath` (9 com jar + a BOM só restrição), detalhadas na §6.1 | contínua | nenhuma dependência nova prevista para F1–F3: TCP/mDNS pela JDK (`java.net`), SPP e SMS pela API da plataforma; se isso mudar, abre item na §6.1 **antes** de entrar no build |

D1 (direcionalidade) e D2 (dependências) chegaram a este ponto assim: D1 foi
declarado nos três documentos técnicos em `ebc0166` e vira **código** na frente
F1; D2 já está escrito na §6.1 e vira **portão permanente** na F4.

### 4.2 Mapa produto × capacidade (e o que nunca entra no protocolo)

| Produto | Capacidade da dupla que faz valer a pena | Frente | O que **não** entra no envelope, no banco ou no assunto do correio |
| --- | --- | --- | --- |
| **CaraCore PDV** (caixa local-first) | fila que atravessa queda de rede/internet, aviso discreto na tela sem interromper a venda, contingência fora de banda/SMS, zero hardware extra no balcão | F1, F3 | item de venda, valor, cupom, cliente, qualquer campo de caixa |
| **Ink Agenda** (agenda com financeiro) | alerta local sem nuvem paga, operação discreta em equipe pequena (~10 pessoas), tolerância a oscilação de rede no estúdio, isolamento total do dado de cliente e cobrança | F1, F3 | nome de cliente, compromisso, título ou valor de cobrança |
| **CaraCore Hub** (guarda-pacotes / PUDO) | aviso de chegada com despacho rápido, `ACK`/`PING` que fecha a dúvida no balcão ou portaria, travessia por correio atrás de NAT/firewall, operação sem central proprietária | F1, F2, F3 | código de rastreio, morador, volume, imagem de encomenda |
| **CaraCore CSO Transportes** (entrega) | canal direto base ↔ celular do entregador, SMS nativo (`3GPP TS 23.040`) em área de sombra sem dados móveis, leitura imediata do estado pelo feixe Azul/Amarelo/Vermelho, base agnóstica para evoluir *offline-first* até 2028 | F1, F2, F3 | placa, rota, frete, carga, destinatário final |

**Regras da fronteira** (válidas para os quatro e para qualquer consumidor
futuro):

1. O produto aparece **só** como texto livre dentro de `corpo` (até 2.048 bytes;
   resumido na contingência por SMS) e como `identificador` escolhido por ele —
   nunca como campo novo do quadro, da tabela `eventos` ou do assunto
   `FAROL/1/...`.
2. Consumidor se integra **chamando** o roteador/a fila (interface), não
   editando `TipoDeMensagem` nem o `CodificadorSpp`.
3. Tipo novo de sinal exige direção declarada e comportamento do receptor
   escrito (§6 e §3.3); produto não cria tipo "de venda", "de encomenda" ou
   "de frota".
4. A cor do feixe é telemetria do **enlace** (Azul saudável, Amarelo
   negociando/alternando rota, Vermelho contingência ou alerta), não estado de
   negócio de nenhum produto.
5. Nenhum dos quatro produtos está neste repositório, e o Farol não depende
   deles: a dupla continua P2P local-first, sem servidor central da casa, sem
   conta obrigatória e sem telemetria para fora.

### 4.3 Vantagem principal por produto e critério de escopo enxuto

A seção 4.2 lista capacidades; aqui entra **uma só vantagem por produto** — a
razão pela qual o dono daquele produto chamaria a dupla. É a régua anti-inflação:
recurso que não protege nenhuma das quatro vantagens não entra no escopo até 2028.

| Produto | **A** vantagem principal (uma frase) | Como se demonstra (ensaio medível) | Frentes que a sustentam |
| --- | --- | --- | --- |
| **CaraCore PDV** | caixa que **não trava quando a rede cai**: a operação local segue estável e o computador sinaliza o estado da ligação com o celular sem atrapalhar a venda | vender uma passada simulando queda de rede/internet e queda do enlace; nada se perde e o sinal muda de cor sem pop-up sobre a venda | F1, F3 |
| **Ink Agenda** | **avisos locais e discretos sem nuvem paga**, servindo equipe pequena (~10 pessoas) com agenda e financeiro no próprio ambiente | disparar aviso com a internet desligada e conferir que chegou; medir discrição (sem janela ativa, sem som, sem sair da tela em uso) | F1, F3 |
| **CaraCore Hub** | **aviso confiável de chegada de encomenda com retorno de confirmação**, derrubando a dúvida no balcão, condomínio ou retirada mesmo com oscilação | entregar aviso e devolver `ACK` com o mesmo `identificador`; reentregar o mesmo aviso e conferir que não vira duas anotações | F1, F2, F3 |
| **CaraCore CSO Transportes** | **elo direto entre a base e o celular de quem está na rua, com contingência por SMS**: o aviso continua vivo quando a internet móvel falha | mandar sinal em área de sombra sem dados móveis e provar a saída por SMS nativo, com a base mostrando a cor certa | F1, F2, F3 |

**Critério de escopo enxuto** (o que segura o produto pequeno):

1. **Uma vantagem por produto.** Recurso novo tem de apontar para a vantagem de um
   dos quatro ou para uma frente F1–F4; sem essa ponta, não entra.
2. **Nenhuma tela de negócio dentro do Farol ou do Vagalume.** As telas previstas
   são painel do enlace, pareamento e histórico/contingência — não caixa, agenda,
   encomenda ou frota.
3. **Nenhuma vantagem virando campo de protocolo.** Vantagem se entrega pelas
   frentes F1–F4 e pelo `corpo` opaco, nunca por campo novo no quadro, no banco
   ou no assunto (regras da fronteira na seção 4.2).
4. **Demonstrável ou não conta.** Cada vantagem tem um ensaio medível na tabela
   acima; o portão da seção 6 exige número medido, não intenção.
5. **Custo de uma pessoa só.** Entregas pequenas, medidas e datadas; sem
   dependência nova (seção 6.1), sem serviço de terceiro no caminho crítico, sem
   hardware extra.

**Marca de etapa.** Esta etapa **fixou as vantagens de negócio** dos quatro
produtos na memória aberta do repositório. A etapa seguinte — **regras
tecnológicas de construção** — foi escrita em 2026-12-14 na seção 4.4 deste plano
(com espelho em `AGENTS.md` §4.3 e na seção 4.5 da especificação): cada vantagem
ganha a assinatura que o consumidor chama, o teste nomeado que a prova e o portão
que impede a regressão.

### 4.4 Regras tecnológicas de construção (R1–R4): interface, teste e portão

Cada vantagem da seção 4.3 vira aqui três coisas verificáveis. Palavras usadas:
**existe** = assinatura lida no repositório em `3da744e`; **proposto** = nome
escrito para a regra, **sem código** (censo de `RoteadorDeEnvelopes`,
`FilaDeReenvio`, `GeradorDeIdentificador`, `ResumoDeEnvelope`, `SeletorDeRota`,
`MaquinaDeCores` = **0 ocorrências** em `desktop/src` e `android/src`).

| Regra | Vantagem (seção 4.3) | Interface que o consumidor chama | Teste nomeado que prova | Portão anti-regressão | Onda |
| --- | --- | --- | --- | --- | --- |
| **R1** | PDV — caixa não trava com a rede caída | `boolean BaseFarol.registrar(EventoFarol)` (**existe**); `FilaDeReenvio.oferecer(EnvelopePonte)` e `Optional<EnvelopePonte> proxima(Rota rota, long agoraMs)` (**propostos**) | `FilaDeReenvioTest.oferecerSemRotaDisponivelNadaSePerde`, `FilaDeReenvioTest.reenvioRespeitaTetoEsperaCrescente`, `RoteadorDeEnvelopesTest.reentregaDoMesmoIdentificadorNaoDuplica` | SQLite **real** em `@TempDir` (a régua de `BaseFarolTest`, sem mock de banco); suíte nunca abaixo dos 29 casos; `:desktop:runtimeClasspath` continua **1 módulo** | Fase 1 (F3) |
| **R2** | Ink Agenda — aviso local e discreto, sem nuvem paga | `MaquinaDeCores.avaliar(FatosDoEnlace): EstadoDoFarol` (**proposto**) sobre `EstadoDoFarol`/`CoresDoFarol.corDo` (**existem**); pintura por `PintorDoFarol` offscreen (**existe**) | `MaquinaDeCoresTest.silencioAcimaDoLimiteVaiAVermelho`, `MaquinaDeCoresTest.rotaAlternativaFicaEmAmarelo`, `PintorDoFarolTest.mudancaDeCorNaoAbreJanelaNemRoubaFoco` | varredura estática com resultado **0** em `hud/` e `ponte/`: `beep`, `requestFocus`, `toFront`, `Desktop.getDesktop`, `System.getenv`; e nenhum cliente HTTP/cloud no grafo de execução (medido: 1 módulo) | Fase 1 |
| **R3** | Hub — aviso de chegada com retorno de confirmação | `ResultadoRecebido RoteadorDeEnvelopes.receber(EnvelopePonte)` (devolve `GRAVOU`/`DUPLICADO` + `ACK` **proposto**); `GeradorDeIdentificador.deterministico(fonte, chaveDoFato)` (**proposto**) — mesmo fato, mesmo `identificador` | `RoteadorDeEnvelopesTest.ackDevolveOMesmoIdentificador`, `RoteadorDeEnvelopesTest.mesmoIdentificadorPorDuasRotasGeraUmaAnotacao`, `ProtocoloDeCorreioTest.assuntoPreservaIdentificador` (além de `CodificadorSppTest`, **verde hoje**) | o identificador tem de chegar **idêntico** por SPP e por correio no mesmo teste; `UNIQUE` + `INSERT OR IGNORE` na tabela `eventos` preservados; tipo novo só com direção declarada (§6) | contrato na Fase 1, laço na Fase 2 |
| **R4** | CSO Transportes — elo com contingência por SMS | `Rota SeletorDeRota.escolher(FatosDoEnlace)` e `Resumo ResumoDeEnvelope.resumir(EnvelopePonte, Orcamento)` (**propostos**). Onde mora: `EnvelopePonte` é do `:desktop`, e o `:android` **não** declara dependência de projeto — enquanto a frente de telefonia não existir, o resumo fica no `:desktop` (Java puro, testa sem Android SDK) e a movência para um módulo compartilhado é item aberto da Fase 3 com custo declarado (§6.1) | `ResumoDeEnvelopeTest.cabeUmSegmentoGsm7`, `ResumoDeEnvelopeTest.ucs2NaoPassaDe70Caracteres`, `ResumoDeEnvelopeTest.tresSegmentosAte459ComUdh`, `ResumoDeEnvelopeTest.identificadorSobreviveAoResumo`, `ResumoDeEnvelopeTest.corpoGrandeMarcaResumoEJamaisCorteMudo`, `SeletorDeRotaTest.semDadosMoveisUsaSms` | orçamento cobrado por **byte** (UTF-8/GSM-7) em teste puro, sem modem; assinatura de envio aceita **um** destinatário pareado — gate: quando o pacote `sms/` existir (não existe hoje), **0** métodos aceitando coleção de destinatários nele (prova material de "sem disparo em massa") | Fase 3 |

**Regras transversais (T1–T5)** — valem para as quatro e para qualquer frente:

1. **T1 — envelope congelado.** `EnvelopePonte` tem quatro campos e corpo de até
   2.048 bytes; **componente novo não entra por demanda de produto**. A prova não
   é teste de reflexo (asserção sobre contagem de campos é tautológica): o portão
   é o diff — mudança em `EnvelopePonte` exige item novo na seção 3.3, na §6.1 e
   autorização explícita do dono.
2. **T2 — tela nunca abre soquete.** Comunicação e persistência ficam fora da
   tela, nas duas pontas. Gate: **0** imports de `java.net`/API de Bluetooth em
   pacote de tela.
3. **T3 — transporte novo reusa o quadro.** `CodificadorSpp` é o serializador da
   camada 1 e o TCP/mDNS o reutiliza sem mudar o envelope. Gate: teste de
   paridade do `identificador` entre os serializadores ativos.
4. **T4 — dependência só com justificativa.** Nenhuma biblioteca nova sem item na
   §6.1. Gate medido: `:desktop:runtimeClasspath` = **1** módulo (zero
   transitivas) e `:desktop:testRuntimeClasspath` = **10 nós** (9 com jar + BOM).
5. **T5 — vantagem só é fechada em aparelho real.** O ensaio da seção 4.3 roda em
   hardware na Fase 2 (enlace) e na Fase 3 (SMS); enquanto não rodar, o registro
   diz **não medido** — "regra escrita" e "teste verde" não promovem vantagem a
   homologada.

**Ordem das ondas.** O-1 (Fase 1): T1+T2, `GeradorDeIdentificador`,
`RoteadorDeEnvelopes` e `FilaDeReenvio` com os testes de R1 e R3 (contrato),
`MaquinaDeCores` com os de R2 — tudo headless, sem SDK novo. O-2 (Fase 2):
`PonteSpp`/`CanalTcp` e o laço `PING`/`ACK` em aparelho físico, fechando o
critério de pronto de R3 nos dois sentidos. O-3 (Fase 3): `CanalSmtpImaps`,
`SeletorDeRota` e `ResumoDeEnvelope`/`SmsNativo`, fechando R4 com custo declarado.
O-4 (Fase 4): empacotamento e matriz de homologação, sem regra nova.

## 5. Riscos e limites conhecidos

| Risco | Mitigação prevista |
| --- | --- |
| Fabricantes suspendem o processo Android | serviço em primeiro plano, dispensa de bateria e matriz de homologação |
| Enlace cai com tela apagada | teste em aparelho real antes de fechar a Fase 2 |
| SMTP/IMAP com antispam, atraso ou bloqueio | correio como segunda via; enlace Bluetooth segue principal |
| Custo e política de SMS | SMS apenas como fonte de eventos; sem disparo em massa |
| Base WAL em pasta sincronizada | recusar ou avisar caminho sincronizado na instalação |
| Manutenção por uma pessoa | entregas pequenas, medidas e datadas; nada de ramo privado |
| Pressão de produto para inflar o Farol com recurso de negócio | **uma** vantagem por produto (seção 4.3); recurso sem ponta nas quatro vantagens ou em F1–F4 não entra |

## 6. Portões de qualidade

- `./gradlew test` sem falhas nem erros; `./gradlew build` limpo.
- Nenhuma dependência nova sem justificativa neste plano (seção 6.1, com as
  **3 coordenadas declaradas** justificadas item a item e o **grafo resolvido de
  10 nós** listado).
- Tipo novo de envelope só entra com **direção declarada** (Vagalume → Farol,
  Farol → Vagalume ou ambos) e com o comportamento do receptor escrito na
  seção 3.3.
- SPDX em todo fonte, `LICENSE` íntegra e DCO em todo commit.
- `README.md` e `docs/index.html` sem termos técnicos.
- Registro datado com números medidos, nunca promessa.
- Regra de projeto versionada em Markdown aberto (`AGENTS.md` ou este plano):
  decisão guardada só em pasta de ferramenta de IA/IDE conta como não decidida.
- Camada de comunicação nova só entra com padrão aberto nomeado (RFC/3GPP) e com
  o envelope da seção 3.3 preservado.
- **Regra anti-vazamento de domínio:** produto consumidor (PDV, Ink Agenda, Hub,
  CSO Transportes ou terceiro) se integra **chamando** o roteador/a fila, nunca
  abrindo campo novo no quadro SPP, na tabela `eventos` ou no assunto
  `FAROL/1/...`. Capacidade nova entra por interface e por frente das seções
  4.1/4.2, com a tabela produto × capacidade respeitada.
- **Escopo enxuto:** entrega nova aponta para **uma** das quatro vantagens da
  seção 4.3 ou para uma frente F1–F4 da seção 4.1. Sem essa ponta, não entra — e
  o ensaio medível da vantagem é parte do critério de pronto.
- **Regra R1–R4 e T1–T5 da seção 4.4:** nenhuma frente fecha sem o **teste
  nomeado** daquela regra verde na suíte forçada e sem o **portão** medido dela
  (contagem de ocorrências, grafo de dependências ou SQLite real em `@TempDir`).
  Regra escrita sem teste executado fica registrada como **não medido** (T5).

### 6.1 Justificativa escrita das dependências externas existentes

A regra da seção 1 exige, para cada biblioteca externa, **problema resolvido**,
**alternativas consideradas** e **custo de manutenção**. A medição de
2026-12-14 usou `./gradlew :desktop:dependencies --configuration
runtimeClasspath` e `testRuntimeClasspath`, o equivalente em `:android`, e a
leitura dos POMs em `~/.gradle/caches/modules-2/files-2.1`.

**Duas contagens, e elas não são a mesma coisa:**

| O que se conta | Número medido | Composição |
| --- | --- | --- |
| **Coordenadas declaradas** nos arquivos Gradle | **3** | `org.xerial:sqlite-jdbc:3.51.2.0` (`implementation`, só `:desktop`), `org.junit.jupiter:junit-jupiter:5.10.2` (`testImplementation`, os dois módulos) e `org.junit.platform:junit-platform-launcher` (`testRuntimeOnly`, **sem versão**) |
| **Nós do grafo resolvido** em `:desktop:testRuntimeClasspath` | **10** | os 3 declarados + **6** transitivos de teste (`junit-jupiter-api`, `-params`, `-engine` em 5.10.2; `junit-platform-commons`, `junit-platform-engine` em 1.10.2; `org.opentest4j:opentest4j:1.3.0`) + `org.junit:junit-bom:5.10.2`, que aparece como **restrição** e tem só POM |
| **Artefatos com jar** nessa mesma classe de execução | **9** | os 10 nós menos a BOM (sem jar) |
| **`:desktop:runtimeClasspath`** (o que é distribuído) | **1** | apenas `sqlite-jdbc`, **zero** transitivas |
| **`:android:testRuntimeClasspath`** | **9 nós / 8 com jar** | idem ao do `:desktop`, sem SQLite |

**Nada disso muda o inventário de escolha da casa:** os **seis** transitivos e a
BOM vêm do `org.junit:junit-bom` importado pelo próprio Jupiter, só em escopo de
teste, e nenhum deles entra no produto. A auditoria nomeou duas coordenadas; a
terceira (`junit-platform-launcher`) é declarada no build sem versão e passou a
ter justificativa própria abaixo. **Não há quarta coordenada declarada** — o que
existe além das três é resolução, não escolha.

Os três itens declarados seguem justificados um a um abaixo; os transitivos de
teste estão cobertos pela mesma família (EPL-2.0 lida no POM), exceto
`org.opentest4j:opentest4j`, cujo **POM não está no cache** local (só o jar),
então a licença **não foi lida** aqui e fica como lacuna declarada — irrelevante
enquanto o escopo for só teste, a conferir se um dia for distribuído.

#### `org.xerial:sqlite-jdbc:3.51.2.0` — `implementation`, só em `:desktop`

- **Problema resolvido:** a caderneta do Farol precisa ser arquivo único,
  consultável por instante e por tipo, com escrita resistente a queda de energia
  e com **chave de idempotência** que não duplique evento reentregue. O
  `BaseFarol` usa `PRAGMA journal_mode=WAL`, `synchronous=NORMAL`,
  `busy_timeout=5000` e índice único sobre o identificador — comportamento que
  arquivo texto não entrega e que a estação do usuário teria de reconstruir.
- **Alternativas consideradas:** (1) H2 ou HSQLDB em arquivo — motores Java
  puros, porém com pegada maior e o arquivo deixaria de ser o SQLite
  copiável/inspecionável que o suporte da casa usa; (2) Derby embutido — veio
  junto do JDK até o Java 9, saiu da distribuição, e o peso não se justifica
  para quatro consultas; (3) formato próprio em JSON/CSV — transação, índice,
  bloqueio e recuperação ficariam por nossa conta, o que significa reimplementar
  journaling com uma pessoa mantendo; (4) JPA/Hibernate sobre SQLite — camada de
  abstração pesada para o volume real do Farol e traria dependências transitivas
  novas; (5) JNI próprio contra o SQLite — custo de manutenção inaceitável.
- **Custo de manutenção:** uma linha de versão fixa no `desktop/build.gradle`.
  O `runtimeClasspath` do `:desktop` traz **somente** este artefato medido, com
  **zero** transitivas — é também o único item que chega ao produto. O
  `BaseFarolTest` abre SQLite real em diretório temporário, então
  troca de versão é validada pela própria suíte. Risco específico declarado: o
  jar embuta bibliotecas nativas por plataforma — trocar JDK ou sistema
  operacional exige re-medir (inclusive no empacotamento). Licença lida no POM:
  **Apache License 2.0**, tratada como compatível com a `GPL-3.0-or-later`
  (classificação da FSF); a palavra final sobre distribuição é do dono.
- **Saída registrada:** se um dia o SQLite pesar, o caminho é isolar o
  `BaseFarol` atrás de uma interface (o desenho já separa `persistencia/`), não
  reescrever o protocolo.

#### `org.junit.jupiter:junit-jupiter:5.10.2` — `testImplementation`, nos dois módulos

- **Problema resolvido:** os 29 casos precisam de asserção igual/lançamento,
  `@TempDir` para o banco real, execução em plataforma e descoberta por
  anotação. É o que sustenta o portão "sem regressão" da seção 6: recusa de
  quadro adulterado, ida e volta do envelope, ordenação e contagem na base.
- **Alternativas consideradas:** (1) JUnit 4 — API legada, sem `@TempDir`
  nativo, e o Gradle pediria outra configuração de plataforma; (2) TestNG —
  resolve, mas é menos padrão em projeto Java novo e não traz ganho para estes
  casos; (3) AssertJ sobre JUnit — asserções encadeadas agradáveis ao custo de
  mais uma biblioteca, enquanto a JDK e o Jupiter já cobrem o que os testes usam;
  (4) scripts de teste sem framework — perderia a régua comparável que o registro
  cita em cada passada.
- **Custo de manutenção:** zero no produto (não entra em `implementation` e não
  é empacotado). A versão é única para os dois módulos e a BOM
  `org.junit:junit-bom:5.10.2` alinha `api`, `params` e `engine`, então atualizar
  é mexer em uma string em cada `build.gradle` e rodar `--rerun-tasks
  --no-build-cache`. Licença lida no POM: **Eclipse Public License v2.0**; como o
  escopo é só teste, nada é distribuído com o Farol.

#### `org.junit.platform:junit-platform-launcher` — `testRuntimeOnly`, nos dois módulos

- **Por que está aqui:** a partir das versões atuais do Gradle, o lançador da
  plataforma JUnit precisa estar no classpath de execução de teste; sem ele a
  suíte não começa. É consequência de usar `useJUnitPlatform()`, não uma escolha
  de funcionalidade.
- **Alternativas consideradas:** declarar versão fixa (a BOM do Jupiter já
  resolve **1.10.2**, e fixar por conta criaria risco de divergir da família) ou
  usar outro motor de teste (não: os casos são Jupiter).
- **Custo de manutenção:** zero no produto. A versão **não é nomeada** no
  `build.gradle`; por isso este plano grava a versão **resolvida medida** (1.10.2
  em 2026-12-14) e registra que, se a BOM sair do grafo, a responsabilidade pela
  versão passa a ser nossa. Licença lida no POM: **Eclipse Public License v2.0**.

**Regra para dependência nova:** abrir item nesta seção 6.1 com os três campos
(problema resolvido, alternativas consideradas, custo de manutenção), a licença
lida no POM, o escopo Gradle pretendido (`implementation`,
`testImplementation`, `testRuntimeOnly`) e o efeito sobre a `GPL-3.0-or-later`.
Sem esse item escrito, a dependência não entra no build.

## 7. Fora de escopo até 2028

- Servidor central proprietário, conta obrigatória ou telemetria.
- Serviço de mensageria de fornecedor como caminho obrigatório: a travessia usa
  o e-mail do próprio usuário e o enlace local continua direto.
- Hardware adicional vendido pelo projeto.
- Publicação em loja de aplicativos (a distribuição prevista é por download
  direto), salvo decisão posterior registrada.
