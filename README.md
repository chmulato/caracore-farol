# CaraCore Farol

**Projeto aberto da Cara Core Informática. Código sob `GPL-3.0-or-later`,
desenvolvimento transparente até 2028.**

O **CaraCore Farol** unifica três frentes que nasceram separadas no ecossistema
Cara Core — **Eco** (varredura e presença local), **Gasparzinho** (ponte móvel
com o aparelho) e **Gaspar** (painel de desktop) — em uma única engenharia
local-first: o celular que a pessoa já tem conversa com o computador que ela já
tem, sem nuvem obrigatória, sem conta e sem modem externo.

O trio se resolve assim: **Eco** faz a varredura de rádio local; **Gasparzinho**
leva o SMS nativo do aparelho à ponte Bluetooth; **Gaspar** recebe no desktop,
opera o rastreador SMTP/IMAP fora de banda, persiste em SQLite WAL e desenha o
HUD do Farol.

> **Estado desta base (2026-12-13):** o repositório entrega o núcleo testado —
> modelo do mascote/HUD, contratos da ponte Bluetooth SPP, do correio de
> rastreio e da base SQLite WAL. Ainda **não há aplicativo para instalar**: os
> aplicativos Android e desktop entram nas etapas seguintes, e nada aqui promete
> download que não existe.

## Zero hardware extra

A jornada usa o **smartphone Android padrão** do usuário e o **computador
(Windows 10/11 ou Linux)** que ele já possui:

- o celular é pareado ao computador pelo perfil serial Bluetooth clássico
  (**RFCOMM / SPP**), o mesmo usado por teclados e impressoras Bluetooth:
  basta ligar o Bluetooth e parear, uma vez;
- o SMS nativo do aparelho e a varredura de rádio local alimentam a ponte;
- a varredura Wi-Fi olha o rádio do próprio celular; não exige roteador, rede
  configurada ou internet;
- o desktop mantém o canal pareado, o rastreio de e-mail e a base local.

Não há placa adicional, dongle USB, modem, gateway ou assinatura no caminho
crítico. Se o Bluetooth do computador falhar, o rastreio por e-mail (SMTP/IMAP
fora de banda) continua como segunda via.

## Camadas do sistema

| Camada | Responsabilidade |
| --- | --- |
| **Android** (smartphone padrão) | varredura de rádio local, SMS nativo e ponte Bluetooth RFCOMM/SPP |
| **Desktop Windows/Linux** | recebe via Bluetooth pareado, opera o rastreador SMTP/IMAP fora de banda, persiste em SQLite WAL e exibe a camada visual/HUD com feixe giratório Azul, Amarelo e Vermelho |

O núcleo Java deste repositório é a parte comum às duas camadas: ele não abre
janela, não envia SMS e não disca sozinho. Os aplicativos das pontas consomem os
contratos daqui.

## O HUD do Farol

O mascote é um farol: um núcleo fixo e um feixe que gira em torno dele. A cor do
feixe é o estado do sistema, sem texto e sem clique.

| Estado | Cor | Significado |
| --- | --- | --- |
| **Azul** | `#1565C0` | enlace saudável, sem pendência |
| **Amarelo** | `#F9A825` | atenção: fila ou enlace instável |
| **Vermelho** | `#C62828` | alerta: ponte perdida ou erro que exige ação |

O protetor de tela espera um período de inatividade (padrão: 120 s) e então
mostra o feixe girando no escuro, sem interferir no trabalho.

## Contratos iniciais

### Ponte Bluetooth SPP

Um quadro por linha, ASCII, com CRC32 e corpo em Base64:

```text
FAROL/1|TIPO|ID|QUANDO_MS|CRC32|CORPO_BASE64\n
```

`TIPO` é `SMS`, `PING`, `ACK` ou `EVENTO`. `ID` aceita `[A-Za-z0-9._-]` até 64
caracteres e torna o evento idempotente. O CRC32 cobre o cabeçalho e o corpo;
quadro torto é recusado, não "consertado".

### Correio de rastreio (SMTP/IMAP fora de banda)

O assunto carrega o marcador e o corpo leva o texto:

