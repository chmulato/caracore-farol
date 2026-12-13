<p align="center">
  <a href="assets/dupla-vagalume-farol.svg">
    <img src="assets/dupla-vagalume-farol.svg" alt="Vagalume, no celular Android, e Farol, no computador, ligados por uma linha de conversa Bluetooth" width="460">
  </a>
</p>

<h1 align="center">CaraCore Farol</h1>

<p align="center">
  <strong>Vagalume mora no celular. Farol mora no computador.</strong><br>
  Juntos, eles conversam por Bluetooth para mostrar, em cores, como está a conexão.<br>
  Projeto aberto, gratuito e transparente até 2028.
</p>

<p align="center">
  <a href="assets/mascote-farol.svg">Mascote e identidade visual</a>
</p>

## A história da dupla

Imagine um **Vagalume** que mora dentro do celular Android. Ele usa os olhos e
ouvidos que o celular já tem: percebe redes Wi-Fi e sinais Bluetooth por perto e
pode ler e escrever o SMS do chip. Quando vê algo interessante, ele prepara um
recadinho.

Do outro lado existe o **Farol**, que mora no computador. Ele recebe os
recadinhos, guarda tudo numa caderneta local e gira um feixe de luz na tela para
mostrar, sem palavras, como está a conversa.

Para os dois se falarem, basta o **Bluetooth** que já vem nos aparelhos. Você
liga o Bluetooth no celular e no computador e pareia os dois uma única vez. É
como apresentar um amigo ao outro: depois eles se reconhecem e conversam pelo
mesmo tipo de caminho serial usado por teclados e impressoras Bluetooth
(**RFCOMM / SPP**).

Não é preciso comprar placa, dongle, modem ou roteador Wi-Fi dedicado. O
computador precisa ter Bluetooth — algo que já vem em muitos modelos. Também não
há conta nem assinatura obrigatória.

## Como a dupla conversa, sem comprar nada

1. **Ligue o Bluetooth** no celular Android e no computador.
2. **Pareie uma vez.** O Android pede permissões de Bluetooth, de aparelhos por
   perto e de notificações.
3. **Deixe o celular por perto.** O Vagalume observa o que o Android permite e
   envia os avisos; o Farol recebe, guarda e mostra o feixe.

Se o Bluetooth do computador falhar, o Farol ainda pode receber notícias por
e-mail (**SMTP/IMAP**), como um carteiro de reserva. Isso é opcional, exige uma
conta configurada, pode atrasar e faz o conteúdo sair do aparelho.

## As três cores

| Cor | O que a dupla está dizendo |
| --- | --- |
| **Azul** | Pareado e saudável: Vagalume e Farol estão se entendendo. |
| **Amarelo** | Negociando ou buscando par: a conversa ainda está sendo ajustada. |
| **Vermelho** | Alerta: o enlace foi perdido ou entrou a contingência por SMS. |

## Quem é quem

| Onde mora | Nome | O que faz |
| --- | --- | --- |
| Celular **Android** | **Vagalume** | A perna móvel. Reúne as ideias **Eco** e **Gasparzinho**: lê os sinais que o Android permite, conversa com o SMS do chip e envia os recadinhos pela ponte Bluetooth. |
| Computador **Windows 10/11** ou **Linux** | **Farol** | A perna fixa. Reúne o núcleo **Gaspar** e o HUD: recebe a conversa, guarda na base local, opera o correio de reserva e gira o feixe Azul, Amarelo ou Vermelho. |

Quando o aplicativo Android existir, ele será feito em **Kotlin/Android
padrão**, sem hardware externo. O aplicativo desktop também usará o Bluetooth e
a tela do próprio computador.

## O que a dupla ainda precisa combinar

A ideia é simples, mas o Android tem regras. Para o Vagalume continuar acordado
com a tela apagada, ele precisa de uma notificação fixa e de ficar fora da
economia de bateria; mesmo assim, o enlace pode cair quando o celular se afasta
e volta sozinho quando o sinal retorna. O SMS é o do próprio chip: depende de
permissão e o envio pode ter custo pela operadora — não há disparo em massa. A
leitura do ambiente é a que o Android entrega (redes e anúncios próximos); não é
radar e não enxerga aparelhos que não se anunciam.

## O que existe hoje

Esta é a **base técnica** do projeto: o modelo do mascote e do HUD, os contratos
da ponte Bluetooth, do correio de rastreio e da base local já estão no
repositório e cobertos por testes automáticos.

**Ainda não há aplicativo para instalar** — nem o Vagalume Android, nem o Farol
desktop. Quando houver uma versão pronta, ela será publicada na vitrine
[download.caracore.com.br](https://download.caracore.com.br). Nada aqui promete
download que ainda não existe.

O histórico do Farol fica num arquivo SQLite local do computador. Mantenha esse
arquivo em disco local, não em pasta sincronizada (OneDrive, Dropbox), porque o
modo WAL do SQLite espera disco local.

## Uma oficina aberta até 2028

O Farol é uma oficina pública: o código, as decisões e os testes ficam à vista,
sob a licença **GPL-3.0-or-later**, com contribuições assinadas (DCO). O
horizonte de trabalho é **2028**:

- **2026** — base, contratos e testes.
- **2027** — aplicativos Android e desktop rodando em aparelho real.
- **2028** — consolidação e homologação pública.

As datas são alvo de trabalho, não promessa de lançamento.

## Quer o detalhe técnico?

A arquitetura dos dois lados, os formatos de mensagem, o esquema SQLite e os
endereços públicos estão em **[README_nerd.md](README_nerd.md)**. O histórico
datado da oficina fica em **[docs/REGISTRO.md](docs/REGISTRO.md)**.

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

O código-fonte e os arquivos vetoriais publicados em `assets/` — o mascote, o
Vagalume e a dupla — são software livre sob a **GNU General Public License v3.0
ou posterior** (`GPL-3.0-or-later`), com o texto integral em [LICENSE](LICENSE).

O projeto é mantido por **Cara Core Informática** (CNPJ 23.969.028/0001-37),
sob responsabilidade de **Christian Vladimir Uhdre Mulato**, em Campo Largo,
Paraná, Brasil.

**CaraCore Farol**, **Vagalume** e **Farol** são denominações próprias da Cara
Core Informática. "Farol" e "vagalume" são palavras de uso comum; o projeto não
tem vínculo, patrocínio ou associação com personagens, empresas, produtos ou
marcas de terceiros. A licença cobre o código e os vetores; a marca, o nome e a
identidade visual permanecem reservados à Cara Core Informática (Leis nº
9.609/1998 e nº 9.610/1998).

## Como contribuir

Toda contribuição exige assinatura DCO (`git commit -s`) a partir de
2026-12-13. As regras estão em [CONTRIBUTING.md](CONTRIBUTING.md).
