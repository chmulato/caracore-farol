// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.persistencia;

import br.com.caracore.farol.hud.EstadoDoFarol;
import br.com.caracore.farol.ponte.TipoDeMensagem;

import java.util.Objects;
import java.util.regex.Pattern;

public record EventoFarol(String identificador, TipoDeMensagem tipo, EstadoDoFarol estado, long quandoMillis, String corpo) {

    private static final Pattern PADRAO_DO_IDENTIFICADOR = Pattern.compile("[A-Za-z0-9._-]{1,64}");

    public EventoFarol {
        if (identificador == null || !PADRAO_DO_IDENTIFICADOR.matcher(identificador).matches()) {
            throw new IllegalArgumentException("identificador deve casar [A-Za-z0-9._-]{1,64}");
        }
        Objects.requireNonNull(tipo, "tipo");
        Objects.requireNonNull(estado, "estado");
        if (quandoMillis <= 0L) {
            throw new IllegalArgumentException("quandoMillis deve ser positivo");
        }
        Objects.requireNonNull(corpo, "corpo");
    }
}
