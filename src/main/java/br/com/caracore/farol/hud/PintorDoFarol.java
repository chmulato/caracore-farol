// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.hud;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.util.Objects;

public final class PintorDoFarol {

    public static final double RAIO_RELATIVO = 0.42;
    public static final double ABERTURA_DO_FEIXE_GRAUS = 36.0;
    public static final double RAIO_DO_NUCLEO_RELATIVO = 0.05;

    private PintorDoFarol() {
    }

    public static void pintar(Graphics2D g2d, HudDoFarol hud, int largura, int altura) {
        Objects.requireNonNull(g2d, "g2d");
        Objects.requireNonNull(hud, "hud");
        if (largura <= 0 || altura <= 0) {
            throw new IllegalArgumentException("largura e altura devem ser positivas");
        }

        Color corAnterior = g2d.getColor();
        Object antiAnterior = g2d.getRenderingHint(RenderingHints.KEY_ANTIALIASING);
        try {
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2d.setColor(CoresDoFarol.FUNDO);
            g2d.fillRect(0, 0, largura, altura);

            double centroX = largura / 2.0;
            double centroY = altura / 2.0;
            double raio = Math.min(largura, altura) * RAIO_RELATIVO;
            double angulo = Math.toRadians(hud.feixe().anguloGraus());
            double meiaAbertura = Math.toRadians(ABERTURA_DO_FEIXE_GRAUS / 2.0);

            Polygon feixe = new Polygon();
            feixe.addPoint((int) Math.round(centroX), (int) Math.round(centroY));
            feixe.addPoint(
                    (int) Math.round(centroX + raio * Math.cos(angulo - meiaAbertura)),
                    (int) Math.round(centroY + raio * Math.sin(angulo - meiaAbertura)));
            feixe.addPoint(
                    (int) Math.round(centroX + raio * Math.cos(angulo + meiaAbertura)),
                    (int) Math.round(centroY + raio * Math.sin(angulo + meiaAbertura)));

            g2d.setColor(hud.corAtual());
            g2d.fillPolygon(feixe);

            int raioNucleo = Math.max(1, (int) Math.round(Math.min(largura, altura) * RAIO_DO_NUCLEO_RELATIVO));
            int nucleoX = (int) Math.round(centroX) - raioNucleo;
            int nucleoY = (int) Math.round(centroY) - raioNucleo;
            g2d.fillOval(nucleoX, nucleoY, raioNucleo * 2, raioNucleo * 2);
        } finally {
            g2d.setColor(corAnterior);
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    antiAnterior == null ? RenderingHints.VALUE_ANTIALIAS_DEFAULT : antiAnterior);
        }
    }
}
