// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.correio;

import br.com.caracore.farol.ponte.EnvelopePonte;
import br.com.caracore.farol.ponte.TipoDeMensagem;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RastreadorCorreioTest {

    private static final class CanalDeTeste implements CanalDeCorreio {

        private final List<EnvelopeDeCorreio> enviadas = new ArrayList<>();
        private final List<EnvelopeDeCorreio> entrada = new ArrayList<>();

        @Override
        public void enviar(EnvelopeDeCorreio mensagem) {
            enviadas.add(mensagem);
        }

        @Override
        public List<EnvelopeDeCorreio> receber() {
            return List.copyOf(entrada);
        }
    }

    @Test
    void envioUsaMarcadorEMesmoCorpo() {
        CanalDeTeste canal = new CanalDeTeste();
        RastreadorCorreio rastreador = new RastreadorCorreio("farol@caracore.com.br", "tracker@caracore.com.br", canal);
        EnvelopePonte envelope = new EnvelopePonte(TipoDeMensagem.SMS, "sms-10", 10L, "Ação concluída");

        rastreador.enviar(envelope);

        assertEquals(1, canal.enviadas.size());
        EnvelopeDeCorreio enviada = canal.enviadas.get(0);
        assertEquals("farol@caracore.com.br", enviada.remetente());
        assertEquals("tracker@caracore.com.br", enviada.destinatario());
        assertTrue(enviada.assunto().startsWith(ProtocoloDeCorreio.PREFIXO + "/SMS/sms-10/10/"));
        assertEquals("Ação concluída", enviada.corpo());
    }

    @Test
    void idaEVoltaPeloCorreio() {
        CanalDeTeste canal = new CanalDeTeste();
        RastreadorCorreio rastreador = new RastreadorCorreio("a@x", "b@y", canal);
        EnvelopePonte envelope = new EnvelopePonte(TipoDeMensagem.EVENTO, "evt-7", 7L, "feixe azul");

        rastreador.enviar(envelope);
        canal.entrada.add(canal.enviadas.get(0));

        assertEquals(List.of(envelope), rastreador.sincronizar());
    }

    @Test
    void mensagemDeTerceiroEIgnorada() {
        CanalDeTeste canal = new CanalDeTeste();
        RastreadorCorreio rastreador = new RastreadorCorreio("a@x", "b@y", canal);
        canal.entrada.add(new EnvelopeDeCorreio("outro@exemplo.com", "b@y", "Oferta imperdivel", "clique aqui"));

        assertTrue(rastreador.sincronizar().isEmpty());
    }

    @Test
    void assuntoAdulteradoERecusado() {
        ProtocoloDeCorreio protocolo = new ProtocoloDeCorreio();
        String assunto = protocolo.assunto(new EnvelopePonte(TipoDeMensagem.SMS, "sms-11", 11L, "x"));
        String adulterado = assunto.replace("sms-11", "sms-12");
        assertThrows(IllegalArgumentException.class, () -> protocolo.extrair(adulterado, "x"));
    }

    @Test
    void assuntoIncompletoOuDeTerceiroERecusado() {
        ProtocoloDeCorreio protocolo = new ProtocoloDeCorreio();
        assertThrows(IllegalArgumentException.class, () -> protocolo.extrair("FAROL/1", "x"));
        assertThrows(IllegalArgumentException.class, () -> protocolo.extrair("FAROL/1/SMS", "x"));
        assertThrows(IllegalArgumentException.class, () -> protocolo.extrair("FAROL/2/SMS/a/1/00000000", "x"));
        assertFalse(protocolo.reconhece("FAROL/2/SMS/a/1/00000000"));
        assertFalse(protocolo.reconhece(null));
    }

    @Test
    void envelopeDeCorreioExigeRemetenteDestinatarioEAssunto() {
        assertThrows(IllegalArgumentException.class,
                () -> new EnvelopeDeCorreio("", "b@y", "a", "c"));
        assertThrows(IllegalArgumentException.class,
                () -> new EnvelopeDeCorreio("a@x", " ", "a", "c"));
        assertThrows(IllegalArgumentException.class,
                () -> new EnvelopeDeCorreio("a@x", "b@y", "", "c"));
        assertThrows(NullPointerException.class,
                () -> new EnvelopeDeCorreio("a@x", "b@y", "a", null));
    }
}
