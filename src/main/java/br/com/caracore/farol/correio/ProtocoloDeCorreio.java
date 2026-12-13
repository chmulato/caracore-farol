// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.correio;

import br.com.caracore.farol.comum.Crc32Hex;
import br.com.caracore.farol.ponte.EnvelopePonte;
import br.com.caracore.farol.ponte.TipoDeMensagem;

import java.util.Objects;

public final class ProtocoloDeCorreio {

    public static final String PREFIXO = "FAROL/1";
    private static final String SEPARADOR = "/";

    public String assunto(EnvelopePonte envelope) {
        Objects.requireNonNull(envelope, "envelope");
        String cabecalho = String.join(SEPARADOR,
                PREFIXO,
                envelope.tipo().name(),
                envelope.identificador(),
                Long.toString(envelope.quandoMillis()));
        return cabecalho + SEPARADOR + Crc32Hex.de(cabecalho);
    }

    public boolean reconhece(String assunto) {
        return assunto != null && assunto.startsWith(PREFIXO + SEPARADOR);
    }

    public EnvelopePonte extrair(String assunto, String corpo) {
        if (!reconhece(assunto)) {
            throw new IllegalArgumentException("assunto nao pertence ao Farol: " + assunto);
        }
        Objects.requireNonNull(corpo, "corpo");
        String[] campos = assunto.split(SEPARADOR, 6);
        if (campos.length != 6) {
            throw new IllegalArgumentException("assunto do Farol incompleto");
        }
        String cabecalho = String.join(SEPARADOR, campos[0], campos[1], campos[2], campos[3], campos[4]);
        if (!Crc32Hex.de(cabecalho).equalsIgnoreCase(campos[5])) {
            throw new IllegalArgumentException("crc32 do assunto nao confere");
        }
        TipoDeMensagem tipo;
        try {
            tipo = TipoDeMensagem.valueOf(campos[2]);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("tipo desconhecido no assunto: " + campos[2], e);
        }
        long quandoMillis;
        try {
            quandoMillis = Long.parseLong(campos[4]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("instante invalido no assunto: " + campos[4], e);
        }
        try {
            return new EnvelopePonte(tipo, campos[3], quandoMillis, corpo);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("envelope de correio invalido: " + e.getMessage(), e);
        }
    }
}
