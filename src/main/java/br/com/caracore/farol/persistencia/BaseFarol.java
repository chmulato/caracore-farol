// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Cara Core Informatica - Christian Vladimir Uhdre Mulato

package br.com.caracore.farol.persistencia;

import br.com.caracore.farol.hud.EstadoDoFarol;
import br.com.caracore.farol.ponte.TipoDeMensagem;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class BaseFarol implements AutoCloseable {

    private static final String URL = "jdbc:sqlite:";

    private final Connection conexao;

    public BaseFarol(Path arquivo) {
        Objects.requireNonNull(arquivo, "arquivo");
        try {
            this.conexao = DriverManager.getConnection(URL + arquivo.toAbsolutePath());
        } catch (SQLException e) {
            throw new IllegalStateException("falha ao abrir a base do Farol", e);
        }
        try {
            preparar();
        } catch (SQLException e) {
            try {
                conexao.close();
            } catch (SQLException fechamento) {
                e.addSuppressed(fechamento);
            }
            throw new IllegalStateException("falha ao preparar a base do Farol", e);
        }
    }

    private void preparar() throws SQLException {
        try (Statement comando = conexao.createStatement()) {
            comando.execute("PRAGMA journal_mode=WAL");
            comando.execute("PRAGMA synchronous=NORMAL");
            comando.execute("PRAGMA busy_timeout=5000");
            comando.execute("""
                    CREATE TABLE IF NOT EXISTS eventos (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        identificador TEXT NOT NULL UNIQUE,
                        tipo TEXT NOT NULL,
                        estado TEXT NOT NULL,
                        quando_ms INTEGER NOT NULL,
                        corpo TEXT NOT NULL
                    )
                    """);
            comando.execute("CREATE INDEX IF NOT EXISTS idx_eventos_quando ON eventos (quando_ms DESC, id DESC)");
        }
    }

    public boolean registrar(EventoFarol evento) {
        Objects.requireNonNull(evento, "evento");
        String sql = "INSERT OR IGNORE INTO eventos (identificador, tipo, estado, quando_ms, corpo) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, evento.identificador());
            comando.setString(2, evento.tipo().name());
            comando.setString(3, evento.estado().name());
            comando.setLong(4, evento.quandoMillis());
            comando.setString(5, evento.corpo());
            return comando.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new IllegalStateException("falha ao registrar evento", e);
        }
    }

    public List<EventoFarol> ultimos(int limite) {
        if (limite <= 0) {
            throw new IllegalArgumentException("limite deve ser positivo");
        }
        String sql = "SELECT identificador, tipo, estado, quando_ms, corpo FROM eventos ORDER BY quando_ms DESC, id DESC LIMIT ?";
        try (PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, limite);
            try (ResultSet resultado = comando.executeQuery()) {
                List<EventoFarol> eventos = new ArrayList<>();
                while (resultado.next()) {
                    eventos.add(new EventoFarol(
                            resultado.getString("identificador"),
                            TipoDeMensagem.valueOf(resultado.getString("tipo")),
                            EstadoDoFarol.valueOf(resultado.getString("estado")),
                            resultado.getLong("quando_ms"),
                            resultado.getString("corpo")));
                }
                return eventos;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("falha ao ler eventos", e);
        }
    }

    public long total() {
        try (Statement comando = conexao.createStatement();
             ResultSet resultado = comando.executeQuery("SELECT COUNT(*) FROM eventos")) {
            return resultado.next() ? resultado.getLong(1) : 0L;
        } catch (SQLException e) {
            throw new IllegalStateException("falha ao contar eventos", e);
        }
    }

    public String modoDeJornal() {
        try (Statement comando = conexao.createStatement();
             ResultSet resultado = comando.executeQuery("PRAGMA journal_mode")) {
            return resultado.next() ? resultado.getString(1) : "";
        } catch (SQLException e) {
            throw new IllegalStateException("falha ao ler o modo de jornal", e);
        }
    }

    @Override
    public void close() {
        try {
            conexao.close();
        } catch (SQLException e) {
            throw new IllegalStateException("falha ao fechar a base do Farol", e);
        }
    }
}
