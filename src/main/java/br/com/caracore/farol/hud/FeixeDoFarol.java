// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.hud;

public final class FeixeDoFarol {

    public static final double VOLTA_COMPLETA_GRAUS = 360.0;

    private final double passoGraus;
    private double anguloGraus;

    public FeixeDoFarol(double passoGraus) {
        if (!Double.isFinite(passoGraus) || passoGraus <= 0.0 || passoGraus > VOLTA_COMPLETA_GRAUS) {
            throw new IllegalArgumentException("passo deve estar entre 0 (exclusivo) e 360 graus");
        }
        this.passoGraus = passoGraus;
    }

    public void girar() {
        anguloGraus = (anguloGraus + passoGraus) % VOLTA_COMPLETA_GRAUS;
    }

    public double anguloGraus() {
        return anguloGraus;
    }

    public double passoGraus() {
        return passoGraus;
    }
}
