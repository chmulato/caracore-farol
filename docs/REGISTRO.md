# Registro da oficina — CaraCore Farol

Histórico datado das decisões e entregas do projeto aberto até 2028. Cada
entrada aponta para o commit quando ele já existe; o que depende de um commit
futuro é declarado como tal, nunca com hash inventado.

## 2026-12-13 — Abertura inicial (`e7c40a3`)

- Repositório local criado na branch `master`, com `origin` apontando para
  `https://github.com/chmulato/caracore-farol.git` (público).
- `LICENSE` com o texto integral da GNU GPL v3 (35.149 bytes, idêntico ao
  oficial).
- `CONTRIBUTING.md` com DCO obrigatório (`git commit -s`) a partir de
  2026-12-13.
- `.gitignore` para Java/Maven, Android/Gradle, Python, Node e SQLite/WAL.
- Núcleo Java 21: HUD do mascote, ponte SPP, correio de rastreio e SQLite WAL,
  com 28 testes verdes.

## 2026-12-13 — Alinhamento ao Card de Produto 2028 (`6ca3665`)

- Zero hardware extra explicitado: Bluetooth pareado, sem placa, dongle, modem
  ou roteador Wi-Fi dedicado.
- Trio Eco + Gasparzinho + Gaspar com papéis explícitos.
- CTA com os nomes comerciais: CaraCore PDV, Ink Agenda, CaraCore Hub e
  CaraCore CSO.
- Aviso de marca própria no `CONTRIBUTING.md`.

## 2026-12-13 — Abertura da oficina: README leigo, guia técnico e mascote

- `README.md` reescrito para leigos, com explicação sem jargão, três cores,
  estado honesto da base, CTA e ponte para o guia técnico.
- `README_nerd.md` criado com arquitetura, contratos SPP, correio SMTP/IMAP,
  esquema SQLite WAL, HUD, endereços públicos e limites.
- `assets/mascote-farol.svg` criado como vetor próprio, com cabeçalho SPDX,
  copyright, licença GPL-3.0-or-later e aviso de marca sem vínculo com
  personagens de terceiros.
- Endereços padronizados sem DNS dedicado: GitHub, raw, jsDelivr e a vitrine
  `download.caracore.com.br`.
- `CONTRIBUTING.md` ajustado para separar o que é licenciado pela GPL (código e
  vetor) do que permanece reservado (marca, nome e identidade visual).
- Testes da árvore: 28 executados, 0 falhas, 0 erros.
- Envio ao remoto autorizado nesta rodada. A prova com o hash real é registrada
  na entrada seguinte, depois do push.

## 2026-12-13 — Envio ao remoto comprovado (`0327331`)

- `git push origin master` concluído com exit 0: branch `master` criada no
  remoto público.
- Prova no momento do envio: `origin/master` =
  `032733165a9d3e2c73acfd4ce108142a8b9f853b`, igual ao `HEAD` local.
- Árvore limpa e 28 testes verdes (0 falhas, 0 erros) na árvore medida.
- Os endereços GitHub, raw e jsDelivr passam a resolver a partir deste envio.
- Este próprio registro é o commit seguinte, só de documentação, também
  enviado; não altera código nem testes. O HEAD final é conferido no relatório
  de entrega.

## 2026-12-13 — Página pública em GitHub Pages (`master`/`docs`)

- GitHub Pages confirmado publicando de `master`, pasta `/docs`, com HTTPS
  forçado e **sem `CNAME`** — nenhum domínio próprio é declarado enquanto o DNS
  não existir.
- `docs/index.html` criado em UTF-8 puro, sem BOM: apresentação leiga do
  CaraCore Farol (horizonte 2028, `GPL-3.0-or-later`, Android pareado por
  Bluetooth ao desktop, sem hardware extra), as três cores, estado honesto da
  base e CTA para CaraCore PDV, Ink Agenda, CaraCore Hub e CaraCore CSO.
- `docs/assets/mascote-farol.svg` criado como cópia idêntica do vetor de
  `assets/` (mesmo SHA-256), para a página não depender de CDN externo.
- `README.md` e `README_nerd.md` apontam para o endereço oficial
  `https://chmulato.github.io/caracore-farol/`.
- Testes da árvore: 28 executados, 0 falhas, 0 erros.
- Envio ao remoto autorizado nesta rodada; a prova com o hash real é
  registrada na entrada seguinte, depois do push.

## 2026-12-13 — Página pública comprovada (`1722b61`)

- `git push origin master` concluído com exit 0: `9e1184e..1722b61`.
- No momento do envio, `origin/master` =
  `1722b61ca86d97f6e0f5d7f87219b6c84c52e5f0`, igual ao `HEAD` local.
- GitHub Pages segue publicando de `master`, pasta `/docs`, com HTTPS forçado e
  sem `CNAME`; endereço oficial: <https://chmulato.github.io/caracore-farol/>.
- Testes da árvore: 28 executados, 0 falhas, 0 erros. Árvore limpa.
- Este próprio registro é o commit seguinte, só de documentação, e também é
  enviado; não altera código, página ou testes. O HEAD final e o estado do
  GitHub Pages são conferidos no relatório de entrega.

## 2026-12-13 — CTA com links e rastreio da master

- `README.md` passa a linkar os quatro produtos comerciais — CaraCore PDV,
  Ink Agenda, CaraCore Hub e CaraCore CSO — para o portfólio
  (`https://www.caracore.com.br`), com a mesma descrição curta usada em
  `docs/index.html`. O CTA deixa de ser apenas nominal.
- A branch local `master` passa a rastrear `origin/master`
  (`git branch --set-upstream-to=origin/master master`): `git status` mostra à
  frente/atrás e `git pull`/`git push` funcionam sem argumentos. É configuração
  do clone; o remoto não muda por isso.
- Testes da árvore: 28 executados, 0 falhas, 0 erros.
- Esta entrada acompanha o commit que fecha a rodada; o hash, o push e o estado
  final são conferidos no relatório de entrega.

## 2026-12-13 — Envio do CTA com links comprovado (`7b2596f`)

- `git push origin master` concluído com exit 0: `56b106d..7b2596f`.
- No momento do envio, `origin/master` =
  `7b2596fbcdd18d11fd0b6f33711c2baf54ed53a5`, igual ao `HEAD` local
  (divergência `0 0`), com árvore limpa e a master local rastreando
  `origin/master`.
- Conteúdo enviado: só documentação (`README.md` e `docs/REGISTRO.md`), sem
  alteração de código, página ou testes. Testes da árvore medida: 28
  executados, 0 falhas, 0 erros.
- GitHub Pages: build do commit `7b2596f` = `built`; o `/REGISTRO.md` servido
  passou a exibir a entrada anterior.
- O endereço `raw.githubusercontent.com` serviu a cópia antiga do README por
  alguns minutos (cache do CDN); a API do GitHub, no mesmo instante, já
  devolvia o texto novo. O raw refrescou sozinho logo depois.
- Este próprio registro é o commit seguinte, só de documentação, e também é
  enviado; não altera código, página ou testes. O HEAD final é conferido no
  relatório de entrega.

## 2026-12-13 — Reauditoria final após as ressalvas (`87c6eec`)

- Reauditoria READ-ONLY da bancada e da vitrine em `87c6eec`, já com as duas
  ressalvas anteriores corrigidas e publicadas; tudo remedido do zero.
- Repositório: `HEAD` = `origin/master` = `87c6eec` (divergência `0 0`),
  árvore limpa e master local rastreando `origin/master`; 0 etiquetas e
  nenhum `CNAME` local ou remoto.
- Licença e DCO: `LICENSE` com `sha256 3972dc97…`, idêntico ao texto oficial
  GPLv3; 8/8 commits com `Signed-off-by`; cabeçalho SPDX em 23/23 fontes
  `.java`, no `pom.xml` e nos vetores.
- Testes da árvore medida: 28 executados, 0 falhas, 0 erros, 0 pulados
  (`BUILD SUCCESS`, 3,283 s).
- README: mascote exibido, horizonte 2028, pareamento RFCOMM/SPP, Windows
  10/11 e Linux, estado honesto e os quatro produtos linkados no portfólio;
  todos os destinos respondem 200. Constantes do guia técnico batem com o
  código.
- GitHub Pages: build de `87c6eec` = `built`, `source: master:/docs`, HTTPS
  forçado e sem `CNAME`; `index.html` e vetor do mascote servidos idênticos
  aos do `HEAD`.
- Veredito: **PRONTO PARA 2028**, sem ressalva aberta. Permanecem como
  escolhas declaradas: nenhuma etiqueta de versão, nenhum domínio próprio e
  nenhum binário publicado.
- Este próprio registro é o commit seguinte, só de documentação, e também é
  enviado; não altera código, página ou testes. O HEAD final é conferido no
  relatório de entrega.

## 2026-12-13 — Limites de plataforma documentados e publicados (`92807e8`)

