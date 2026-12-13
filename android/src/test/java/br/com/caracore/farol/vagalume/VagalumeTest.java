// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.vagalume;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VagalumeTest {

    @Test
    void identificaAPernaMovel() {
        assertEquals("Vagalume", Vagalume.NOME);
        assertTrue(Vagalume.identificacao().startsWith(Vagalume.NOME + " ("));
        assertTrue(Vagalume.identificacao().endsWith(Vagalume.PERNA + ")"));
    }
}
