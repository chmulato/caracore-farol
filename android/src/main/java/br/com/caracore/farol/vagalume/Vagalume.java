// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.vagalume;

/**
 * Identidade da perna movel (Vagalume) no arranjo da dupla.
 *
 * <p>O aplicativo Android ainda nao foi publicado. Este modulo existe para que
 * a frente movel compile e teste em Java puro, ao lado do Farol, ate a entrada
 * do Android Gradle Plugin.
 */
public final class Vagalume {

    public static final String NOME = "Vagalume";

    public static final String PERNA = "movel";

    private Vagalume() {
    }

    public static String identificacao() {
        return NOME + " (" + PERNA + ")";
    }
}
