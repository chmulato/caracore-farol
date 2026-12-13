// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.ponte;

import br.com.caracore.farol.comum.Crc32Hex;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Objects;

public final class CodificadorSpp {

    public static final String CABECALHO = "FAROL/1";
    public static final String SEPARADOR = "|";

    public String codificar(EnvelopePonte envelope) {
        Objects.requireNonNull(envelope, "envelope");
        String corpo = Base64.getEncoder().encodeToString(envelope.corpo().getBytes(StandardCharsets.UTF_8));
        String cabecalho = String.join(SEPARADOR,
                CABECALHO,
                envelope.tipo().name(),
                envelope.identificador(),
                Long.toString(envelope.quandoMillis()));
        String crc = Crc32Hex.de(cabecalho + SEPARADOR + corpo);
        return cabecalho + SEPARADOR + crc + SEPARADOR + corpo + "\n";
    }

    public EnvelopePonte decodificar(String linha) {
        if (linha == null) {
            throw new QuadroInvalidoException("quadro ausente");
        }
        String quadro = linha.strip();
        if (quadro.isEmpty()) {
            throw new QuadroInvalidoException("quadro vazio");
        }
        String[] campos = quadro.split("\\" + SEPARADOR, 6);
        if (campos.length != 6) {
            throw new QuadroInvalidoException("quadro deve ter 6 campos");
        }
        if (!CABECALHO.equals(campos[0])) {
            throw new QuadroInvalidoException("cabecalho desconhecido: " + campos[0]);
        }
        TipoDeMensagem tipo = tipoDe(campos[1]);
        long quandoMillis = instanteDe(campos[3]);
        String cabecalho = String.join(SEPARADOR, CABECALHO, campos[1], campos[2], campos[3]);
        String crcEsperado = Crc32Hex.de(cabecalho + SEPARADOR + campos[5]);
        if (!crcEsperado.equalsIgnoreCase(campos[4])) {
            throw new QuadroInvalidoException("crc32 nao confere");
        }
        String corpo;
        try {
            corpo = new String(Base64.getDecoder().decode(campos[5]), StandardCharsets.UTF_8);
        } catch (IllegalArgumentException e) {
            throw new QuadroInvalidoException("corpo nao e base64 valido", e);
        }
        try {
            return new EnvelopePonte(tipo, campos[2], quandoMillis, corpo);
        } catch (IllegalArgumentException e) {
            throw new QuadroInvalidoException("envelope invalido: " + e.getMessage(), e);
        }
    }

    public List<EnvelopePonte> decodificarLote(String bloco) {
        Objects.requireNonNull(bloco, "bloco");
        List<EnvelopePonte> envelopes = new ArrayList<>();
        for (String linha : bloco.split("\n")) {
            if (!linha.isBlank()) {
                envelopes.add(decodificar(linha));
            }
        }
        return envelopes;
    }

    private static TipoDeMensagem tipoDe(String token) {
        try {
            return TipoDeMensagem.valueOf(token);
        } catch (IllegalArgumentException e) {
            throw new QuadroInvalidoException("tipo desconhecido: " + token, e);
        }
    }

    private static long instanteDe(String token) {
        try {
            return Long.parseLong(token);
        } catch (NumberFormatException e) {
            throw new QuadroInvalidoException("instante invalido: " + token, e);
        }
    }
}