- Ajustes de documentação da auditoria de factibilidade aplicados em
  `README.md`, `README_nerd.md` e `docs/index.html`: núcleo portável separado
  dos módulos só de desktop, limites do Android (permissões, serviço em
  primeiro plano, Doze, reconexão e tela apagada), SMS e correio (custo,
  política do Play, Anatel 11/2026 e marcador não autenticado), varredura
  Wi-Fi sem modo monitor e com throttling, e base SQLite WAL em disco local.
- `git push origin master` concluído com exit 0: `bb27ce7..92807e8`.
- No momento do envio, `origin/master` =
  `92807e8e9b90bf46b8b136903e5007fe6cfedf5e`, igual ao `HEAD` local
  (divergência `0 0`), com árvore limpa.
- Testes da árvore medida: 28 executados, 0 falhas, 0 erros (só documentação,
  nenhum arquivo de código tocado).
- GitHub Pages: build do commit `92807e8` = `built`; a página servida ficou
  idêntica ao `docs/index.html` do `HEAD` (`sha256 6d31bd8b…`) e passou a
  exibir as notas novas.
- Este próprio registro é o commit seguinte, só de documentação, e também é
  enviado; não altera código, página ou testes. O HEAD final é conferido no
  relatório de entrega.

## 2026-12-13 — Definição da dupla Vagalume + Farol

- Dupla definida no projeto: **Vagalume** é a perna móvel, no celular Android,
  unindo **Eco + Gasparzinho**; **Farol** é a perna fixa, no desktop Windows
  10/11 e Linux, unindo **Gaspar + HUD**.
- Vagalume: desenho-alvo em Kotlin/Android padrão, com SMS nativo, varredura
  BLE/Wi-Fi e socket/ponte serial Bluetooth RFCOMM/SPP, sem hardware externo. O
  aplicativo ainda não foi publicado e o repositório não contém fontes Kotlin.
- Farol: receptor RFCOMM/SPP, rastreador SMTP/IMAP fora de banda, persistência
  SQLite WAL e HUD/protetor de tela com feixe Azul (pareado/saudável), Amarelo
  (negociando/buscando par) e Vermelho (alerta/contingência SMS ou enlace
  perdido).
- `README.md` reescrito como história da dupla para leigos; `README_nerd.md`
  mapeia os dois lados e separa o que é desenho do que já existe; a página
  `docs/index.html` apresenta Vagalume e Farol, mantendo horizonte 2028,
  `GPL-3.0-or-later` e o CTA dos quatro produtos.
- Novos vetores próprios em `assets/` e `docs/assets/`:
  `vagalume.svg` e `dupla-vagalume-farol.svg`, com cabeçalho SPDX, cópia
  idêntica para o Pages e aviso de marca sem vínculo com terceiros.
- Nenhum `CNAME`; nenhum aplicativo Android ou desktop publicado. Testes da
  árvore: 28 executados, 0 falhas, 0 erros.
- Commit assinado da dupla: `b3fb3aac9a7e15074726103ea37592d07295c788`.
  `git push origin master` concluído com exit 0: `4bd370c..b3fb3aa`.
- No momento do envio, `origin/master` =
  `b3fb3aac9a7e15074726103ea37592d07295c788`, igual ao `HEAD` local
  (divergência `0 0`), com árvore limpa.
- Testes reexecutados na árvore publicada: 28 executados, 0 falhas, 0 erros,
  0 ignorados.
- GitHub Pages: build do commit `b3fb3aa` = `built`; a página servida ficou
  idêntica ao `docs/index.html` do `HEAD` (`sha256 00eb712b…`), e os vetores
  `vagalume.svg`, `dupla-vagalume-farol.svg` e `mascote-farol.svg` responderam
  200 com `sha256` igual ao local.
- Este próprio registro é o commit seguinte, só de documentação, e também é
  enviado; não altera código, página ou testes. O HEAD final é conferido no
  relatório de entrega.

## 2026-12-13 — Limpeza leiga publicada (`cc62646`)

- `README.md` e `docs/index.html` ficaram livres de siglas e jargão técnico
  (RFCOMM/SPP, SMTP/IMAP, SQLite, WAL, Kotlin, Gradle, HUD, DCO, CNAME,
  `master`/`docs` e local-first); os termos continuam no `README_nerd.md`, que
  segue acessível pelo link “Especificação técnica”.
- Commit assinado da limpeza:
  `cc62646ee942ac1698d49b272a42498f240a7591`, filho de `4b22ba9`, com
  `Signed-off-by` (14/14 commits assinados).
- Estado medido: `origin/master` =
  `cc62646ee942ac1698d49b272a42498f240a7591`, igual ao `HEAD` local
  (divergência `0 0`), com árvore limpa.
- Testes da árvore medida: 28 executados, 0 falhas, 0 erros, 0 pulados.
- GitHub Pages: build do commit `cc62646` = `built`; a página servida ficou
  idêntica ao `docs/index.html` do `HEAD` (`sha256 afc96d35…`) e sem os termos
  técnicos no texto visível.
- Esta entrada e a consolidação P2P seguinte são publicadas no commit de
  documentação desta rodada; o HEAD final é conferido no relatório de entrega.

## 2026-12-13 — Consolidação do foco ponto a ponto (P2P)

- `README_nerd.md` passa a nomear explicitamente o modelo **ponto a ponto
  (peer-to-peer / P2P) local-first**: par direto **Vagalume** (Android) ↔
  **Farol** (desktop) por Bluetooth clássico RFCOMM/SPP, sem servidor central
  proprietário nem hardware extra.
- O correio fora de banda fica descrito como apoio opcional para atravessar
  redes e NATs quando o alcance direto do Bluetooth não basta, sempre pela
  conta de e-mail do próprio usuário.
- Honestidade do código: o núcleo implementa o marcador, o protocolo e o
  `RastreadorCorreio` sobre a interface `CanalDeCorreio`; o transporte
  **SMTP/IMAP é previsto atrás da interface e ainda não está implementado**.
- `README.md` e `docs/index.html` permanecem sem jargão técnico (P2P,
  peer-to-peer, RFCOMM, SPP, SMTP, IMAP, SQLite, WAL, NAT, Kotlin, Gradle, HUD,
  local-first, DCO, CNAME): 0 ocorrências.
- Validação da árvore: UTF-8 sem BOM, LICENSE `GPL-3.0-or-later`, SPDX 23/23,
  sem `CNAME` e 28 testes com 0 falhas. Commit assinado e Pages conferidos no
  relatório de entrega.

## 2026-12-13 — Rearranjo profissional: Desktop e Android

- `.gitignore` reorganizado por stack (Java/Maven, Android/Gradle, SQLite,
  IDEs e sistemas operacionais), com exceção explícita para preservar
  `gradle-wrapper.jar` se o wrapper Android vier a ser usado.
- O `pom.xml` da raiz virou agregador de governança; o módulo `desktop/`
  recebeu `pom.xml` e `src/` por `git mv`, mantendo `mvn test` na raiz.
- Os 23 arquivos Java seguem com SPDX `GPL-3.0-or-later`; a suíte permanece
  com 28 testes, 0 falhas e `BUILD SUCCESS`.
- `android/README.md` registra o escopo do Vagalume para 2028, sem projeto
  Gradle, fontes Kotlin, dependências ou binário inventados.
- `README_nerd.md` documenta o arranjo `desktop/` + `android/`, o modelo P2P
  local-first e a honestidade do transporte SMTP/IMAP (previsto, não
  implementado); `README.md` e `docs/index.html` seguem sem jargão.
- Commit assinado do rearranjo:
  `2f69f001187989b406f2048244de0b191f7505ae`. `git push origin master`
  concluído com exit 0: `b1dc675..2f69f00`.
- No momento do envio, `origin/master` =
  `2f69f001187989b406f2048244de0b191f7505ae`, igual ao `HEAD` local
  (divergência `0 0`), com árvore limpa.
- Testes reexecutados com `mvn clean test` na raiz: 28 executados, 0 falhas,
  0 erros, 0 ignorados e `BUILD SUCCESS`; 23/23 fontes Java com SPDX.
- GitHub Pages: build do commit `2f69f00` = `built`; a página servida ficou
  idêntica ao `docs/index.html` do `HEAD` (`sha256 afc96d35…`), o
  `/REGISTRO.md` servido ficou idêntico ao local (`sha256 59ab6e56…`) e os três
  vetores responderam 200 com `sha256` igual ao local.
- Este próprio registro é o commit seguinte, só de documentação, e também é
  enviado; não altera código, página ou testes. O HEAD final é conferido no
  relatório de entrega.

## 2026-12-13 — Fechamento do registro do rearranjo (`6aa5eb5`)

- Commit assinado do registro:
  `6aa5eb544678028471c94285f94195b8c4a19dd5`. `git push origin master`
  concluído com exit 0: `2f69f00..6aa5eb5`.
- No momento do envio, `origin/master` =
  `6aa5eb544678028471c94285f94195b8c4a19dd5`, igual ao `HEAD` local
  (divergência `0 0`), com árvore limpa.
