<!--
  SPDX-License-Identifier: GPL-3.0-or-later
  Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato
-->

# AGENTS.md — memória aberta e portável do CaraCore Farol

Este arquivo é a **fonte de verdade versionada** do projeto. Qualquer pessoa,
ferramenta ou agente que abrir o repositório deve conseguir entender as
fronteiras, os protocolos e os critérios de pronto sem depender de conversa
anterior, de pasta oculta ou de produto de fornecedor.

**Regra de portabilidade:** nenhuma regra arquitetural, decisão de protocolo ou
contrato entre as duas pontas vive só em pastas proprietárias de uma única
IA/IDE. O que é decisão de projeto está em Markdown aberto neste repositório
(`AGENTS.md`, `README_nerd.md`, `docs/PLANO_DESENVOLVIMENTO.md`,
`docs/REGISTRO.md`). Pastas de ferramenta de IA/IDE — `.qoder/` e `.cursor/`,
já fora do versionamento nas linhas 62 e 63 do `.gitignore`, e outras do tipo
que ainda não estão nessa lista — **não** podem ser o único registro de nada:
se a regra não está em Markdown rastreado, ela conta como não decidida.

## 1. Identidade e fronteiras

| Nome | Onde mora | Papel |
| --- | --- | --- |
| **Vagalume** | Android (celular) | perna móvel: lê o que o Android permite, conversa com o SMS do próprio chip e envia os sinais pela ponte |
| **Farol** | Desktop (Windows 10/11 e Linux) | perna fixa: recebe, guarda no arquivo local, opera a segunda via de correio e desenha o feixe |

- Modelo **ponto a ponto (P2P) local-first**: o par é direto. Não há servidor
  central da Cara Core, não há conta obrigatória, não há telemetria.
- **Zero hardware extra**: só os rádios do celular e o Bluetooth do computador.
  Sem dongle, placa, modem ou roteador dedicado.
- **Comunicação bidirecional por contrato:** a conversa dos dois lados **vai e
  volta**. `SMS` e `EVENTO` sobem do Vagalume para o Farol; `PING` e `ACK`
  trafegam **nos dois sentidos** como sonda de enlace e confirmação de entrega.
  O código já é simétrico nos dois canais: `CodificadorSpp` tem `codificar` e
  `decodificar`/`decodificarLote`, e `RastreadorCorreio` tem `enviar` e
  `sincronizar`/`coletar`. Bidirecional **não** é exceção para regra de negócio:
  continua sendo plano de transporte e sinalização entre as duas pontas, em P2P
  local-first, sem servidor central e sem repassar estado a terceiros.
- **Agnóstico de negócio:** Vagalume e Farol falam **apenas entre si** como
  plano de transporte e sinalização. Eles entregam um **envelope limpo** para os
  aplicativos/sistemas clientes; nenhuma regra de PDV, agenda, ponto de
  retirada ou frota entra no protocolo da dupla. Produtos comerciais da casa são
  repositórios separados e o Farol não depende deles.
- **Os quatro produtos são consumidores, não donos do protocolo:** **CaraCore
  PDV**, **Ink Agenda**, **CaraCore Hub** e **CaraCore CSO Transportes** usam a
  dupla como **infraestrutura** — fila idempotente local, sinalização
  bidirecional, contingência fora de banda e sinal visual. Cada um aparece no
  protocolo apenas como texto livre dentro de `corpo` e como `identificador`
  escolhido por ele; capacidade nova de produto entra **por interface**, nunca
  por campo novo (ver §4.1 e a seção 4.2 do plano).
- Horizonte de trabalho declarado: **até 2028**. Datas são alvo, não promessa de
  release.

## 2. Stack, build e governança

