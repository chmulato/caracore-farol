// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.ponte;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.regex.Pattern;

public record EnvelopePonte(TipoDeMensagem tipo, String identificador, long quandoMillis, String corpo) {

    public static final int LIMITE_DO_CORPO_EM_BYTES = 2048;
    private static final Pattern PADRAO_DO_IDENTIFICADOR = Pattern.compile("[A-Za-z0-9._-]{1,64}");

    public EnvelopePonte {
        Objects.requireNonNull(tipo, "tipo");
        if (identificador == null || !PADRAO_DO_IDENTIFICADOR.matcher(identificador).matches()) {
            throw new IllegalArgumentException("identificador deve casar [A-Za-z0-9._-]{1,64}");
        }
        if (quandoMillis <= 0L) {
            throw new IllegalArgumentException("quandoMillis deve ser positivo");
        }
        Objects.requireNonNull(corpo, "corpo");
        if (corpo.getBytes(StandardCharsets.UTF_8).length > LIMITE_DO_CORPO_EM_BYTES) {
            throw new IllegalArgumentException("corpo acima de " + LIMITE_DO_CORPO_EM_BYTES + " bytes");
        }
    }
}