- Testes da árvore: 28 executados, 0 falhas, 0 erros, 0 ignorados e
  `BUILD SUCCESS`; o commit do registro não toca código.
- GitHub Pages: build do commit `6aa5eb5` = `built`; a página servida ficou
  idêntica ao `docs/index.html` (`sha256 afc96d35…`), o `/REGISTRO.md` servido
  ficou idêntico ao local (`sha256 4afcc80e…`) e os três vetores responderam
  200 com `sha256` igual ao local.
- Este próprio registro é o commit seguinte, só de documentação, e também é
  enviado; não altera código, página ou testes. O HEAD final é conferido no
  relatório de entrega.

## 2026-12-13 — Fechamento do registro anterior (`d0b4ac1`)

- Commit assinado que publicou a entrada do `6aa5eb5`:
  `d0b4ac1dcd1e4d73737a4b9660c1a86c855fc459`, com
  `docs(registro): registra o HEAD 6aa5eb5, o Pages e os testes`.
  `git push origin master` concluído com exit 0: `6aa5eb5..d0b4ac1`.
- No momento do envio, `origin/master` =
  `d0b4ac1dcd1e4d73737a4b9660c1a86c855fc459`, igual ao `HEAD` local
  (divergência `0 0`), com árvore limpa.
- Testes da árvore: 28 executados, 0 falhas, 0 erros, 0 ignorados e
  `BUILD SUCCESS`; o commit do registro não toca código.
- GitHub Pages: build do commit `d0b4ac1` = `built`
  (`2026-12-13T21:10:15Z`), com `source: master:/docs`, HTTPS forçado e sem
  `CNAME`; a página servida ficou idêntica ao `docs/index.html`
  (`sha256 afc96d35…`), o `/REGISTRO.md` servido ficou idêntico ao local
  (`sha256 61b04f87…`), já com a entrada do `6aa5eb5`, e os três vetores
  responderam 200 com `sha256` igual ao local.
- Este próprio registro é o commit seguinte, só de documentação, e também é
  enviado; não altera código, página ou testes. O HEAD final é conferido no
  relatório de entrega.

## 2026-12-13 — Migração para Java + Gradle nas duas frentes

- Decisão oficial: **Vagalume (Android) e Farol (Desktop) são Java**, sob uma
  única construção **Gradle multi-projeto**. Os `pom.xml` da raiz e de
  `desktop/` foram removidos; não há dois sistemas de build concorrentes.
- `settings.gradle` declara os projetos `:desktop` e `:android`; o
  `build.gradle` da raiz aplica `java-library` aos dois, fixa
  `sourceCompatibility`/`targetCompatibility` em Java 21, codificação UTF-8 e
  `useJUnitPlatform()`.
- Wrapper versionado: `gradlew`, `gradlew.bat`,
  `gradle/wrapper/gradle-wrapper.jar` e `gradle-wrapper.properties` apontando
  para a distribuição 8.11.1 (a mesma já presente no cache local); o
  `.gitattributes` fixa LF no `gradlew` e CRLF no `gradlew.bat`.
- `desktop/build.gradle` preserva `sqlite-jdbc` e `junit-jupiter`; os 23
  arquivos Java e os 28 testes do Farol continuam intactos.
- `android/build.gradle` usa `java-library` com um módulo Java do **Vagalume**
  (`br.com.caracore.farol.vagalume.Vagalume`) e 1 teste; compila e testa sem
  Android SDK instalado. A transição futura para o Android Gradle Plugin troca
  apenas esse arquivo: `com.android.application` no lugar de `java-library`,
  `sourceCompatibility`/`targetCompatibility` nas versões aceitas pelo AGP e
  fontes mantidas em `src/main/java`, sem mudar de linguagem.
- `README_nerd.md`, `desktop/README.md`, `android/README.md` e
  `CONTRIBUTING.md` passam a instruir `./gradlew test` (no Windows,
  `gradlew.bat test`); o `.gitignore` ganha o comentário que preserva o wrapper.
  `README.md` e `docs/index.html` seguem intactos, sem jargão.
- Validação: `./gradlew clean build` = `BUILD SUCCESSFUL`; `./gradlew test
  --no-build-cache --rerun-tasks` executou 29 casos (28 do Farol e 1 do
  Vagalume), 0 falhas, 0 erros e 0 ignorados. 25/25 fontes Java com SPDX;
  `LICENSE` íntegra (`sha256 3972dc97…`); sem `CNAME`; UTF-8 sem BOM.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-13 — Verificação sem alterações (`fe03174`)

- Passada de verificação sobre o build Gradle publicado em `fe03174`:
  `git status --short` vazio e `HEAD` = `origin/master` =
  `fe031742fe95f270f46d78fa3ce48d9a8f118bf6` (divergência `0 0`); nada a
  commitar.
- Testes forçados com `./gradlew test --no-build-cache --rerun-tasks`: 29
  executados (28 do Farol e 1 do Vagalume), 0 falhas, 0 erros, 0 ignorados e
  `BUILD SUCCESSFUL`.
- GitHub Pages: build do commit `fe03174` = `built`
  (`2026-12-13T22:40:30Z`), com `source: master:/docs`, HTTPS forçado e sem
  `CNAME`; `docs/index.html` (`sha256 afc96d35…`) e `/REGISTRO.md`
  (`sha256 ba44723f…`) servidos idênticos aos locais, e os três vetores
  responderam 200 com `sha256` igual ao local.
- Integridade reconferida: 25/25 fontes Java com SPDX, `LICENSE` com
  `sha256 3972dc97…`, 0 `CNAME`, 0 termos técnicos em `README.md` e
  `docs/index.html`, e 0 etiquetas no `HEAD`.
- Este próprio registro é o commit seguinte, só de documentação, e também é
  enviado; não altera código, página ou testes. O HEAD final é conferido no
  relatório de entrega.

## 2026-12-13 — Domínio próprio `farol.caracore.com.br`

- `docs/CNAME` criado com o conteúdo exato `farol.caracore.com.br`, em UTF-8
  sem BOM e com quebra de linha LF; não há outro `CNAME` na raiz e o
  `.gitignore` não bloqueia o arquivo.
- DNS conferido antes do envio: `farol.caracore.com.br` resolve para
  `2606:50c0:8001::153`, endereço do GitHub Pages, coerente com o `CNAME` para
  `chmulato.github.io`.
- GitHub Pages pela API autenticada: branch padrão `master`, publicação de
  `master`/`docs` e `cname` = `farol.caracore.com.br`. A primeira tentativa de
  forçar HTTPS foi recusada com `The certificate does not exist yet`
  (HTTP 404); o certificado ficou em `authorization_pending`. O HTTPS forçado
  será ligado quando o certificado for aprovado.
- `README_nerd.md` §7 passa a listar o domínio próprio como endereço principal,
  com `chmulato.github.io` como alternativa; `README.md` e `docs/index.html`
  seguem intactos e sem jargão. O `<link rel="canonical">` da página ainda
  aponta para `chmulato.github.io`, ajuste que fica para pedido próprio.
- Suíte: `./gradlew test` = `BUILD SUCCESSFUL` (29 casos, 0 falhas, 0 erros).
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-13 — Plano de desenvolvimento até 2028

- `docs/PLANO_DESENVOLVIMENTO.md` criado (155 linhas, UTF-8 sem BOM, cabeçalho
  `GPL-3.0-or-later` e alinhamento DCO), com visão e princípios, linha de base
  medida em `431c95f`, desenho MVC leve das telas do Farol e do Vagalume, fases
  e marcos até 2028, riscos e portões de qualidade.
  `sha256 293a910f…`.
- Linha de base registrada no plano: Gradle multi-projeto em Java 21
  (`:desktop` e `:android`), 29 testes verdes, `RastreadorCorreio` sobre
  `CanalDeCorreio` com transporte SMTP/IMAP previsto e não implementado,
  `:android` como `java-library` aguardando o Android Gradle Plugin e site em
  `farol.caracore.com.br` via `docs/CNAME`.
- `README_nerd.md` passa a apontar para o plano na abertura e na seção 10.
- `README.md` e `docs/index.html` seguem intactos, com 0 termos técnicos.
- Suíte: 29 casos, 0 falhas, 0 erros e `BUILD SUCCESSFUL`.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-13 — Assinaturas reescritas, domínio no rodapé e envio forçado

- A reescrita local corrigiu a assinatura dos commits criados a partir do
  `CNAME`: `6001ddf → 5ac7970`, `a14a90b → 431c95f` e `f3b872a → 9c922d0`. As
  árvores são idênticas par a par (`d74ab5b4…`, `7ca601d4…`, `9f8f7ae5…`), e os
  24 commits até `9c922d0` carregam `Signed-off-by:`.
