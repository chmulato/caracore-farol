// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.hud;

public final class ProtetorDeTela {

    public static final long ESPERA_PADRAO_MS = 120_000L;

    private final long esperaMs;
    private long ultimaInteracaoMs;
    private boolean ativo;

    public ProtetorDeTela(long esperaMs) {
        if (esperaMs <= 0L) {
            throw new IllegalArgumentException("espera deve ser positiva");
        }
        this.esperaMs = esperaMs;
    }

    public void registrarInteracao(long agoraMs) {
        this.ultimaInteracaoMs = agoraMs;
        this.ativo = false;
    }

    public boolean avaliar(long agoraMs) {
        ativo = agoraMs - ultimaInteracaoMs >= esperaMs;
        return ativo;
    }

    public boolean ativo() {
        return ativo;
    }

    public long esperaMs() {
        return esperaMs;
    }
}