| Item | Estado medido |
| --- | --- |
| Linguagem | **Java 21** nas duas frentes |
| Build | **Gradle multi-projeto** com wrapper versionado **8.11.1** (`settings.gradle`, `build.gradle`, `desktop/build.gradle`, `android/build.gradle`) |
| Módulos | `:desktop` (Farol) e `:android` (Vagalume, `java-library`: compila e testa **sem** Android SDK) |
| Suíte | **29 casos** = 28 do Farol + 1 do Vagalume; 0 falhas, 0 erros |
| Fontes | 25 arquivos Java com cabeçalho SPDX (`GPL-3.0-or-later`) |
| Licença | `GPL-3.0-or-later`, texto integral em `LICENSE` |
| DCO | **100%** dos commits com `Signed-off-by:` (`git commit -s`) |
| Mensagem de commit | **ASCII puro**, sem acento, sem emoji |
| Site | `https://farol.caracore.com.br/` (GitHub Pages `master:/docs`, `docs/CNAME`, HTTPS forçado) |
| Aplicativos | **nenhum** APK, instalador ou binário publicado |
| Dependências externas | **3 coordenadas declaradas** nos arquivos Gradle: `org.xerial:sqlite-jdbc:3.51.2.0` (`implementation`, só `:desktop`), `org.junit.jupiter:junit-jupiter:5.10.2` (`testImplementation`) e `org.junit.platform:junit-platform-launcher` (`testRuntimeOnly`, versão **não declarada**, resolvida em **1.10.2**). O **grafo resolvido** do `:desktop:testRuntimeClasspath` tem **10 nós** — **9 com jar** (os 3 declarados + `junit-jupiter-api`/`-params`/`-engine`, `junit-platform-commons`/`-engine` e `org.opentest4j:opentest4j:1.3.0`) + `org.junit:junit-bom:5.10.2` só como restrição (POM, sem jar). O `runtimeClasspath` do `:desktop` tem **1** módulo e **zero** transitivas. Justificativa escrita — problema, alternativas e custo de manutenção — na §6.1 de `docs/PLANO_DESENVOLVIMENTO.md`. Biblioteca nova sem essa justificativa registrada não entra |

Comandos da casa:

```sh
./gradlew test --rerun-tasks --no-build-cache   # contagem real, sem cache
./gradlew build                                 # build completo
```

`--rerun-tasks --no-build-cache` não é burocracia: tarefa `FROM-CACHE` ou
`UP-TO-DATE` **não** é execução, e a suíte só vale quando roda.

## 3. Matriz oficial de protocolos abertos

Sem aprisionamento a fornecedor: cada camada abaixo é padrão aberto,
implementável com bibliotecas da JDK/platform e verificável por qualquer
terceiro. A numeração de camada é também a ordem de dependência do desenho.

| Camada | Função | Protocolo aberto | Padrão | Estado no repositório |
| --- | --- | --- | --- | --- |
| **1 — enlace local direto** (sem internet, sem roteador) | canal primário da dupla | Bluetooth clássico **RFCOMM / SPP** (canal pareado Android ↔ PC) | perfil serial RFCOMM, porta SPP | **contrato implementado e testado** (`EnvelopePonte`, `CodificadorSpp`, `TipoDeMensagem`); soquete/pareamento reais ainda não existem |
| **1 — enlace local direto** (mesma LAN) | alternativa quando os dois estão na mesma rede | **TCP** direto + **mDNS / DNS-SD** para descoberta do par | RFC 6762 (mDNS), RFC 6763 (DNS-SD) | **planejado** — nenhum código de rede LAN nesta base |
| **2 — travessia WAN / redes bloqueadas** (fora de banda, sem servidor próprio) | segunda via quando o Bluetooth não alcança | e-mail federado: **SMTPS** (envio) + **IMAPS** (recepção/monitoramento) | SMTP (RFC 5321) sobre TLS via SUBMISSION (RFC 6409); IMAP (RFC 3501) com IDLE (RFC 2177) sobre TLS | **contrato implementado, transporte não**: `ProtocoloDeCorreio` (marcador), `CanalDeCorreio` (interface), `RastreadorCorreio` (fluxo); **não há cliente SMTP/IMAP** |
| **3 — contingência crítica de última milha** (sem dados móveis, sem internet) | aviso mínimo quando nada mais passa | **SMS nativo** pelo modem do próprio aparelho Android | 3GPP **TS 23.040** (SMS-SMS / GSM), API `android.telephony` do aparelho do usuário | **planejado** — o tipo `SMS` já existe no envelope; nenhuma rotina de telefonia escrita |

