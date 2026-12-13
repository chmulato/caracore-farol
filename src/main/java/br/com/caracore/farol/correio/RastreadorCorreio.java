// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.correio;

import br.com.caracore.farol.ponte.EnvelopePonte;

import java.util.List;
import java.util.Objects;

public final class RastreadorCorreio {

    private final String remetente;
    private final String destinatario;
    private final CanalDeCorreio canal;
    private final ProtocoloDeCorreio protocolo = new ProtocoloDeCorreio();

    public RastreadorCorreio(String remetente, String destinatario, CanalDeCorreio canal) {
        this.remetente = Objects.requireNonNull(remetente, "remetente");
        this.destinatario = Objects.requireNonNull(destinatario, "destinatario");
        this.canal = Objects.requireNonNull(canal, "canal");
    }

    public void enviar(EnvelopePonte envelope) {
        Objects.requireNonNull(envelope, "envelope");
        canal.enviar(new EnvelopeDeCorreio(
                remetente,
                destinatario,
                protocolo.assunto(envelope),
                envelope.corpo()));
    }

    public List<EnvelopePonte> coletar(List<EnvelopeDeCorreio> recebidas) {
        Objects.requireNonNull(recebidas, "recebidas");
        return recebidas.stream()
                .filter(mensagem -> protocolo.reconhece(mensagem.assunto()))
                .map(mensagem -> protocolo.extrair(mensagem.assunto(), mensagem.corpo()))
                .toList();
    }

    public List<EnvelopePonte> sincronizar() {
        return coletar(canal.receber());
    }
}
