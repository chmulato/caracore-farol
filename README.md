<p align="center">
  <img src="assets/mascote-farol.svg" alt="Mascote do CaraCore Farol: um farol com feixe tricolor" width="180">
</p>

<h1 align="center">CaraCore Farol</h1>

<p align="center">
  <strong>O celular que você já tem vira sensor. O computador que você já tem vira painel.</strong><br>
  Projeto aberto, gratuito e transparente até 2028.
</p>

## O que é

O **CaraCore Farol** reúne três ideias que nasceram separadas na Cara Core
Informática:

- **Eco** — lê as redes e os sinais próximos pelo próprio celular.
- **Gasparzinho** — conversa com o celular, inclusive com o SMS do chip.
- **Gaspar** — mostra a situação no computador e guarda o histórico.

Juntas, elas formam um farol: um feixe de luz gira na tela do computador e muda
de cor para avisar, sem palavras, como está a conexão com o celular.

## Como funciona, sem comprar nada

1. Ligue o Bluetooth no celular Android e no computador.
2. Pareie os dois uma única vez, pelo perfil serial de Bluetooth
   (**RFCOMM / SPP**) — o mesmo tipo de pareamento usado por teclados e
   impressoras Bluetooth.
3. Deixe o celular por perto. Ele faz a leitura do ambiente e envia os avisos;
   o computador recebe, guarda e mostra o feixe.

Na primeira vez, o Android pede permissões de Bluetooth, de aparelhos por perto
e de notificações. Para o enlace continuar com a tela apagada, o aplicativo
precisa de uma notificação fixa e de ficar fora da economia de bateria; mesmo
assim, a conexão pode cair quando o celular se afasta ou muda de rede, e volta
sozinha quando o sinal retorna.

Não é preciso comprar placa, dongle, modem ou roteador Wi-Fi dedicado. Também
não há conta nem assinatura. O SMS usado é o do próprio celular: ler e enviar
depende de permissão do Android, e o envio pode ter custo pela operadora — o
Farol não faz disparo em massa. Se o Bluetooth do computador falhar, o rastreio
por e-mail (SMTP/IMAP) funciona como segunda via, mas exige configurar uma
conta (com senha de app ou OAuth2), pode atrasar e o conteúdo sai do aparelho.

A leitura do ambiente é a que o Android permite: lista de redes e sinais
próximos — não é radar e não enxerga aparelhos que não se anunciam.

Funciona com **Windows 10/11** e **Linux**.

## As três cores

| Cor | O que significa |
| --- | --- |
| **Azul** | Tudo certo: enlace saudável, sem pendências. |
| **Amarelo** | Atenção: há fila ou o enlace está instável. |
| **Vermelho** | Alerta: a ponte caiu ou algo exige ação. |

## O que existe hoje

Esta é a **base técnica** do projeto: o modelo do mascote e do HUD, os contratos
da ponte Bluetooth, do correio de rastreio e da base local já estão no
repositório e cobertos por testes automáticos.

**Ainda não há aplicativo para instalar.** Quando houver uma versão pronta, ela
será publicada na vitrine [download.caracore.com.br](https://download.caracore.com.br).
Nada aqui promete download que ainda não existe.

O histórico fica num arquivo SQLite local do computador. Mantenha esse arquivo
em disco local, não em pasta sincronizada (OneDrive, Dropbox), porque o modo WAL
do SQLite espera disco local.

## Uma oficina aberta até 2028

O Farol é uma oficina pública: o código, as decisões e os testes ficam à vista,
sob a licença **GPL-3.0-or-later**, com contribuições assinadas (DCO). O
horizonte de trabalho é **2028**:

- **2026** — base, contratos e testes.
- **2027** — aplicativos Android e desktop rodando em aparelho real.
- **2028** — consolidação e homologação pública.

As datas são alvo de trabalho, não promessa de lançamento.

## Quer o detalhe técnico?

A arquitetura, os formatos de mensagem, o esquema SQLite e os endereços públicos
estão em **[README_nerd.md](README_nerd.md)**. O histórico datado da oficina
fica em **[docs/REGISTRO.md](docs/REGISTRO.md)**.

A página pública do projeto está em
**[chmulato.github.io/caracore-farol](https://chmulato.github.io/caracore-farol/)**,
servida pelo GitHub Pages a partir de `master`/`docs`. Ainda não há domínio
próprio nem `CNAME`; esse endereço é o oficial enquanto o DNS do Farol não
existir.

## Vitrine e portfólio

O CaraCore Farol é um **utilitário gratuito e aberto** que mostra, na prática,
a engenharia **local-first** da Cara Core Informática — os dados ficam no
aparelho, sem depender de nuvem.

Conheça também os produtos comerciais da casa, no portfólio:

- [**CaraCore PDV**](https://www.caracore.com.br) — ponto de venda para o balcão, com os dados na loja.
- [**Ink Agenda**](https://www.caracore.com.br) — agenda, equipe e atendimento no desktop.
- [**CaraCore Hub**](https://www.caracore.com.br) — central local para o dia a dia da operação.
- [**CaraCore CSO**](https://www.caracore.com.br) — gestão para frotas e transportes.

Portfólio: [www.caracore.com.br](https://www.caracore.com.br) ·
Downloads: [download.caracore.com.br](https://download.caracore.com.br)

## Licença e Propriedade Intelectual

O código-fonte e o arquivo vetorial do mascote publicado em `assets/` são
software livre sob a **GNU General Public License v3.0 ou posterior**
(`GPL-3.0-or-later`), com o texto integral em [LICENSE](LICENSE).

O projeto é mantido por **Cara Core Informática** (CNPJ 23.969.028/0001-37),
sob responsabilidade de **Christian Vladimir Uhdre Mulato**, em Campo Largo,
Paraná, Brasil.

**CaraCore Farol** é denominação própria da Cara Core Informática. "Farol" é
palavra de uso comum; o projeto não tem vínculo, patrocínio ou associação com
personagens, empresas, produtos ou marcas de terceiros. A licença cobre o
código e o vetor do mascote; a marca, o nome e a identidade visual permanecem
reservados à Cara Core Informática (Leis nº 9.609/1998 e nº 9.610/1998).

## Como contribuir

Toda contribuição exige assinatura DCO (`git commit -s`) a partir de
2026-12-13. As regras estão em [CONTRIBUTING.md](CONTRIBUTING.md).
