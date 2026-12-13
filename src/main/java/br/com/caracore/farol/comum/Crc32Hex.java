// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.comum;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.zip.CRC32;

public final class Crc32Hex {

    private Crc32Hex() {
    }

    public static String de(String texto) {
        Objects.requireNonNull(texto, "texto");
        CRC32 crc = new CRC32();
        crc.update(texto.getBytes(StandardCharsets.UTF_8));
        return String.format("%08x", crc.getValue());
    }
}