- `README.md` passa a apontar `farol.caracore.com.br` como endereço oficial, com
  nota de que `chmulato.github.io` redireciona. O `canonical` e o rodapé de
  `docs/index.html` seguem o mesmo domínio; a camada leiga permanece sem jargão.
- O plano teve a linha de base atualizada para `431c95f`, com novo
  `sha256 330eb96f…`; a entrada de criação preserva o hash da versão original.
- Sincronização com `origin/master` por `git push --force-with-lease`, porque o
  remoto ainda estava na cadeia antiga (`f3b872a`), sem alterar árvores.
- Suíte: `./gradlew test --rerun-tasks --no-build-cache` = 29 casos, 0 falhas e
  0 erros; `./gradlew build` = `BUILD SUCCESSFUL`.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-14 — Indexação técnica do site e dados estruturados

- `docs/robots.txt` criado (4 linhas, 75 bytes, `sha256 42b910c4…`, UTF-8 sem
  BOM, finais de linha LF): libera o rastreamento para todos os agentes
  (`User-agent: *`, `Allow: /`) e declara o endereço do mapa do site em
  `https://farol.caracore.com.br/sitemap.xml`.
- `docs/sitemap.xml` criado (21 linhas, 636 bytes, `sha256 3b98d2ee…`, namespace
  `www.sitemaps.org`, UTF-8 sem BOM): 3 URLs, todas medidas com resposta 200
  antes de entrar na lista — a página canônica (`lastmod 2026-12-14`,
  `monthly`, prioridade `1.0`), `REGISTRO.md` (`2026-12-14`, `0.6`) e
  `PLANO_DESENVOLVIMENTO.md` (`2026-12-13`, `0.5`). Não entram imagens, folhas
  de estilo nem endereço antigo que apenas redireciona.
- `docs/index.html` (`sha256 78b1a41b…`) ganha o cabeçalho de apresentação:
  título com as duas pontas e a casa (82 caracteres), resumo em linguagem de
  balcão reduzido de 177 para **148 caracteres**, etiqueta de indexação,
  `canonical` já existente e o conjunto de cartões de compartilhamento
  (título, resumo, endereço e imagem de capa) mais o bloco de descrição
  estruturada do aplicativo — categoria utilitário, gratuito, Android e
  Windows/Linux, editor Cara Core Informática, licença `GPL-3.0-or-later` e
  versão declarada como base em desenvolvimento, sem aplicativo publicado.
- A imagem de capa `assets/dupla-vagalume-farol.svg` foi conferida no ar
  (200, `image/svg+xml`); redes que não geram prévia de vetor mostram a página
  sem imagem, o que fica anotado como limite conhecido.
- Camada leiga preservada: varredura por palavras reservadas
  (`P2P`, `RFCOMM`, `SPP`, `SMTP`, `IMAP`, `SQLite`, `WAL`, `NAT`, `Gradle`,
  `Java`, `MVC`, `HUD`, `DCO`, `CNAME` e as siglas desta entrega) no texto
  visível de `docs/index.html` e de `README.md` = **0 ocorrências**. Os rótulos
  técnicos ficam só no cabeçalho da página e neste registro.
- Sem cabeçalho `SPDX` nos dois arquivos de máquina (`robots.txt`,
  `sitemap.xml`): o portão da casa alcança os 25 fontes Java, todos com
  `SPDX-License-Identifier` medidos nesta passada.
- Árvore restante intacta: `docs/CNAME` = `farol.caracore.com.br`, `LICENSE`
  íntegra, nenhum arquivo de código alterado.
- Suíte: `./gradlew test --rerun-tasks --no-build-cache` = 29 casos, 0 falhas e
  0 erros; `./gradlew build` = `BUILD SUCCESSFUL`.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-14 — Exatidão de números, destinos e ficha da casa

- A entrada anterior fechou em `0fdcd20` (`4087ac2..0fdcd20`, avanço rápido), com
  `origin/master` == `HEAD`, 26/26 commits assinados, árvore limpa e os três
  arquivos batendo byte a byte com o índice no ar: `/` = 18.242 B
  (`78b1a41b…`), `/robots.txt` = 75 B (`42b910c4…`), `/sitemap.xml` = 636 B
  (`3b98d2ee…`). O registro de build do Pages continuou apontando o rótulo de
  commit antigo; a prova do conteúdo servido é o hash, não o rótulo.
- Correção de medida própria: a versão inicial desta linha dizia `52/52` commits
  assinados. O censo commit a commit dá **26 commits até `0fdcd20`, 26 com
  `Signed-off-by:`** (e 27/27 após este). O denominador de 52 vinha de um
  instrumento que contava registros vazios do formato do Git, não commits; a
  conclusão de assinatura integral não muda.
- `docs/index.html`: contagem de testes corrigida de 28 para **29** (estado real
  da suíte), data visível do rodapé de 2026-12-13 para **2026-12-14** (mesma do
  `dateModified` e do `lastmod`) e título encurtado de 82 para **57**
  caracteres, dentro da faixa exibida pela busca.
- Destinos comerciais medidos **antes** de escrever, todos com resposta 200 e
  sem redirecionamento: `pdv.caracore.com.br` (26.328 B),
  `ink.caracore.com.br` (25.575 B), `hub.caracore.com.br` (24.131 B) e
  `cso.caracore.com.br` (41.543 B). `www.caracore.com.br` é 301 para
  `caracore.com.br`, então os quatro cartões e a nota de portfólio passam a usar
  o endereço direto, sem `www` — em `docs/index.html` e no `README.md`.
- `cso-transp.caracore.com.br` também responde 200, mas declara a si mesmo como
  canônico e não tem nenhum enlace para `cso.caracore.com.br` (que publica
  cadastro, entrada e pagamento): o cartão usa `cso`, e o outro fica anotado
  como endereço paralelo da mesma frente.
- Descrições dos cartões alinhadas ao que cada site diz de si: Ink (agenda,
  clientes e financeiro no computador), Hub (recebimento, guarda e entrega de
  encomendas no ponto de retirada — não "central do dia a dia") e CSO
  (quilometragem, combustível e manutenção da frota). O rótulo "Ink Agenda"
  passa a "CaraCore Ink Agenda" nos dois arquivos leigos.
- `docs/sitemap.xml` reduzido de 21 para 9 linhas (636 → 273 bytes,
  `sha256 6ff6469a…`): saem os `.md` crus e fica a URL principal com
  `lastmod 2026-12-14`. A lista de 3 URLs declarada na entrada anterior fica
  vencida por esta; os dois documentos continuam acessíveis pelo repositório.
- Ficha estruturada reorganizada em grafo com o aplicativo **e** a organização:
  retirado o nó de oferta/preço, que declarava pacote disponível enquanto a
  própria página avisa que ainda não há aplicativo para instalar; a versão passa
  a "base em desenvolvimento (0.1.0); nenhum aplicativo publicado"; a Cara Core
  Informática entra com `taxID` 23.969.028/0001-37 e localidade Campo Largo, PR.
- Imagem social: permanecem os três vetores locais. Não existe rasterizador de
  vetor disponível sem dependência nova, então nenhum PNG foi criado —
  preferiu-se declarar o limite a inventar arquivo que não reproduz o mascote.
- Camada leiga intacta: 0 termos técnicos no texto visível de `docs/index.html`
  e `README.md`, re-medido com as descrições novas. `docs/index.html` = 472
  linhas / 18.904 B / `sha256 f42f46a9…`; `README.md` = 153 linhas / 7.257 B /
  `sha256 8dcde501…`. Nenhum arquivo de código alterado.
- Suíte: `./gradlew test --rerun-tasks --no-build-cache` = 29 casos, 0 falhas e
  0 erros; `./gradlew build` = `BUILD SUCCESSFUL`.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-14 — Memória aberta: `AGENTS.md` e matriz de protocolos abertos

- Fechamento da entrada anterior: `b5dc88c` e a correção de censo `90ca978`
  foram enviados (`0fdcd20..b5dc88c`, `b5dc88c..90ca978`), `origin/master` ==
  `HEAD`, árvore limpa, 28/28 commits com `Signed-off-by:` (censo commit a
  commit) e build do Pages **built** para `90ca978`. No ar, `/` = 18.904 B,
  `/sitemap.xml` = 273 B e `/robots.txt` = 75 B batem byte a byte com os blobs
  do `HEAD` (`f42f46a9…`, `6ff6469a…`, `42b910c4…`).
- `AGENTS.md` criado na raiz (185 linhas, 11.177 B, `sha256 39409000…`, UTF-8
  sem BOM, LF, cabeçalho SPDX `GPL-3.0-or-later`): identidade e fronteiras da
  dupla, stack/build/governança, matriz de protocolos, separação envelope ×
  transporte, tabela "existe hoje × é contrato", blindagem da camada leiga e
  regras de trabalho para qualquer pessoa, ferramenta ou agente.
