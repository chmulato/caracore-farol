// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.correio;

import java.util.Objects;

public record EnvelopeDeCorreio(String remetente, String destinatario, String assunto, String corpo) {

    public EnvelopeDeCorreio {
        exigirTexto(remetente, "remetente");
        exigirTexto(destinatario, "destinatario");
        exigirTexto(assunto, "assunto");
        Objects.requireNonNull(corpo, "corpo");
    }

    private static void exigirTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " nao pode ser vazio");
        }
    }
}
