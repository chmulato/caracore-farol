// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.hud;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HudDoFarolTest {

    @Test
    void comecaEmAzulComFeixeParado() {
        HudDoFarol hud = HudDoFarol.padrao();
        assertEquals(EstadoDoFarol.AZUL, hud.estado());
        assertEquals(CoresDoFarol.AZUL, hud.corAtual());
        assertEquals(0.0, hud.feixe().anguloGraus());
    }

    @Test
    void cadaEstadoTemSuaCor() {
        HudDoFarol hud = HudDoFarol.padrao();
        hud.mudarEstado(EstadoDoFarol.AMARELO);
        assertEquals(CoresDoFarol.AMARELO, hud.corAtual());
        hud.mudarEstado(EstadoDoFarol.VERMELHO);
        assertEquals(CoresDoFarol.VERMELHO, hud.corAtual());
        hud.mudarEstado(EstadoDoFarol.AZUL);
        assertEquals(CoresDoFarol.AZUL, hud.corAtual());
    }

    @Test
    void asCoresSaoDistintasEOpacas() {
        assertNotEquals(CoresDoFarol.AZUL, CoresDoFarol.AMARELO);
        assertNotEquals(CoresDoFarol.AMARELO, CoresDoFarol.VERMELHO);
        assertNotEquals(CoresDoFarol.AZUL, CoresDoFarol.VERMELHO);
        assertEquals(255, CoresDoFarol.AZUL.getAlpha());
        assertEquals(255, CoresDoFarol.AMARELO.getAlpha());
        assertEquals(255, CoresDoFarol.VERMELHO.getAlpha());
        assertEquals(CoresDoFarol.FUNDO, CoresDoFarol.FUNDO);
    }

    @Test
    void estadoNuloEDimensaoInvalidaSaoRecusados() {
        HudDoFarol hud = HudDoFarol.padrao();
        assertThrows(NullPointerException.class, () -> hud.mudarEstado(null));
        assertThrows(NullPointerException.class, () -> new HudDoFarol(null));
        assertThrows(NullPointerException.class, () -> CoresDoFarol.corDo(null));
        assertThrows(IllegalArgumentException.class, () -> new FeixeDoFarol(0.0));
        assertThrows(IllegalArgumentException.class, () -> new FeixeDoFarol(-5.0));
        assertThrows(IllegalArgumentException.class, () -> new FeixeDoFarol(361.0));
    }

    @Test
    void oFeixeDaUmaVoltaCompletaSemEstourar() {
        FeixeDoFarol feixe = new FeixeDoFarol(45.0);
        for (int i = 0; i < 8; i++) {
            feixe.girar();
        }
        assertEquals(0.0, feixe.anguloGraus(), 1e-9);
        feixe.girar();
        assertEquals(45.0, feixe.anguloGraus(), 1e-9);
    }
}