Limites de plataforma que a matriz carrega (medidos na especificação, seção 9):

- O Android limita varreduras (~4 a cada 2 minutos em primeiro plano, 1 a cada
  30 minutos em segundo) e entrega apenas o que se anuncia. Não é radar.
- MACs são aleatórios: ausência de sinal ≠ ausência do aparelho.
- Enlace cai com a tela apagada se o fabricante suspender o processo; por isso
  serviço em primeiro plano do tipo `connectedDevice` e dispensa de
  otimização de bateria são pré-requisito da Fase 2.
- Correio pode sofrer antispam, atraso e bloqueio, e o conteúdo sai do aparelho.
- SMS depende de permissão do Android e pode ter custo pela operadora; **nunca**
  disparo em massa.

## 4. Envelope único × transporte (separação estrita)

O **envelope é um só** e não conhece o meio físico. Um mesmo evento pode sair
por SPP, por TCP, por e-mail ou por SMS sem mudar de identidade.

Campos do envelope (`br.com.caracore.farol.ponte.EnvelopePonte`):

| Campo | Regra | Para que serve |
| --- | --- | --- |
| `tipo` | `SMS`, `PING`, `ACK`, `EVENTO` | tipo de sinal |
| `identificador` | `[A-Za-z0-9._-]{1,64}` | **chave de idempotência**: reentrega não duplica evento |
| `quandoMillis` | instante positivo em ms | ordenação e auditoria |
| `corpo` | UTF-8 com até **2.048 bytes** | carga útil compacta |

Direcionalidade declarada por tipo (`br.com.caracore.farol.ponte.TipoDeMensagem`):

| Tipo | Direção | Função | Prova na base |
| --- | --- | --- | --- |
| `EVENTO` | Vagalume → Farol | fato observado que entra na caderneta local | `CodificadorSppTest.loteIgnoraLinhasVazias` (ida e volta) |
| `SMS` | Vagalume → Farol | evento lido do chip do próprio aparelho | `CodificadorSppTest.crcRecusaCorpoAlterado` usa quadro `SMS` |
| `PING` | qualquer ponta → outra | sonda de enlace: "você está me ouvindo?" | `CodificadorSppTest.quadroComCorpoVazioFunciona` e `BaseFarolTest` (persistido) |
| `ACK` | receptor → emissor | confirmação de recebimento, que fecha a idempotência | `CodificadorSppTest.loteIgnoraLinhasVazias` e `BaseFarolTest` (persistido) |

Nenhum tipo novo entra sem dizer a direção e o que faz a ponta que o recebe. A
confirmação é **por envelope, não por conexão**: quem recebe grava o
`identificador` e devolve `ACK` com o mesmo `identificador`, então reentrega por
qualquer camada não duplica evento.

Tradução por transporte, mantendo o mesmo envelope:

- **SPP (camada 1):** uma linha ASCII, `FAROL/1|TIPO|ID|QUANDO_MS|CRC32|CORPO_BASE64`
  terminada em `\n`. O corpo vai em Base64 (infla ~4/3) e o CRC32 cobre cabeçalho
  + corpo.
- **Correio (camada 2):** o marcador vai no **assunto**,
  `FAROL/1/TIPO/ID/QUANDO_MS/CRC32`, e o corpo segue como texto da mensagem.
  Assunto que não casa com o prefixo é ignorado.
- **SMS (camada 3):** orçamento de 140 octetos por segmento
  (**160 caracteres GSM-7** ou **70 caracteres UCS-2**; concatenação com UDH
  permite ~459 caracteres GSM-7 em 3 segmentos). Consequência de projeto: o
  envelope **precisa caber em um segmento curto** para a contingência, então a
  camada de contingência transporta **resumo + ID**, nunca o corpo de 2.048
  bytes inteiro. Segmentação de SMS ainda **não** tem código.
- **TCP/mDNS (camada 1 LAN):** reutiliza o quadro da camada 1 sem mudança de
  envelope; a descoberta é por serviço DNS-SD, não por broadcast proprietário.