```text
FAROL/1/TIPO/ID/QUANDO_MS/CRC32
```

O rastreador identifica apenas assuntos com o prefixo `FAROL/1/` e CRC válido;
mensagem de terceiro é ignorada. O envio e a leitura ficam atrás da interface
`CanalDeCorreio`, para que SMTP e IMAP sejam trocáveis sem tocar no protocolo.

### Persistência SQLite WAL

A base local registra eventos com identificador único (reenvio não duplica),
em modo **WAL** (`journal_mode=WAL`), com `busy_timeout` e índice por instante.
A base de produção mora no aparelho/computador do usuário; o repositório não
versiona dado real.

## Como compilar e testar

Requisitos: **JDK 21** e **Maven 3.9+**.

```bash
mvn test
```

A suíte cobre o modelo do HUD (três estados, rotação e renderização headless),
o quadro SPP (ida e volta, CRC, recusa de quadro inválido), o correio de
rastreio e a base SQLite WAL real em diretório temporário.

| Pacote | Conteúdo |
| --- | --- |
| `br.com.caracore.farol.hud` | estados, cores, feixe giratório, protetor de tela e pintor Java2D |
| `br.com.caracore.farol.ponte` | envelope, tipos e codificador da ponte SPP |
| `br.com.caracore.farol.correio` | marcador, canal e rastreador SMTP/IMAP |
| `br.com.caracore.farol.persistencia` | evento e base SQLite WAL |

## Papel de vitrine

O CaraCore Farol é um **utilitário gratuito e aberto** em
<https://download.caracore.com.br>. Ele demonstra, em código público, a
engenharia **local-first** da Cara Core Informática — o mesmo cuidado que
sustenta o portfólio comercial: **CaraCore PDV**, **Ink Agenda**,
**CaraCore Hub** e **CaraCore CSO**.

O projeto não substitui os produtos comerciais nem esconde a arquitetura atrás
de uma vitrine: quem quiser conferir como o dado fica no aparelho lê o código e
roda os testes.

## Card de Produto 2028

| Campo | Definição |
| --- | --- |
| Produto | **CaraCore Farol** |
| Público | quem já tem smartphone Android e computador Windows 10/11 ou Linux |
| Licença | `GPL-3.0-or-later` |
| Horizonte | 2028 |
| Promessa | SMS e presença local pela ponte Bluetooth pareada, sem hardware extra |
| Fora de escopo | nuvem obrigatória, conta, modem/dongle e roteador Wi-Fi dedicado |
| Vitrine | <https://download.caracore.com.br> |

- **2026** — núcleo, contratos e testes (esta base).
- **2027** — aplicativos Android e desktop, com a ponte SPP e o rastreio por
  e-mail rodando em aparelho real.
- **2028** — consolidação e homologação pública do conjunto.

As datas são alvo de trabalho, não promessa de release. O que muda entra no
histórico público com DCO.

## Contribuição

Toda contribuição exige assinatura DCO (`git commit -s`) a partir de
2026-12-13. O fluxo, o cabeçalho obrigatório e as regras estão em
[CONTRIBUTING.md](CONTRIBUTING.md).

## Licença e Propriedade Intelectual

O código-fonte do **CaraCore Farol** é software livre distribuído sob a
**GNU General Public License v3.0 ou posterior** (`GPL-3.0-or-later`), com o
texto integral em [LICENSE](LICENSE). Redistribuição e modificação seguem essa
licença; o código derivado distribuído permanece aberto sob os mesmos termos.

O projeto é desenvolvido e mantido por **Cara Core Informática**
(CNPJ 23.969.028/0001-37), sob responsabilidade de **Christian Vladimir Uhdre
Mulato**, em Campo Largo, Paraná, Brasil.

**CaraCore Farol** é denominação própria da Cara Core Informática. "Farol" é
palavra de uso comum; o projeto não tem vínculo, patrocínio ou associação com
personagens, empresas, produtos ou marcas de terceiros. A licença GPL cobre o
código, não a marca, o mascote, a arte ou os textos, que permanecem reservados
à Cara Core Informática (Leis nº 9.609/1998 e nº 9.610/1998).