- A regra de portabilidade foi escrita com o que o repositório permite provar:
  nenhuma pasta de IA/IDE está versionada (`git ls-files` = 0 ocorrências de
  `.cursor/`, `.qoder/`, `.claude/`) e nenhuma existe no disco além de
  `.gradle/`; `.qoder/` e `.cursor/` já são ignoradas (`.gitignore`, linhas 62
  e 63). Pastas como `.claude/` ainda **não** estão nessa lista — o arquivo
  declara o fato em vez de presumir, e a amplificação do `.gitignore` fica para
  pedido próprio.
- Matriz oficial fixada em três camadas: **1)** Bluetooth clássico `RFCOMM/SPP`
  — contrato em `ponte/`, testado — e, na mesma LAN, `TCP` direto com descoberta
  `mDNS`/`DNS-SD` (RFC 6762, RFC 6763) — previsto, sem código; **2)** travessia
  WAN fora de banda por `SMTPS` (envio) e `IMAPS` (recepção/IDLE) da conta do
  usuário, atrás de `CanalDeCorreio`/`RastreadorCorreio` — contrato pronto,
  transporte ausente; **3)** contingência de última milha por SMS nativo
  3GPP **TS 23.040** pelo modem do próprio aparelho — tipo `SMS` existe no
  envelope, rotina de telefonia não existe.
- Envelope único e agnóstico documentado com as regras do código real: `tipo`,
  `identificador` idempotente `[A-Za-z0-9._-]{1,64}`, `quandoMillis` e `corpo`
  UTF-8 de até 2.048 bytes, serializado por camada. O orçamento do SMS (140
  octetos por segmento; 160 caracteres GSM-7, 70 UCS-2 ou ~459 GSM-7 em três
  segmentos concatenados) deixa explícito que a contingência leva **resumo +
  identificador**, nunca o corpo cheio — e que a segmentação de SMS ainda não tem
  código.
- Alinhamento declarado: o SMS passa a ter **papel duplo** (fonte de eventos,
  como já constava, e saída de contingência de última milha), mantendo custo
  declarado ao usuário e proibição de disparo em massa.
- `README_nerd.md` (434 linhas, 24.062 B, `sha256 78b854e1…`): nova §3.2 com a
  matriz e o envelope; §3.1 lista `AGENTS.md` no arranjo; abertura da §4 amarra
  4.1/4.2 às camadas 1 e 2; §9.2 ganha o papel duplo do SMS com a referência
  TS 23.040; §9.3 registra que varredura de redes visíveis não é canal e que a
  rota LAN (TCP + mDNS/DNS-SD) é camada 1; §10 aponta a memória aberta como
  referência e diz que decisão fora dela conta como não decidida.
- `docs/PLANO_DESENVOLVIMENTO.md` (213 linhas, era 155; 11.569 B,
  `sha256 e88131d6…`): princípios novos de memória portável e "só padrões
  abertos", nota na linha de base, nova §3.3 com matriz × fase e quatro
  invariantes, Fase 1 congelando o envelope como contrato interno, Fase 2 com a
  rota LAN opcional, Fase 3 nomeando SMTPS/IMAPS e o SMS de última milha com
  critério de pronto ampliado, portões novos na §6 e a proibição de mensageria
  obrigatória de fornecedor na §7.
- Vitrine leiga intacta, como pedido: `git diff --stat -- README.md
  docs/index.html` = **vazio**; a página segue com os 0 termos técnicos e os
  números validados em `90ca978`.
- SPDX: `AGENTS.md` leva o cabeçalho, assim como o plano. `README_nerd.md` e
  `docs/REGISTRO.md` continuam sem cabeçalho SPDX, como sempre estiveram — o
  portão da casa alcança os 25 fontes Java, medidos 25/25 com
  `SPDX-License-Identifier`.
- Nenhum arquivo de código alterado nesta passada.
- Suíte: `./gradlew test --rerun-tasks --no-build-cache` = 29 casos, 0 falhas e
  0 erros; `./gradlew build` = `BUILD SUCCESSFUL`.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-14 — Achados D1 e D2 do validador: direcionalidade e dependências

- Fechamento da entrada anterior: `3e81dd5` foi enviado (`90ca978..3e81dd5`,
  avanço rápido), `origin/master` == `HEAD`, árvore limpa, 29/29 commits com
  `Signed-off-by:` no censo commit a commit e build do Pages **built** para o
  próprio `3e81dd5` (sem o atraso de rótulo visto antes). No ar, `/` = 18.904 B
  (`f42f46a9…`) e `/REGISTRO.md` = 34.305 B (`189c1303…`) batem com os blobs do
  `HEAD`; três entradas datadas de 2026-12-14.
- **D1 — direcionalidade explícita.** A dupla passa a declarar, nos três
  documentos técnicos, que a comunicação **Vagalume ↔ Farol é bidirecional por
  contrato**: `EVENTO` e `SMS` sobem do Vagalume para o Farol; `ACK` desce do
  receptor para o emissor com o **mesmo** `identificador`; `PING` pode ser
  iniciado por qualquer lado. Em `AGENTS.md` a declaração entra na §1
  (identidade e fronteiras), na tabela de direção da §4 e na tabela "existe hoje ×
  é contrato"; no plano, na §3.3 com a tabela de tipos; na especificação, na §2
  (novo item "Enlace bidirecional"), no diagrama da §3 (`stream duplex`,
  transceptor em vez de só receptor), na §4.1 (tabela de direção) e na §4.2 (o
  canal de correio tem `enviar` **e** `receber` pelo mesmo motivo).
- Prova citada, não presumida: `CodificadorSpp` é simétrico (`codificar`,
  `decodificar`, `decodificarLote`) e os casos `quadroComCorpoVazioFunciona`
  (`PING`), `loteIgnoraLinhasVazias` (`ACK` + `EVENTO`), `crcRecusaCorpoAlterado`
  (`SMS`) e os registros de `PING`/`ACK` em `BaseFarolTest` existem no código
  testado. O que **não** existe — e passa a estar escrito como contrato: o laço
  automático que escuta `PING` e devolve `ACK` sem intervenção, e o soquete que
  leva esses quadros (Fase 2). A Fase 2 teve o critério de pronto reescrito para
  exigir os **dois sentidos** em aparelho físico.
- O achado não abre porta para negócio de terceiros: a bidirecionalidade fica
  dentro do plano de transporte/sinalização, em P2P local-first, sem servidor
  central, e a §6 do plano ganhou o portão "tipo novo só entra com direção
  declarada e comportamento do receptor escrito".
- **D2 — justificativa escrita das dependências externas.** O inventário foi
  **medido** no grafo resolvido do Gradle, com licenças lidas dos POMs em cache:
  o build tem **três** artefatos, não dois. Além dos dois nomeados na auditoria,
  existe `org.junit.platform:junit-platform-launcher` em `testRuntimeOnly` nos
  dois módulos — declarado **sem versão** e resolvido em **1.10.2** pela BOM do
  Jupiter, consequência do `useJUnitPlatform()`. Cada um dos três ganhou
  problema resolvido, alternativas consideradas (quatro ou cinco por item) e
  custo de manutenção em `docs/PLANO_DESENVOLVIMENTO.md` §6.1, com a licença
  Apache-2.0 (SQLite JDBC) e EPL-2.0 (os dois itens de teste), o efeito sobre a
  `GPL-3.0-or-later` e a regra que barra dependência nova sem esse registro.
- A especificação passa a ter a §6.1 própria, com o quadro dos três artefatos, a
  coluna de escopo Gradle e a referência à justificativa do plano — memória
  aberta, portanto, e não só resposta de auditoria.
- Tamanhos e hashes medidos nesta passada: `AGENTS.md` 209 linhas / 13.529 B /
  `sha256 38345e8f…` (era 185 linhas); `README_nerd.md` 472 linhas / 26.645 B /
  `sha256 9757a796…` (era 434); `docs/PLANO_DESENVOLVIMENTO.md` 322 linhas /
  18.760 B / `sha256 207eb5c5…` (era 213).
- Vitrine leiga intocada: `git diff -- README.md docs/index.html` = **vazio**,
  com varredura dos 19 termos proibidos em texto visível = **0** nos dois
  arquivos. SPDX 25/25 nos fontes Java; cabeçalho SPDX `GPL-3.0-or-later`
  presente em `AGENTS.md` e no plano (a regra da casa pede SPDX em todo fonte de
  código, e `README_nerd.md`/`docs/REGISTRO.md` seguem sem cabeçalho, como já
  estavam antes desta passada). UTF-8 sem BOM, sem mojibake e sem caractere
  invisível nos quatro documentos tocados; nenhuma linha em UTF-8 falhou ao
  decodificar.
- Nenhum arquivo de código alterado nesta passada.
- Suíte forçada: `./gradlew test build --rerun-tasks --no-build-cache` =
  `BUILD SUCCESSFUL` com **8 actionable tasks: 8 executed** (`FROM-CACHE` ou
  `UP-TO-DATE` não é execução), e a soma dos XML de `:desktop` e `:android` dá
  **29 casos, 0 falhas, 0 erros**.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-14 — Plano de construção da infraestrutura para os quatro produtos