Invariantes que qualquer transporte novo tem de respeitar:

1. **Idempotência** por `identificador` — a base grava o evento uma vez.
2. **Compactação** — o envelope sobrevive ao caminho mais estreito (SMS).
3. **Detecção de corrupção** (CRC32) é integridade, **não autenticação**: a
   confiança vem do pareamento Bluetooth, da conta de e-mail do usuário e, no
   futuro, de HMAC por instalação (previsto, não implementado).
4. **Nenhuma regra de negócio de cliente** dentro do envelope.

### 4.1 Fronteira com os produtos consumidores

A tabela é o contrato de oferta: o que a dupla entrega para cada produto e o que
**jamais** entra no envelope, na tabela `eventos` ou no assunto `FAROL/1/...`.

| Produto | O que recebe da dupla | Frente do plano | O que fica fora do protocolo |
| --- | --- | --- | --- |
| **CaraCore PDV** | fila local que sobrevive a queda de rede/internet, aviso discreto na tela sem interromper a venda, contingência por correio/SMS, zero hardware no balcão | F1, F3 | item de venda, valor, cupom, cliente, campo de caixa |
| **Ink Agenda** | alerta local sem nuvem paga, operação discreta em equipe pequena, tolerância a oscilação de rede, isolamento do dado financeiro/de cliente | F1, F3 | nome de cliente, compromisso, título ou valor de cobrança |
| **CaraCore Hub** | aviso de chegada, `ACK`/`PING` que fecha a dúvida no balcão/portaria, travessia por correio atrás de NAT/firewall, operação sem central proprietária | F1, F2, F3 | código de rastreio, morador, volume, imagem de encomenda |
| **CaraCore CSO Transportes** | canal direto base ↔ celular do entregador, SMS nativo em área de sombra sem dados móveis, leitura imediata pelo feixe Azul/Amarelo/Vermelho | F1, F2, F3 | placa, rota, frete, carga, destinatário final |

- As **F1–F4** são as frentes de construção listadas na seção 4.1 de
  `docs/PLANO_DESENVOLVIMENTO.md`: F1 contrato agnóstico + laço `PING`/`ACK`,
  F2 camadas de transporte aberto, F3 fila local + *fallback* + telemetria
  visual, F4 justificativa formal de dependência.
- A cor do feixe é telemetria do **enlace** (Azul saudável, Amarelo
  negociando ou alternando rota, Vermelho contingência/alerta), nunca estado de
  negócio.
- Nenhum dos quatro produtos vive neste repositório e nenhum é requisito de
  build do Farol. A oferta é unilateral: quem quiser usa.

### 4.2 Uma vantagem principal por produto (régua anti-inflação)

Capacidade é o menu; **vantagem** é o motivo de pedir a dupla. Uma por produto,
com o ensaio que a demonstra (detalhe na seção 4.3 de
`docs/PLANO_DESENVOLVIMENTO.md`):

| Produto | A vantagem principal | Ensaio que prova |
| --- | --- | --- |
| **CaraCore PDV** | caixa que **não trava quando a rede cai**, com o estado da ligação ao celular sinalizado no computador sem atrapalhar a venda | fechar a rede e o enlace e concluir uma passada sem perder nada |
| **Ink Agenda** | **avisos locais e discretos sem nuvem paga** para equipe pequena (~10 pessoas) | aviso com internet desligada; sem janela ativa, sem som, sem sair da tela em uso |
| **CaraCore Hub** | **aviso de chegada com retorno de confirmação**, que derruba a dúvida no balcão/portaria/retirada | `ACK` com o mesmo `identificador` e reentrega que não vira duas anotações |
| **CaraCore CSO Transportes** | **elo direto base ↔ celular da rua com contingência por SMS** | sinal em área de sombra, sem dados móveis, com a cor certa na base |

- **Escopo enxuto:** recurso que não protege nenhuma das quatro vantagens nem
  serve a uma frente F1–F4 do plano não entra no escopo até 2028.
