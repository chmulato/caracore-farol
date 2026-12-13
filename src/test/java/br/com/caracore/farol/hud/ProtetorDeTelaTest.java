// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.hud;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProtetorDeTelaTest {

    @Test
    void ativaSomenteDepoisDaEspera() {
        ProtetorDeTela protetor = new ProtetorDeTela(120_000L);
        protetor.registrarInteracao(1_000L);
        assertFalse(protetor.avaliar(120_999L));
        assertFalse(protetor.ativo());
        assertTrue(protetor.avaliar(121_000L));
        assertTrue(protetor.ativo());
    }

    @Test
    void interacaoReiniciaAContagem() {
        ProtetorDeTela protetor = new ProtetorDeTela(30_000L);
        protetor.registrarInteracao(0L);
        assertTrue(protetor.avaliar(30_000L));
        protetor.registrarInteracao(40_000L);
        assertFalse(protetor.ativo());
        assertFalse(protetor.avaliar(69_999L));
        assertTrue(protetor.avaliar(70_000L));
    }

    @Test
    void esperaInvalidaERecusada() {
        assertThrows(IllegalArgumentException.class, () -> new ProtetorDeTela(0L));
        assertThrows(IllegalArgumentException.class, () -> new ProtetorDeTela(-1L));
    }
}
