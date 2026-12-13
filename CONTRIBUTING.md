# Como contribuir

O **CaraCore Farol** é um projeto aberto da Cara Core Informática, publicado sob
a licença [GPL-3.0-or-later](LICENSE). O repositório é público e o
desenvolvimento segue aberto até 2028: código, testes, decisões e correções
entram no histórico público, sem ramo privado paralelo.

## Developer Certificate of Origin (DCO)

A partir de **2026-12-13**, toda contribuição — código, teste, documentação ou
correção — só é aceita com assinatura DCO. Ao assinar, o autor declara que tem
o direito de enviar aquele conteúdo e concorda em licenciá-lo sob a
`GPL-3.0-or-later`.

Assine cada commit:

```bash
git commit -s
```

Isso acrescenta ao commit a linha:

```text
Signed-off-by: Nome <email>
```

O nome e o e-mail devem ser os do autor real e iguais aos configurados em
`git config user.name` e `git config user.email`. Commit sem a linha
`Signed-off-by:` não entra no projeto. A regra vale para todo commit a partir
de 2026-12-13; commits anteriores a essa data não são reescritos nem
invalidados por causa dela.

## Fluxo

1. Abra uma branch a partir de `master`.
2. Faça commits pequenos, cada um assinado com `git commit -s`.
3. Rode `./gradlew test` (no Windows, `gradlew.bat test`) e garanta a suíte
   verde antes de abrir o pull request.
4. Descreva no pull request o que muda, por que muda e como foi testado.

## Cabeçalho obrigatório nos fontes

Todo arquivo de código começa com o cabeçalho SPDX de licença e autoria:

```java
// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato
```

Não remova nem altere esse cabeçalho.

## Conduta e escopo

- Não envie segredos, chaves, dados de clientes ou bases reais.
- Não inclua material de terceiros sem licença compatível.
- A marca, o nome e a identidade visual da Cara Core Informática permanecem
  reservados e não têm vínculo com personagens, empresas ou marcas de
  terceiros. O código e o vetor do mascote em `assets/` seguem a
  `GPL-3.0-or-later`; a marca não é licenciada por ela. Veja a seção de licença
  no [README](README.md).

Ao contribuir, você concorda que a contribuição é distribuída sob
`SPDX-License-Identifier: GPL-3.0-or-later`.
