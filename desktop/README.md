<!--
  SPDX-License-Identifier: GPL-3.0-or-later
  Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato
-->

# Farol (Desktop)

Modulo Maven da perna fixa do CaraCore Farol, para Windows 10/11 e Linux.

- `src/main/java`: nucleo comum, HUD, ponte SPP, correio e persistencia SQLite
  WAL.
- `src/test/java`: 28 casos da suite.
- Requisitos: JDK 21 e Maven 3.9+.
- Na raiz do repositorio, `mvn test` monta este modulo e roda a suite.

O nucleo atual implementa o marcador, o protocolo e o `RastreadorCorreio`
sobre `CanalDeCorreio`; o transporte SMTP/IMAP e previsto atras da interface e
ainda nao esta implementado. O aplicativo desktop completo ainda nao foi
publicado.
