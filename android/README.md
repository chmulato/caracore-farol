<!--
  SPDX-License-Identifier: GPL-3.0-or-later
  Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato
-->

# Vagalume (Android) - escopo

Modulo Gradle da perna movel do CaraCore Farol, escrito em Java.

## Papel no sistema ponto a ponto local-first

- Par direto com o **Farol** desktop por Bluetooth classico **RFCOMM / SPP**,
  sem servidor central proprietario e sem hardware extra.
- SMS nativo do chip, com as permissoes e os limites do Android.
- Leitura dos sinais de radio e Wi-Fi que o Android entrega; nao e radar.
- Correio fora de banda como segunda via do Farol quando o Bluetooth nao
  alcanca; o transporte SMTP/IMAP e previsto e ainda nao esta implementado.

## Estado

- `src/main/java`: identidade da perna movel em
  `br.com.caracore.farol.vagalume.Vagalume`.
- `src/test/java`: 1 caso que confirma a identidade do Vagalume.
- O modulo usa `java-library` para compilar e testar na maquina de
  desenvolvimento, sem exigir o Android SDK instalado.
- A transicao futura para o Android Gradle Plugin troca apenas o
  `build.gradle` deste modulo: o plugin `com.android.application` substitui
  `java-library`, `sourceCompatibility`/`targetCompatibility` passam a apontar
  para as versoes aceitas pelo AGP e as fontes continuam em `src/main/java`,
  sem mudar de linguagem.
- O aplicativo nao foi publicado e nao ha binario disponivel.
