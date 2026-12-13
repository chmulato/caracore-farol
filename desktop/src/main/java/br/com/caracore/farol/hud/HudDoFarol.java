// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.hud;

import java.awt.Color;
import java.util.Objects;

public final class HudDoFarol {

    public static final double PASSO_PADRAO_GRAUS = 12.0;

    private final FeixeDoFarol feixe;
    private EstadoDoFarol estado = EstadoDoFarol.AZUL;

    public HudDoFarol(FeixeDoFarol feixe) {
        this.feixe = Objects.requireNonNull(feixe, "feixe");
    }

    public static HudDoFarol padrao() {
        return new HudDoFarol(new FeixeDoFarol(PASSO_PADRAO_GRAUS));
    }

    public void mudarEstado(EstadoDoFarol novoEstado) {
        estado = Objects.requireNonNull(novoEstado, "novoEstado");
    }

    public EstadoDoFarol estado() {
        return estado;
    }

    public FeixeDoFarol feixe() {
        return feixe;
    }

    public Color corAtual() {
        return CoresDoFarol.corDo(estado);
    }

    public void avancarQuadro() {
        feixe.girar();
    }
}
