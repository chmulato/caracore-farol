// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.hud;

import org.junit.jupiter.api.Test;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PintorDoFarolTest {

    private static BufferedImage quadro(HudDoFarol hud) {
        BufferedImage imagem = new BufferedImage(400, 400, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = imagem.createGraphics();
        try {
            PintorDoFarol.pintar(g2d, hud, imagem.getWidth(), imagem.getHeight());
        } finally {
            g2d.dispose();
        }
        return imagem;
    }

    @Test
    void fundoEscuroEfeixeNaCorDoEstado() {
        HudDoFarol hud = HudDoFarol.padrao();
        hud.mudarEstado(EstadoDoFarol.VERMELHO);
        BufferedImage imagem = quadro(hud);
        assertEquals(CoresDoFarol.FUNDO.getRGB(), imagem.getRGB(5, 5));
        assertEquals(CoresDoFarol.VERMELHO.getRGB(), imagem.getRGB(284, 200),
                "com angulo zero o feixe aponta para a direita do centro");
    }

    @Test
    void oFeixeAcompanhaAGirada() {
        HudDoFarol hud = new HudDoFarol(new FeixeDoFarol(45.0));
        hud.mudarEstado(EstadoDoFarol.AMARELO);
        hud.avancarQuadro();
        BufferedImage imagem = quadro(hud);
        assertEquals(CoresDoFarol.AMARELO.getRGB(), imagem.getRGB(259, 259));
    }

    @Test
    void dimensaoInvalidaERecusada() {
        BufferedImage imagem = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = imagem.createGraphics();
        try {
            HudDoFarol hud = HudDoFarol.padrao();
            assertThrows(IllegalArgumentException.class, () -> PintorDoFarol.pintar(g2d, hud, 0, 10));
            assertThrows(IllegalArgumentException.class, () -> PintorDoFarol.pintar(g2d, hud, 10, -1));
            assertThrows(NullPointerException.class, () -> PintorDoFarol.pintar(null, hud, 10, 10));
            assertThrows(NullPointerException.class, () -> PintorDoFarol.pintar(g2d, null, 10, 10));
        } finally {
            g2d.dispose();
        }
    }
}