- Fechamento da entrada anterior: `ebc0166` foi enviado (`3e81dd5..ebc0166`,
  avanço rápido), `origin/master` == `HEAD`, `git status --short` = 0 linhas,
  censo commit a commit = **30/30** com `Signed-off-by:` e build do Pages
  `building` → `built` (19:46:50Z). No ar, batendo byte a byte com os blobs do
  `HEAD` após normalizar CRLF: `/` = 18.904 B (`f42f46a945e1`), `/REGISTRO.md` =
  38.775 B (`12153a8e991b`), `/PLANO_DESENVOLVIMENTO.md` = 18.760 B
  (`207eb5c5b070`).
- Medida própria corrigida antes do push: o primeiro rascunho desta casa de
  mensagens levou uma linha `Signed-off-by:` **falsa** no corpo (erro meu ao
  digitar). Foi corrigido com `--amend` da **mesma árvore** (`git diff HEAD@{1}
  HEAD --stat` = vazio) **antes** de qualquer envio, sem força; o SHA publicado é
  o certo, com exatamente **1** assinatura válida. A armadilha fica registrada:
  `git commit --amend` **sem** `-s` descarta a assinatura, então a conferência é
  no corpo final, não na intenção.
- **O que esta entrada acrescenta:** o plano de construção da infraestrutura, ou
  seja, o que o núcleo Java 21 + Gradle 8.11.1 (`:desktop`, `:android`) tem de
  entregar para que valha a pena usar a dupla em cada produto — **sem** que regra
  de PDV, agenda, encomenda ou transporte entre no protocolo.
- **Frentes F1–F4** (plano, seção 4.1 nova): **F1** contrato agnóstico + laço
  bidirecional (nomes propostos `GeradorDeIdentificador`, `RoteadorDeEnvelopes`);
  **F2** camadas de transporte aberto (`PonteSpp`, `CanalTcp` + mDNS/DNS-SD
  reusando `CodificadorSpp`, `CanalSmtpImaps` atrás de `CanalDeCorreio`,
  `SmsNativo` com resumo + `identificador`); **F3** fila local sobre a base WAL
  (`FilaDeReenvio` com `PENDENTE`/`ENVIADO`/`CONFIRMADO`), política de *fallback*
  com teto de tentativas e cor dirigida por fato do enlace; **F4** dependências
  como portão permanente (nada novo para F1–F3: TCP/mDNS pela JDK, SPP e SMS pela
  API da plataforma).
- Honestidade medida, não presumida: o censo nos dois módulos
  (`grep -rn --include='*.java'` em `desktop/src` e `android/src`) dá **0**
  ocorrências para `UUID`, `ThreadLocalRandom`, `tentativa`, `backoff`, `reenvio`,
  `PENDENTE`, `CONFIRMADO`, `RoteadorDeEnvelopes` e `FilaDeReenvio`. O que
  **existe** e é citado como prova: `EnvelopePonte` com as quatro validações,
  `CodificadorSpp` simétrico, `BaseFarol.registrar` com `INSERT OR IGNORE`
  devolvendo `true`/`false` (idempotência **de gravação**, não de reenvio),
  `CanalDeCorreio` com `enviar`/`receber`, `EstadoDoFarol` com três constantes e
  `CoresDoFarol.corDo`.
- **Mapa produto × capacidade** (plano, seção 4.2; espelho em `AGENTS.md` §4.1 e
  `README_nerd.md` §3.3): **PDV** (fila resiliente, aviso discreto, contingência,
  zero hardware — F1/F3), **Ink Agenda** (alerta local sem nuvem paga, operação
  discreta, isolamento do dado financeiro — F1/F3), **Hub** (aviso de chegada,
  `ACK`/`PING` no balcão/portaria, travessia por correio atrás de NAT — F1/F2/F3)
  e **CSO Transportes** (canal base ↔ entregador, SMS nativo em área de sombra,
  leitura visual imediata — F1/F2/F3). A coluna negativa é explícita em cada
  linha: item de venda, valor, cupom, nome de cliente, compromisso, código de
  rastreio, morador, placa, rota, frete e carga **não** trafegam.
- **Regra anti-vazamento de domínio** entrou nos portões (plano, §6) e nas regras
  de trabalho (`AGENTS.md` §7, item 8): consumidor se integra **chamando** a
  interface, nunca abrindo campo novo no quadro, na tabela `eventos` ou no
  assunto `FAROL/1/...`; a cor do feixe descreve o **enlace**, não o negócio.
- Documentação de fronteira: `README_nerd.md` ganhou a **§4.4** com a superfície
  real que o produto recebe (assinaturas lidas no código) separada do que é
  **proposto**, e `AGENTS.md` §5 passou a ter duas linhas novas — idempotência de
  gravação (existe) × fila de reenvio (contrato), e "nenhum adaptador de produto
  vive neste repositório".
- Tamanhos e hashes medidos nesta passada, todos com **zero linhas removidas**
  (contagem por `wc -l`, corrigida de +1 na passada que fecha D1/D2/D3):
  `AGENTS.md` 244 linhas / 16.631 B / `sha256 c493cc966959…` (+35; era 209 /
  13.529); `README_nerd.md` 516 linhas / 30.493 B / `sha256 7bdbc4fe1e32…` (+44;
  era 472 / 26.645); `docs/PLANO_DESENVOLVIMENTO.md` 379 linhas / 25.969 B /
  `sha256 10a06f2f44a3…` (+57; era 322 / 18.760). Ordem das seções conferida por
  lista de cabeçalhos (`grep -n '^#'`): no plano, 4.1 e 4.2 dentro da seção 4 e
  antes da 5; na especificação, 3.3 e 4.4 nos lugares certos.
- Vitrine leiga intocada: `git diff -- README.md docs/index.html` = **vazio** e a
  varredura dos 19 termos proibidos em texto visível continua **0** nos dois.
  UTF-8 sem BOM, sem mojibake e sem caractere invisível nos quatro documentos;
  SPDX `GPL-3.0-or-later` presente em `AGENTS.md` e no plano; 25/25 fontes Java
  com SPDX; nenhum arquivo de código alterado.
- Suíte forçada: `./gradlew test build --rerun-tasks --no-build-cache` =
  `BUILD SUCCESSFUL` com **8 actionable tasks: 8 executed**, soma dos XML =
  **29 casos, 0 falhas, 0 erros**.
- Pendências declaradas: `README_nerd.md` e `docs/REGISTRO.md` seguem sem
  cabeçalho SPDX (estado pré-existente; a regra da casa pede SPDX em todo fonte
  de código) — correção em pedido aparte; os nomes de classe de F1–F3 são
  **propostos** e só viram realidade com teste e entrada datada própria.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-14 — Quatro vantagens de negócio fixadas (uma por produto)

- Fechamento da entrada anterior: `3cd48eb` foi enviado (`ebc0166..3cd48eb`,
  avanço rápido), `origin/master` == `HEAD`, `git status --short` = 0 linhas e o
  censo commit a commit deu **31/31** com `Signed-off-by:`. Pages `building` →
  `built` (20:02:30Z). No ar, batendo com os blobs do `HEAD` após normalizar
  CRLF: `/` = 18.904 B (`f42f46a945e1`), `/REGISTRO.md` = 44.370 B
  (`53403665a993`), `/PLANO_DESENVOLVIMENTO.md` = 25.969 B (`10a06f2f44a3`) — com
  as quatro chaves das seções novas presentes no arquivo servido.
- Desvio da passada anterior, agora registrado: a primeira versão da mensagem de
  commit levou uma palavra com acento (`ocorrências`), contra a regra de **ASCII
  puro**. Corrigido com `git commit --amend -s` da **mesma árvore** **antes** do
  push — prova: `git diff --stat HEAD@{1} HEAD` = vazio, corpo final com **0**
  bytes não-ASCII e exatamente **1** assinatura. Fica a regra prática que a casa
  ainda não tinha escrita: `--amend` **sem** `-s` descarta a assinatura, então a
  conferência é no corpo final do commit, não na intenção de quem digitou.
- **O que esta entrada fixa:** **uma** vantagem principal por produto, com o
  ensaio medível que a demonstra, e o critério de escopo enxuto que impede o
  Farol/Vagalume de inchar. A §4.2 do plano (mapa produto × capacidade) continua
  válida; a §4.3 **estreita** para uma frase por produto e amarra cada vantagem a
  um teste:
  - **CaraCore PDV** — caixa que **não trava quando a rede cai**: operação local
    estável e estado da ligação com o celular sinalizado no computador sem
    atrapalhar a venda. Ensaio: fechar rede e enlace e concluir uma passada sem
    perder nada, sem diálogo sobre a tela de venda.
  - **Ink Agenda** — **avisos locais e discretos sem nuvem paga** para equipe de
    ~10 pessoas com agenda e financeiro no próprio ambiente. Ensaio: aviso com a
    internet desligada, sem janela ativa, sem som e sem sair da tela em uso.
  - **CaraCore Hub** — **aviso de chegada com retorno de confirmação**, que
    derruba a dúvida no balcão, condomínio ou ponto de retirada mesmo com
    oscilação. Ensaio: `ACK` com o mesmo `identificador` e reentrega que não vira
    segunda anotação.
  - **CaraCore CSO Transportes** — **elo direto base ↔ celular de quem está na
    rua, com contingência por SMS**: o aviso segue vivo quando a internet móvel
    falha. Ensaio: sinal em área de sombra sem dados móveis, com a cor correta na
    base.