- Vantagem **não** vira campo de protocolo: ela é entregue pelas frentes e pelo
  `corpo` opaco. As telas do Farol e do Vagalume continuam sendo de enlace
  (painel, pareamento, histórico/contingência), nunca de negócio.
- **Etapa atual (2026-12-14):** as vantagens estão **fixadas** e a etapa de
  **regras tecnológicas de construção** foi escrita — tabela R1–R4 e transversais
  T1–T5 na seção 4.4 de `docs/PLANO_DESENVOLVIMENTO.md`, espelhadas na §4.3
  abaixo. Regra escrita **não** é código: nenhum dos nomes propostos existe ainda.

### 4.3 Regras de construção por vantagem (R1–R4)

Cada vantagem tem **interface chamada**, **teste nomeado** e **portão medido**
(detalhe e ordem das ondas na seção 4.4 do plano). Estado medido em `3da744e`: os
seis nomes de classe abaixo têm **0 ocorrências** em `desktop/src` e
`android/src` — são contrato, não código.

| Regra | Vantagem (§4.2) | Interface chamada | Teste nomeado | Portão medido |
| --- | --- | --- | --- | --- |
| **R1** | PDV — caixa não trava | `BaseFarol.registrar` (**existe**) + `FilaDeReenvio.oferecer/proxima` (propostos) | `FilaDeReenvioTest.oferecerSemRotaDisponivelNadaSePerde`, `RoteadorDeEnvelopesTest.reentregaDoMesmoIdentificadorNaoDuplica` | SQLite real em `@TempDir`; 29 casos mínimos; `runtimeClasspath` do `:desktop` = **1 módulo** |
| **R2** | Ink Agenda — aviso discreto | `MaquinaDeCores.avaliar` (proposto) sobre `EstadoDoFarol`/`CoresDoFarol`/`PintorDoFarol` (**existem**) | `MaquinaDeCoresTest.silencioAcimaDoLimiteVaiAVermelho`, `PintorDoFarolTest.mudancaDeCorNaoAbreJanelaNemRoubaFoco` | varredura **0** em `hud/`+`ponte/` de `beep`, `requestFocus`, `toFront`, `Desktop.getDesktop`, `System.getenv` (medido hoje: 0) |
| **R3** | Hub — aviso com confirmação | `RoteadorDeEnvelopes.receber` devolvendo `GRAVOU`/`DUPLICADO` + `ACK` e `GeradorDeIdentificador.deterministico` (propostos) | `RoteadorDeEnvelopesTest.ackDevolveOMesmoIdentificador`, `.mesmoIdentificadorPorDuasRotasGeraUmaAnotacao` | `identificador` idêntico por SPP **e** por correio no mesmo teste; `UNIQUE` + `INSERT OR IGNORE` intactos |
| **R4** | CSO — contingência por SMS | `SeletorDeRota.escolher` e `ResumoDeEnvelope.resumir(EnvelopePonte, Orcamento)` (propostos) | `ResumoDeEnvelopeTest.cabeUmSegmentoGsm7`, `.identificadorSobreviveAoResumo`, `.corpoGrandeMarcaResumoEJamaisCorteMudo` | orçamento por **byte** em teste puro (sem modem); envio só para **um** destinatário pareado |

Transversais: **T1** o envelope não ganha campo por pedido de produto (mudança em
`EnvelopePonte` exige item novo na seção 3.3 do plano, §6.1 e autorização do
dono — teste de reflexo não conta como prova); **T2** tela nunca abre soquete;
**T3** transporte novo reusa `CodificadorSpp`; **T4** dependência só com
justificativa; **T5** vantagem só se homologa em aparelho real — sem ensaio
rodado, o registro diz **não medido**.

## 5. O que existe hoje × o que é contrato

