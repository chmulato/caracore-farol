<!--
  SPDX-License-Identifier: GPL-3.0-or-later
  Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato
-->

# Vagalume (Android) - escopo

Diretorio reservado para a perna movel do CaraCore Farol. Ainda nao contem
projeto Gradle, fontes Kotlin, manifesto Android nem dependencias.

## Papel no sistema ponto a ponto local-first

- Par direto com o **Farol** desktop por Bluetooth classico **RFCOMM / SPP**,
  sem servidor central proprietario e sem hardware extra.
- SMS nativo do chip, com as permissoes e os limites do Android.
- Leitura dos sinais de radio e Wi-Fi que o Android entrega; nao e radar.
- Correio fora de banda como segunda via do Farol quando o Bluetooth nao
  alcanca; o transporte SMTP/IMAP e previsto e ainda nao esta implementado.

## Estado

Este e um marcador de escopo para o horizonte 2028. O aplicativo nao foi
publicado e nao ha binario disponivel. Quando o projeto Android existir, ele
tera README, build e instrucoes proprios neste diretorio, sob a mesma licenca
`GPL-3.0-or-later` e o mesmo DCO do restante do repositorio.
