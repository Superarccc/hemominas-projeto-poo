package br.vianna.hemominas.service;

import br.vianna.hemominas.dao.impl.ConquistaDAO;
import br.vianna.hemominas.dao.impl.ConquistaDesbloqueadaDAO;
import br.vianna.hemominas.dao.impl.DoacaoDAO;
import br.vianna.hemominas.model.Conquista;
import br.vianna.hemominas.model.ConquistaDesbloqueada;
import br.vianna.hemominas.model.user.Doador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ConquistasService {
    private final ConquistaDAO conquistaDAO;
    private final ConquistaDesbloqueadaDAO desbloqueioDAO;
    private final DoacaoDAO doacaoDAO;

    public ConquistasService() {
        this.conquistaDAO = new ConquistaDAO();
        this.desbloqueioDAO = new ConquistaDesbloqueadaDAO();
        this.doacaoDAO = new DoacaoDAO();
    }

    public void processarDesbloqueios(int doadorId, Connection conn) throws SQLException {
        String sqlLockDoador = "SELECT id FROM doador WHERE id = ? FOR UPDATE";
        try (PreparedStatement stmtLock = conn.prepareStatement(sqlLockDoador)) {
            stmtLock.setInt(1, doadorId);
            try (ResultSet rsLock = stmtLock.executeQuery()) {
                if (!rsLock.next()) {
                    throw new SQLException("Doador com ID " + doadorId + " não encontrado");
                }
            }
        }

        int doacoesConcluidas = doacaoDAO.contarDoacoesConcluidas(doadorId, conn);

        List<Conquista> conquistas = conquistaDAO.listar(conn);

        for (Conquista conquista : conquistas) {
            if (doacoesConcluidas >= conquista.getRequisitoDoacoes()) {
                boolean jaDesbloqueou = desbloqueioDAO.temDesbloqueio(doadorId, conquista.getId(), conn);

                if (!jaDesbloqueou) {
                    Doador doador = new Doador(doadorId, "", "", null, null, null, null, 0, null, null);

                    ConquistaDesbloqueada novoDesbloqueio = new ConquistaDesbloqueada(doador, conquista);

                    desbloqueioDAO.inserir(novoDesbloqueio, conn);
                }
            }
        }
    }
}