| Existe e roda | Contrato escrito, código não existe |
| --- | --- |
| codificação/decodificação do quadro SPP com CRC, limites e rejeição de quadro inválido | abertura do socket RFCOMM, pareamento e reconexão em aparelho real |
| os quatro tipos do envelope (`SMS`, `PING`, `ACK`, `EVENTO`) e a ida e volta testada nos dois canais | laço automático de resposta: quem recebe um `PING` e devolve `ACK` sem intervenção |
| marcador de correio, `CanalDeCorreio` e fluxo de coleta do `RastreadorCorreio` | cliente SMTPS/IMAPS atrás da interface |
| HUD de três cores, feixe, protetor de tela, base SQLite em WAL | telas do Farol e do Vagalume, instaladores, APK |
| módulo Vagalume como `java-library` com 1 teste | Android Gradle Plugin, permissões, serviço em primeiro plano, SMS nativo |
| idempotência **de gravação**: `BaseFarol.registrar` usa `INSERT OR IGNORE` e devolve `true` na primeira escrita, `false` na reentrega | fila **de reenvio** com estado por envelope (`PENDENTE`/`ENVIADO`/`CONFIRMADO`), teto de tentativas e escolha de rota |
| oferta descrita para quatro produtos consumidores (§4.1) | adaptador interno de qualquer um desses produtos — e não deve existir aqui |
| site e domínio próprios publicados | nada publicado de aplicativo |

Ao descrever o projeto, use essas palavras: **previsto**, **contrato**,
**implementado**, **publicado**. Não misture as quatro.

## 6. Blindagem da camada leiga

`README.md` e `docs/index.html` falam com pessoas fora da oficina. É **proibido**
que qualquer um destes termos apareça no **texto visível** desses dois arquivos:

`P2P`, `RFCOMM`, `SPP`, `SMTP`, `IMAP`, `SQLite`, `WAL`, `NAT`, `Gradle`,
`Java`, `MVC`, `HUD`, `DCO`, `CNAME`, `SEO`, `JSON-LD`, `Sitemap`,
`Open Graph`, `Twitter`.

- Os rótulos técnicos ficam em `AGENTS.md`, `README_nerd.md`,
  `docs/PLANO_DESENVOLVIMENTO.md` e `docs/REGISTRO.md` — ou no cabeçalho
  (`<head>`) da página, que não é texto visível.
- A varredura é por limite de palavra, em corpo visível, e o resultado tem de
  ser **0**.
- A vitrine leiga também não promete download: enquanto não houver binário
  publicado, a página diz que ainda não há aplicativo para instalar.

## 7. Como trabalhar neste repositório

1. Toda entrega pequena, **medida** e **datada** em `docs/REGISTRO.md`. O
   registro cita números medidos (testes, bytes, hashes, respostas HTTP) e
   nunca hash inventado: a entrada que fecha um trabalho registra o commit
   anterior, e o próprio commit fica na entrada seguinte.
2. `git commit -s` sempre, mensagem em **ASCII puro**.
3. Sem dependência nova sem justificativa escrita (problema resolvido,
   alternativa considerada e custo de manutenção) no plano.
4. Não reescrever histórico publicado sem pedido explícito do dono; quando
   autorizado, usar `--force-with-lease` e provar que as árvores são idênticas.
5. Não tocar em outros repositórios do ecossistema nem acessar chaves/credenciais
   ao executar uma passada do Farol.
6. Antes de afirmar que algo está no ar, medir: resposta HTTP, tamanho e
   `sha256` do conteúdo servido contra o blob do `HEAD`.
7. Se uma decisão existir só em ferramenta de IA, ela **não existe** para o
   projeto: escreva-a aqui.
8. Consumidor novo (produto da casa ou de terceiro) entra **pela interface** de
   entrega do envelope, nunca por campo novo no quadro SPP, na tabela `eventos`
   ou no assunto do correio. A matriz produto × capacidade está na §4.1 e as
   frentes de construção F1–F4 na seção 4.1 do plano.

## 8. Referências

- Especificação técnica: [README_nerd.md](README_nerd.md)
- Plano com fases até 2028: [docs/PLANO_DESENVOLVIMENTO.md](docs/PLANO_DESENVOLVIMENTO.md)
- Diário datado da oficina: [docs/REGISTRO.md](docs/REGISTRO.md)
- Guia de contribuição e DCO: [CONTRIBUTING.md](CONTRIBUTING.md)
- Página pública: `https://farol.caracore.com.br/`
