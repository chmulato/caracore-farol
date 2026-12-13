// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.correio;

import java.util.List;

public interface CanalDeCorreio {

    void enviar(EnvelopeDeCorreio mensagem);

    List<EnvelopeDeCorreio> receber();
}
