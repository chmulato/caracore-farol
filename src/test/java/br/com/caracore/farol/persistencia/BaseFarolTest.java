// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.persistencia;

import br.com.caracore.farol.hud.EstadoDoFarol;
import br.com.caracore.farol.ponte.TipoDeMensagem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BaseFarolTest {

    @TempDir
    Path pasta;

    @Test
    void abreEmModoWalECriaEsquema() {
        try (BaseFarol base = new BaseFarol(pasta.resolve("farol.db"))) {
            assertEquals("wal", base.modoDeJornal().toLowerCase(Locale.ROOT));
            assertEquals(0L, base.total());
        }
    }

    @Test
    void registroEIdempotentePeloIdentificador() {
        try (BaseFarol base = new BaseFarol(pasta.resolve("farol.db"))) {
            EventoFarol evento = new EventoFarol("sms-1", TipoDeMensagem.SMS, EstadoDoFarol.AZUL, 1_000L, "chegou");
            assertTrue(base.registrar(evento));
            assertFalse(base.registrar(evento));
            assertEquals(1L, base.total());
        }
    }

    @Test
    void leituraOrdenaPorInstanteENasEmpaquesPeloMaisNovo() {
        try (BaseFarol base = new BaseFarol(pasta.resolve("farol.db"))) {
            base.registrar(new EventoFarol("a", TipoDeMensagem.SMS, EstadoDoFarol.AZUL, 2_000L, "a"));
            base.registrar(new EventoFarol("b", TipoDeMensagem.PING, EstadoDoFarol.AMARELO, 3_000L, "b"));
            base.registrar(new EventoFarol("c", TipoDeMensagem.ACK, EstadoDoFarol.VERMELHO, 2_000L, "c"));

            List<EventoFarol> ultimos = base.ultimos(10);

            assertEquals(List.of("b", "c", "a"), ultimos.stream().map(EventoFarol::identificador).toList());
            assertEquals("b", base.ultimos(1).get(0).identificador());
            assertThrows(IllegalArgumentException.class, () -> base.ultimos(0));
        }
    }

    @Test
    void dadosSobrevivemAReabertura() {
        Path arquivo = pasta.resolve("farol.db");
        try (BaseFarol base = new BaseFarol(arquivo)) {
            base.registrar(new EventoFarol("sms-9", TipoDeMensagem.SMS, EstadoDoFarol.VERMELHO, 9_000L, "alerta"));
        }
        try (BaseFarol base = new BaseFarol(arquivo)) {
            assertEquals(1L, base.total());
            assertEquals("alerta", base.ultimos(1).get(0).corpo());
            assertEquals("wal", base.modoDeJornal().toLowerCase(Locale.ROOT));
        }
    }

    @Test
    void eventoInvalidoERecusado() {
        assertThrows(IllegalArgumentException.class,
                () -> new EventoFarol("com espaco", TipoDeMensagem.SMS, EstadoDoFarol.AZUL, 1L, ""));
        assertThrows(IllegalArgumentException.class,
                () -> new EventoFarol("a", TipoDeMensagem.SMS, EstadoDoFarol.AZUL, 0L, ""));
        assertThrows(NullPointerException.class,
                () -> new EventoFarol("a", null, EstadoDoFarol.AZUL, 1L, ""));
        assertThrows(NullPointerException.class,
                () -> new EventoFarol("a", TipoDeMensagem.SMS, null, 1L, ""));
        assertThrows(NullPointerException.class,
                () -> new EventoFarol("a", TipoDeMensagem.SMS, EstadoDoFarol.AZUL, 1L, null));
    }
}
