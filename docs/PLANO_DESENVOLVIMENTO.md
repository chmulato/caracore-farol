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

## 4. Fases e marcos até 2028

As datas são alvo de trabalho, não promessa de release.

### Fase 0 — Fundação (2026, concluída)

- Gradle multi-projeto, núcleo Java 21 testado, Pages e domínio próprio.
- **Pronto quando:** `./gradlew test` verde, SPDX 25/25, registro datado.

### Fase 1 — Núcleo visível do Farol (2027, 1º semestre)

- Tela do painel principal sobre o HUD existente, histórico local e tratamento
  de queda do enlace; testes de modelo e de pintura headless.
- **Pronto quando:** painel abre, transita entre as três cores e lê a base real
  sem regressão da suíte.

### Fase 2 — Integração entre as pontas (2027, 2º semestre)

- Módulo Vagalume com o protocolo de quadro, pareamento RFCOMM/SPP e
  persistência equivalente; entrada do Android Gradle Plugin somente quando o
  SDK fizer parte do fluxo.
- **Pronto quando:** duas pontas trocam quadros em aparelho físico, com
  reconexão e idempotência provadas.

### Fase 3 — Contingência fora de banda (2028, 1º semestre)

- Transporte SMTP/IMAP atrás de `CanalDeCorreio`, com configuração guiada e
  proteção contra forja (evolução de HMAC por instalação).
- **Pronto quando:** mensagem atravessa rede/NAT pela conta do usuário e o
  marcador é verificado; falha de rede não derruba o enlace Bluetooth.

### Fase 4 — Maturação e empacotamento (2028, 2º semestre)

- Instaladores do Farol, APK do Vagalume, guia de atualização, matriz de
  homologação por fabricante e revisão de segurança.
- **Pronto quando:** instalação limpa e atualização preservam a base, com
  documentação de limites e nenhum segredo versionado.

## 5. Riscos e limites conhecidos

| Risco | Mitigação prevista |
| --- | --- |
| Fabricantes suspendem o processo Android | serviço em primeiro plano, dispensa de bateria e matriz de homologação |
| Enlace cai com tela apagada | teste em aparelho real antes de fechar a Fase 2 |
| SMTP/IMAP com antispam, atraso ou bloqueio | correio como segunda via; enlace Bluetooth segue principal |
| Custo e política de SMS | SMS apenas como fonte de eventos; sem disparo em massa |
| Base WAL em pasta sincronizada | recusar ou avisar caminho sincronizado na instalação |
| Manutenção por uma pessoa | entregas pequenas, medidas e datadas; nada de ramo privado |

## 6. Portões de qualidade

- `./gradlew test` sem falhas nem erros; `./gradlew build` limpo.
- Nenhuma dependência nova sem justificativa neste plano.
- SPDX em todo fonte, `LICENSE` íntegra e DCO em todo commit.
- `README.md` e `docs/index.html` sem termos técnicos.
- Registro datado com números medidos, nunca promessa.

## 7. Fora de escopo até 2028

- Servidor central proprietário, conta obrigatória ou telemetria.
- Hardware adicional vendido pelo projeto.
- Publicação em loja de aplicativos (a distribuição prevista é por download
  direto), salvo decisão posterior registrada.
