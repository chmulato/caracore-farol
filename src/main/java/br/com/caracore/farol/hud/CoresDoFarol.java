// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.hud;

import java.awt.Color;
import java.util.Objects;

public final class CoresDoFarol {

    public static final Color AZUL = new Color(0x1565C0);
    public static final Color AMARELO = new Color(0xF9A825);
    public static final Color VERMELHO = new Color(0xC62828);
    public static final Color FUNDO = new Color(0x0B132B);

    private CoresDoFarol() {
    }

    public static Color corDo(EstadoDoFarol estado) {
        Objects.requireNonNull(estado, "estado");
        return switch (estado) {
            case AZUL -> AZUL;
            case AMARELO -> AMARELO;
            case VERMELHO -> VERMELHO;
        };
    }
}
