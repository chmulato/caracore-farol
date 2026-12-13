// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.ponte;

public final class QuadroInvalidoException extends IllegalArgumentException {

    public QuadroInvalidoException(String mensagem) {
        super(mensagem);
    }

    public QuadroInvalidoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