- **Critério de escopo enxuto** (cinco regras na §4.3 do plano): uma vantagem por
  produto; nenhuma tela de negócio dentro da dupla; vantagem nenhuma virando
  campo de protocolo; demonstrável ou não conta; custo de manutenção de uma
  pessoa só. Entraram também um risco novo na §5 (pressão de produto para inflar
  o Farol) e um portão novo na §6 (entrega sem ponta em uma das quatro vantagens
  ou em F1–F4 não entra).
- **Marca de etapa:** esta etapa **fixa as vantagens de negócio** e não escreve
  regra de construção. A **próxima etapa** traduz cada vantagem em **regras
  tecnológicas de construção** — assinatura que o consumidor chama, teste que
  prova a vantagem, portão anti-regressão e ordem das ondas. Enquanto ela não
  existir, vale o que está nas seções 4.1/4.2/4.3, 5 e 6 do plano e em
  `AGENTS.md`.
- Espelhos na memória aberta: `AGENTS.md` ganhou a **§4.2** "Uma vantagem
  principal por produto (régua anti-inflação)" com o quadro resumido e a marca de
  etapa; `README_nerd.md` ganhou a **§3.4** com o mesmo quadro em versão técnica,
  ligando cada vantagem à §4.4 (superfície real × proposto) e reafirmando o censo
  **0 ocorrências** de fila, gerador de identificador e laço automático em
  `desktop/src` e `android/src`.
- Nada de código alterado: nenhum `.java` tocado, nenhuma dependência nova, os
  nomes `RoteadorDeEnvelopes`, `FilaDeReenvio`, `GeradorDeIdentificador`,
  `PonteSpp`, `CanalTcp`, `CanalSmtpImaps` e `SmsNativo` continuam **propostos**.
- Tamanhos e hashes medidos, todos com **zero linhas removidas** (+89 no total;
  contagem por `wc -l` — os números desta entrada foram corrigidos de +1 na
  passada que fecha D1/D2/D3): `AGENTS.md` 267 linhas / 18.411 B /
  `sha256 af45ba704ac9…` (+23; era 244 / 16.631); `README_nerd.md` 541 linhas /
  32.621 B / `sha256 d93ea1ceabb1…` (+25; era 516 / 30.493);
  `docs/PLANO_DESENVOLVIMENTO.md` 420 linhas / 29.592 B /
  `sha256 d219d7a215c0…` (+41; era 379 / 25.969). Ordem conferida: §4.1, §4.2,
  §4.3 antes da §5 no plano; §4.1 e §4.2 antes da §5 em `AGENTS.md`; §3.1 a §3.4
  antes da §4 na especificação.
- Vitrine leiga intocada: `git diff -- README.md docs/index.html` = **vazio**, com
  varredura dos 19 termos proibidos em texto visível = **0** nos dois arquivos.
  UTF-8 sem BOM, sem mojibake e sem caractere invisível nos quatro documentos;
  SPDX `GPL-3.0-or-later` em `AGENTS.md` e no plano; 25/25 fontes Java com SPDX.
- Suíte forçada: `./gradlew test build --rerun-tasks --no-build-cache` =
  `BUILD SUCCESSFUL` com **8 actionable tasks: 8 executed**, soma dos XML =
  **29 casos, 0 falhas, 0 erros**.
- Pendências declaradas: a etapa de **regras tecnológicas de construção** ainda
  não foi escrita; os ensaios das quatro vantagens dependem de F1–F3 e de
  aparelho real, então estão registrados como **critério de pronto**, não como
  resultado; `README_nerd.md` e `docs/REGISTRO.md` seguem sem cabeçalho SPDX.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-14 — Achados D1, D2 e D3 do validador: alcance das frentes, contagem de dependências e régua de linhas

- Fechamento da entrada anterior: `f8e8948` foi enviado (`3cd48eb..f8e8948`,
  avanço rápido), `origin/master` == `HEAD`, `git status --short` = 0 linhas,
  censo commit a commit = **32/32** com `Signed-off-by:` e Pages `building` →
  `built` (20:06:02Z). No ar, batendo byte a byte com os blobs do `HEAD` (CRLF
  normalizado): `/` = 18.904 B (`f42f46a945e1`), `/REGISTRO.md` = 49.908 B
  (`5dc396ccd399`), `/PLANO_DESENVOLVIMENTO.md` = 29.592 B (`d219d7a215c0`), com
  as quatro linhas de vantagem e o título desta casa de entradas presentes no
  arquivo servido.
- **D1 — alcance das frentes.** A §3.4 da especificação dizia "recurso novo
  precisa apontar para uma das quatro vantagens ou para uma frente **F1–F3**", o
  que contradizia a §4.1 do plano (F4 é a frente de dependências) e o `AGENTS.md`
  (§4.2 e §7 já em **F1–F4**). Corrigido para **F1–F4**, com a ressalva escrita
  na mesma linha: onde o texto trata estritamente de **código de produto** —
  laço automático, fila, transporte — o recorte continua **F1–F3**, porque F4 não
  gera código de produto. Essa segunda ocorrência foi preservada de propósito na
  linha da frente F4 do plano ("nenhuma dependência nova prevista para F1–F3").
  Census por token depois da correção (`grep -o`): `README_nerd.md` **2**×`F1–F4`
  e **1**×`F1–F3`; `AGENTS.md` **3**×`F1–F4` e **0**×`F1–F3`;
  `docs/PLANO_DESENVOLVIMENTO.md` **5**×`F1–F4` e **1**×`F1–F3` — esta única
  ocorrência é a da linha da frente F4, no sentido de código de produto.
