package br.vianna.hemominas.dao.impl;

import br.vianna.hemominas.dao.IGenericsDAO;
import br.vianna.hemominas.model.Conquista;
import br.vianna.hemominas.model.ConquistaDesbloqueada;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.util.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ConquistaDesbloqueadaDAO implements IGenericsDAO<ConquistaDesbloqueada> {

    @Override
    public void inserir(ConquistaDesbloqueada desbloqueio) throws SQLException {
        String sql = "INSERT INTO conquista_desbloqueada (doador_id, conquista_id, data_desbloqueio) " +
                     "VALUES (?, ?, CURRENT_TIMESTAMP)";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, desbloqueio.getDoador().getId());
            stmt.setInt(2, desbloqueio.getConquista().getId());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    desbloqueio.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public ConquistaDesbloqueada buscarPorId(int id) throws SQLException {
        String sql = "SELECT cd.id, cd.doador_id, cd.conquista_id, cd.data_desbloqueio, " +
                     "d.nome as doador_nome, d.cpf as doador_cpf, " +
                     "c.id as conquista_id_check, c.nome as conquista_nome, c.descricao, " +
                     "c.requisito_doacoes, c.tipo_icone " +
                     "FROM conquista_desbloqueada cd " +
                     "JOIN doador d ON cd.doador_id = d.id " +
                     "JOIN conquista c ON cd.conquista_id = c.id " +
                     "WHERE cd.id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirDesbloqueio(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<ConquistaDesbloqueada> listar() throws SQLException {
        String sql = "SELECT cd.id, cd.doador_id, cd.conquista_id, cd.data_desbloqueio, " +
                     "d.nome as doador_nome, d.cpf as doador_cpf, " +
                     "c.nome as conquista_nome, c.descricao, c.requisito_doacoes, c.tipo_icone " +
                     "FROM conquista_desbloqueada cd " +
                     "JOIN doador d ON cd.doador_id = d.id " +
                     "JOIN conquista c ON cd.conquista_id = c.id " +
                     "ORDER BY cd.data_desbloqueio DESC";

        List<ConquistaDesbloqueada> desbloqueios = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                desbloqueios.add(construirDesbloqueio(rs));
            }
        }
        return desbloqueios;
    }

    @Override
    public void atualizar(ConquistaDesbloqueada desbloqueio) throws SQLException {
        throw new UnsupportedOperationException(
            "Não é permitido atualizar registros de conquistas desbloqueadas. " +
            "Desbloqueios representam histórico imutável do sistema."
        );
    }

    @Override
    public void apagar(int id) throws SQLException {
        throw new UnsupportedOperationException(
            "Não é permitido deletar registros de conquistas desbloqueadas. " +
            "Desbloqueios representam histórico imutável do sistema."
        );
    }

    /**
     * @param doadorId 
     * @return 
     * @throws SQLException
     */
    public List<ConquistaDesbloqueada> listarPorDoador(int doadorId) throws SQLException {
        String sql = "SELECT cd.id, cd.doador_id, cd.conquista_id, cd.data_desbloqueio, " +
                     "d.nome as doador_nome, d.cpf as doador_cpf, " +
                     "c.nome as conquista_nome, c.descricao, c.requisito_doacoes, c.tipo_icone " +
                     "FROM conquista_desbloqueada cd " +
                     "JOIN doador d ON cd.doador_id = d.id " +
                     "JOIN conquista c ON cd.conquista_id = c.id " +
                     "WHERE cd.doador_id = ? " +
                     "ORDER BY cd.data_desbloqueio DESC";

        List<ConquistaDesbloqueada> desbloqueios = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doadorId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    desbloqueios.add(construirDesbloqueio(rs));
                }
            }
        }
        return desbloqueios;
    }

    /**
     * @param conquistaId 
     * @return 
     * @throws SQLException 
     */
    public List<ConquistaDesbloqueada> listarPorConquista(int conquistaId) throws SQLException {
        String sql = "SELECT cd.id, cd.doador_id, cd.conquista_id, cd.data_desbloqueio, " +
                     "d.nome as doador_nome, d.cpf as doador_cpf, " +
                     "c.nome as conquista_nome, c.descricao, c.requisito_doacoes, c.tipo_icone " +
                     "FROM conquista_desbloqueada cd " +
                     "JOIN doador d ON cd.doador_id = d.id " +
                     "JOIN conquista c ON cd.conquista_id = c.id " +
                     "WHERE cd.conquista_id = ? " +
                     "ORDER BY cd.data_desbloqueio DESC";

        List<ConquistaDesbloqueada> desbloqueios = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, conquistaId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    desbloqueios.add(construirDesbloqueio(rs));
                }
            }
        }
        return desbloqueios;
    }

    /**
     * @param doadorId 
     * @param conquistaId 
     * @return 
     * @throws SQLException 
     */
    public boolean temDesbloqueio(int doadorId, int conquistaId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM conquista_desbloqueada " +
                     "WHERE doador_id = ? AND conquista_id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doadorId);
            stmt.setInt(2, conquistaId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    /**
     * @param doadorId 
     * @param conquistaId 
     * @param conn 
     * @return 
     * @throws SQLException 
     */
    public boolean temDesbloqueio(int doadorId, int conquistaId, Connection conn) throws SQLException {
        String sql = "SELECT COUNT(*) FROM conquista_desbloqueada " +
                     "WHERE doador_id = ? AND conquista_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, doadorId);
            stmt.setInt(2, conquistaId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    /** 
     * @param desbloqueio 
     * @param conn 
     * @throws SQLException
     */
    public void inserir(ConquistaDesbloqueada desbloqueio, Connection conn) throws SQLException {
        String sql = "INSERT INTO conquista_desbloqueada (doador_id, conquista_id, data_desbloqueio) " +
                     "VALUES (?, ?, CURRENT_TIMESTAMP)";

        try (PreparedStatement stmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, desbloqueio.getDoador().getId());
            stmt.setInt(2, desbloqueio.getConquista().getId());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    desbloqueio.setId(rs.getInt(1));
                }
            }
        }
    }

    /**
     * @param rs 
     * @return 
     * @throws SQLException 
     */
    private ConquistaDesbloqueada construirDesbloqueio(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int doadorId = rs.getInt("doador_id");
        String doadorNome = rs.getString("doador_nome");
        String doadorCpf = rs.getString("doador_cpf");

        int conquistaId = rs.getInt("conquista_id");
        String conquistaNome = rs.getString("conquista_nome");
        int requisitoDoacoes = rs.getInt("requisito_doacoes");
        String tipoIcone = rs.getString("tipo_icone");
        String conquistaDescricao = rs.getString("descricao");

        LocalDateTime dataDesbloqueio = null;
        if (rs.getTimestamp("data_desbloqueio") != null) {
            dataDesbloqueio = rs.getTimestamp("data_desbloqueio").toLocalDateTime();
        }

        Doador doador = new Doador(doadorId, doadorNome, doadorCpf, null, null, null,
                                   null, 0, null, null);

        Conquista conquista = new Conquista(conquistaId, conquistaNome, conquistaDescricao, 
                                            requisitoDoacoes, tipoIcone);

        return new ConquistaDesbloqueada(id, doador, conquista, dataDesbloqueio);
    }
}
