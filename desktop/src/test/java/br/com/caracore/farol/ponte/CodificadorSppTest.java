// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.ponte;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CodificadorSppTest {

    private final CodificadorSpp codificador = new CodificadorSpp();

    @Test
    void idaEVoltaPreservaConteudoUtf8() {
        EnvelopePonte original = new EnvelopePonte(
                TipoDeMensagem.SMS, "sms-001", 1_767_000_000_000L, "Ação concluída — 100%");
        String linha = codificador.codificar(original);
        assertTrue(linha.endsWith("\n"));
        assertTrue(linha.chars().allMatch(caractere -> caractere < 128), "o quadro na rede e ASCII");
        assertEquals(original, codificador.decodificar(linha));
    }

    @Test
    void quadroComCorpoVazioFunciona() {
        EnvelopePonte ping = new EnvelopePonte(TipoDeMensagem.PING, "ping-1", 1L, "");
        assertEquals(ping, codificador.decodificar(codificador.codificar(ping)));
    }

    @Test
    void crcRecusaCorpoAlterado() {
        String linha = codificador.codificar(new EnvelopePonte(TipoDeMensagem.SMS, "sms-002", 2L, "ok"));
        String adulterada = linha.replace("b2s=", "b3M=");
        QuadroInvalidoException erro = assertThrows(QuadroInvalidoException.class,
                () -> codificador.decodificar(adulterada));
        assertTrue(erro.getMessage().contains("crc32"));
    }

    @Test
    void cabecalhoTipoECamposInvalidosSaoRecusados() {
        assertThrows(QuadroInvalidoException.class,
                () -> codificador.decodificar("FAROL/2|SMS|a|1|00000000|"));
        assertThrows(QuadroInvalidoException.class,
                () -> codificador.decodificar("FAROL/1|FAX|a|1|00000000|"));
        assertThrows(QuadroInvalidoException.class,
                () -> codificador.decodificar("FAROL/1|SMS|a|1|00000000"));
        assertThrows(QuadroInvalidoException.class, () -> codificador.decodificar("   "));
        assertThrows(QuadroInvalidoException.class, () -> codificador.decodificar(null));
        assertThrows(QuadroInvalidoException.class,
                () -> codificador.decodificar("FAROL/1|SMS|a|nao-numero|00000000|"));
    }

    @Test
    void loteIgnoraLinhasVazias() {
        String bloco = codificador.codificar(new EnvelopePonte(TipoDeMensagem.ACK, "ack-1", 1L, "a"))
                + "\n"
                + codificador.codificar(new EnvelopePonte(TipoDeMensagem.EVENTO, "evt-1", 2L, "b"));
        List<EnvelopePonte> envelopes = codificador.decodificarLote(bloco);
        assertEquals(2, envelopes.size());
        assertEquals("ack-1", envelopes.get(0).identificador());
        assertEquals("evt-1", envelopes.get(1).identificador());
    }

    @Test
    void envelopeRecusaIdentificadorInstanteECorpoForaDoLimite() {
        assertThrows(IllegalArgumentException.class,
                () -> new EnvelopePonte(TipoDeMensagem.SMS, "com espaco", 1L, ""));
        assertThrows(IllegalArgumentException.class,
                () -> new EnvelopePonte(TipoDeMensagem.SMS, "", 1L, ""));
        assertThrows(IllegalArgumentException.class,
                () -> new EnvelopePonte(TipoDeMensagem.SMS, "a".repeat(65), 1L, ""));
        assertThrows(IllegalArgumentException.class,
                () -> new EnvelopePonte(TipoDeMensagem.SMS, "a", 0L, ""));
        assertThrows(IllegalArgumentException.class,
                () -> new EnvelopePonte(TipoDeMensagem.SMS, "a", 1L,
                        "x".repeat(EnvelopePonte.LIMITE_DO_CORPO_EM_BYTES + 1)));
        assertThrows(NullPointerException.class,
                () -> new EnvelopePonte(TipoDeMensagem.SMS, "a", 1L, null));
        assertThrows(NullPointerException.class, () -> codificador.decodificarLote(null));
    }
}