- **D2 — duas contagens que o texto misturava.** Medido de novo em
  2026-12-14 com `./gradlew :desktop:dependencies --configuration
  runtimeClasspath` e `testRuntimeClasspath`, o equivalente em `:android`, e os
  POMs lidos em `~/.gradle/caches/modules-2/files-2.1`:
  - **3 coordenadas declaradas**: `org.xerial:sqlite-jdbc:3.51.2.0`,
    `org.junit.jupiter:junit-jupiter:5.10.2`,
    `org.junit.platform:junit-platform-launcher` (sem versão).
  - **10 nós no grafo resolvido** de `:desktop:testRuntimeClasspath` = **9 com
    jar** + `org.junit:junit-bom:5.10.2` (só restrição, **sem jar**). Os seis
    transitivos que não aparecem em nenhum `build.gradle`:
    `junit-jupiter-api`, `junit-jupiter-params`, `junit-jupiter-engine`
    (**5.10.2**) e `junit-platform-commons`, `junit-platform-engine` (**1.10.2**),
    mais `org.opentest4j:opentest4j:1.3.0`.
  - **1 módulo** no `:desktop:runtimeClasspath`, **zero** transitivas (é o único
    item que chega ao produto); **9 nós / 8 com jar** no
    `:android:testRuntimeClasspath`, que não tem SQLite.
  - Licenças lidas no POM em cache: **Apache-2.0** (SQLite) e **EPL-2.0** nos
    seis itens da família JUnit + a BOM. **Lacuna declarada:** de
    `org.opentest4j:opentest4j` o cache tem **apenas o jar**, nenhum POM, então a
    licença **não foi lida** aqui — fica escrita como pendência, enquanto o escopo
    é só teste.
  - Os textos foram reescritos para nunca mais dizer "3 artefatos no grafo
    resolvido": `AGENTS.md` §2, a linha da frente F4 e a **§6.1 do plano** (agora
    com tabela das duas contagens) e a **§6.1 da especificação** (declaradas ×
    resolvidas). A frase "Não há quarto artefato no build" virou "**não há quarta
    coordenada declarada** — o que existe além das três é resolução, não
    escolha". **Nenhum `build.gradle` foi alterado**: `git diff --name-only
    -- '*build.gradle'` = **0 arquivos**.
- **D3 — régua de contagem de linhas.** As duas últimas entradas gravaram linhas
  por quebras-de-linha **+1**, o que conta uma linha fantasma quando o arquivo
  termina em `\n`: `245/517/380` eram **244/516/379** e `268/542/421` eram
  **267/541/420**. Corrigido nas duas entradas e adotada a régua única da casa:
  **linha = `wc -l`**. A verificação histórica confirma que as entradas anteriores
  não tinham o desvio — `git show <sha>:<arquivo> | wc -l` em `3e81dd5` devolve
  **185/434/213** e em `ebc0166` devolve **209/472/322**, exatamente os números
  gravados. Os deltas `+N` (numstat do Git) nunca dependeram da régua e continuam
  batendo: 244 + 23 = 267, 516 + 25 = 541, 379 + 41 = 420.
- Tamanhos e hashes re-medidos nesta passada, com a régua `wc -l`, **depois** de
  aplicadas as três correções nos documentos técnicos: `AGENTS.md` **267** linhas
  / 18.813 B / `sha256 9b8029f310ae…`; `README_nerd.md` **566** / 34.163 B /
  `sha256 342b60c4e012…`; `docs/PLANO_DESENVOLVIMENTO.md` **441** / 31.558 B /
  `sha256 52dc924b1596…`. Diff desta passada nos três documentos técnicos, pelo
  numstat do Git: `AGENTS.md` **1/1**, `README_nerd.md` **27/2**,
  `docs/PLANO_DESENVOLVIMENTO.md` **33/12** — as remoções são linhas reescritas,
  conferidas par a par, nenhuma afirmação perdida. As linhas e o `sha256` **deste
  arquivo** ficam para a entrada seguinte: medir o registro depois de escrever
  nele desloca o próprio número (autorreferência), então a régua da casa é
  gravar o tamanho dos arquivos **antes** de editar o registro.
- Vitrine leiga intocada: `git diff -- README.md docs/index.html` = **vazio**, com
  varredura dos 19 termos proibidos em texto visível = **0** nos dois. UTF-8 sem
  BOM, sem mojibake e sem caractere invisível nos quatro documentos; SPDX
  `GPL-3.0-or-later` em `AGENTS.md` e no plano; **25/25** fontes Java com SPDX;
  nenhum `.java` e nenhum `build.gradle` alterados.
- Suíte forçada: `./gradlew test build --rerun-tasks --no-build-cache` =
  `BUILD SUCCESSFUL` com **8 actionable tasks: 8 executed**, soma dos XML =
  **29 casos, 0 falhas, 0 erros**.
- Pendências declaradas: licença de `opentest4j` não lida (sem POM em cache);
  `README_nerd.md` e `docs/REGISTRO.md` seguem sem cabeçalho SPDX; as contagens
  de grafo envelhecem com o build — re-medir ao tocar versão de dependência.
- Commit assinado e push: registrados na entrada seguinte.

## 2026-12-14 — Etapa de regras tecnológicas de construção (R1–R4 e T1–T5)

- **Fechamento da entrada anterior (`3da744e`).** Enviado em avanço rápido
  (`f8e8948..3da744e`); `HEAD` == `origin/master` == `3da744e` e
  `git status --short` = **0 linhas** na verificação de abertura desta passada;
  censo DCO **33/33** commits com `Signed-off-by:`. Pages `built` às 20:36:37Z no
  mesmo SHA. Servido × blob cru do commit, byte a byte: `/` = 18.904 B
  `f42f46a945e1` (é o `docs/index.html`, que bate com o blob), `/REGISTRO.md` =
  56.148 B `9e1f97ae1c05`, `/PLANO_DESENVOLVIMENTO.md` = 31.558 B `52dc924b1596`.
  `/README_nerd.md` = **404**, esperado: o arquivo mora na raiz do repositório,
  fora da vitrine publicada em `master:/docs`.
- **Linhas deste arquivo em `3da744e`** — a medida que a entrada anterior deixou
  para cá de propósito (autorreferência): **867** linhas / 56.148 B /
  `sha256 9e1f97ae1c05…`. Coincide com o tamanho servido acima, o que também
  confirma que o hash gravado na entrada anterior descrevia o estado **anterior**
  ao próprio commit, como manda a régua da casa.
- **O que esta passada grava.** A marca de etapa da seção 4.3 do plano dizia que
  as regras tecnológicas viriam depois; elas existem a partir de agora:
  - `docs/PLANO_DESENVOLVIMENTO.md` **§4.4** — tabela R1–R4 com *interface
    chamada*, *teste nomeado*, *portão medido* e *onda* para cada vantagem, mais
    as regras transversais **T1–T5** e a ordem das ondas **O-1…O-4**; a "Marca de
    etapa" passou a apontar para essa seção e a **§6 (Portões)** ganhou o item que
    exige o teste nomeado da regra verde na suíte forçada antes de fechar frente.
  - `AGENTS.md` **§4.3** — resumo da mesma tabela; a memória aberta aponta para o
    plano em vez de duplicar a justificativa. O item "Etapa atual" da §4.2 deixou
    de dizer que a etapa de regras estava por vir.
  - `README_nerd.md` **§4.5** — assinaturas reais × propostas por regra, censo dos
    nomes propostos e o limite de módulo que pesa sobre R4.
- **Nomes: contrato, não código (medido).** `grep -ro` em `desktop/src` +
  `android/src` devolve **0** ocorrências para `RoteadorDeEnvelopes`,
  `FilaDeReenvio`, `GeradorDeIdentificador`, `ResumoDeEnvelope`, `SeletorDeRota`,
  `MaquinaDeCores`, `FatosDoEnlace` e `Orcamento` — 8 nomes, **7 assinaturas** de
  método propostas. Existem e foram citados com assinatura lida:
  `boolean BaseFarol.registrar(EventoFarol)`, `record EnvelopePonte(...)`,
  `enum EstadoDoFarol`, `CoresDoFarol.corDo` e
  `PintorDoFarol.pintar(Graphics2D, HudDoFarol, int, int)`.
- **Portão de R2 já nasce cumprido.** Contagens em `hud/`, `ponte/` e
  `android/src`: `beep`, `requestFocus`, `toFront`, `Desktop.getDesktop`,
  `System.getenv`, `java.net`, `BluetoothAdapter` = **0** cada. O teste de R2 é de
  manutenção do zero, não de conserto.
- **Limite de módulo que R4 carrega (medido em `android/build.gradle`).** O
  `:android` declara só `org.junit.jupiter:junit-jupiter:5.10.2` e
  `org.junit.platform:junit-platform-launcher`, **sem**
  `implementation project(':desktop')`. Como `EnvelopePonte` vive no `:desktop`, o
  resumo de SMS começa no `:desktop` (Java puro, testa sem Android SDK) e a
  movência para um módulo compartilhado fica registrada como item aberto da
  Fase 3 com custo na §6.1 — não se resolve por decreto no texto.
- **Tamanhos re-medidos com `wc -l` sobre o blob cru do índice (LF, 0 CR), antes
  de editar este registro:** `AGENTS.md` **288** linhas / 21.214 B /
  `sha256 f6f1c4543c35…`; `README_nerd.md` **597** / 36.997 B /
  `sha256 d8b21535ff41…`; `docs/PLANO_DESENVOLVIMENTO.md` **488** / 37.435 B /
  `sha256 c25860d15c5a…`. Delta contra `3da744e`: **+21**, **+31**, **+47** linhas
  (267→288, 566→597, 441→488). Desvio de instrumento desta passada, declarado: um
  `grep -c $'\r'` devolvia a contagem de linhas porque o padrão chegava vazio ao
  grep; a régua correta é `tr -cd '\r' | wc -c`, que dá **0** CR nos quatro blobs —
  a cópia de trabalho em CRLF (`README_nerd.md` e este arquivo) não contamina o
  índice, e `AGENTS.md` e o plano estão LF também no disco.
- **Envelhecimento declarado.** A entrada "Quatro vantagens de negócio fixadas"
  continua dizendo, no bloco datado dela, que a "**próxima etapa** traduz cada
  vantagem em regras tecnológicas". Diário datado não se reescreve: a superação
  está registrada aqui e nos dois documentos técnicos.
- Vitrine leiga intocada: `git diff --cached --name-only -- README.md
  docs/index.html` = **0 arquivos**; varredura dos 19 termos proibidos em texto
  visível = **0** nos dois. UTF-8 válido, sem BOM, sem mojibake e sem caractere de
  controle invisível nos quatro documentos; SPDX em `AGENTS.md` e no plano;
  **25/25** fontes Java com SPDX; nenhum `.java` e nenhum `build.gradle` alterados.
- Suíte forçada: `./gradlew test build --rerun-tasks --no-build-cache` =
  `BUILD SUCCESSFUL in 4s`, **8 actionable tasks: 8 executed**, soma dos 7
  relatórios XML = **29 casos, 0 falhas, 0 erros**, com carimbo de arquivo desta
  execução (não de cache).
- Pendências declaradas: as 7 assinaturas propostas não têm código e nenhum ensaio
  rodou em aparelho físico (T5) — as quatro vantagens seguem **fixadas**, não
  homologadas; licença de `opentest4j` segue sem POM em cache; `README_nerd.md` e
  este registro seguem sem cabeçalho SPDX; os censos de nomes acima precisam ser
  refeitos quando a onda O-1 criar os arquivos.
- Commit assinado e push: registrados na entrada seguinte.
