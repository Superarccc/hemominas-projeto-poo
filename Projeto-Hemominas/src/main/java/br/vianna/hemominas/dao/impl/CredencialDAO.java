package br.vianna.hemominas.dao.impl;

import br.vianna.hemominas.dao.IGenericsDAO;
import br.vianna.hemominas.model.Credencial;
import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.util.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class CredencialDAO implements IGenericsDAO<Credencial> {

    @Override
    public void inserir(Credencial credencial) throws SQLException {
        Connection conn = ConnectionFactory.obterConexao();
        try {
            inserir(credencial, conn);
        } finally {
            conn.close();
        }
    }

    /**
     * @param credencial
     * @param conn 
     * @throws SQLException 
     */
    public void inserir(Credencial credencial, Connection conn) throws SQLException {
        String sql = "INSERT INTO credencial (login, senha_hash, tipo_perfil, doador_id, funcionario_id, ativo) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, credencial.getLogin());
            stmt.setString(2, credencial.getSenhaHash());
            stmt.setString(3, credencial.getTipoPerfil().toString());

            if (credencial.getDoadorId() != null) {
                stmt.setInt(4, credencial.getDoadorId());
            } else {
                stmt.setNull(4, java.sql.Types.INTEGER);
            }

            if (credencial.getFuncionarioId() != null) {
                stmt.setInt(5, credencial.getFuncionarioId());
            } else {
                stmt.setNull(5, java.sql.Types.INTEGER);
            }

            stmt.setBoolean(6, credencial.isAtivo());

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    credencial.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Credencial buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, login, senha_hash, tipo_perfil, doador_id, funcionario_id, ativo, data_criacao " +
                     "FROM credencial WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirCredencial(rs);
                }
            }
        }
        return null;
    }

    /**
     * @param login 
     * @return 
     * @throws SQLException 
     */
    public Credencial buscarPorLogin(String login) throws SQLException {
        String sql = "SELECT id, login, senha_hash, tipo_perfil, doador_id, funcionario_id, ativo, data_criacao " +
                     "FROM credencial WHERE login = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirCredencial(rs);
                }
            }
        }
        return null;
    }

    /**
     * @param doadorId 
     * @return
     * @throws SQLException 
     */
    public Credencial buscarPorDoadorId(int doadorId) throws SQLException {
        String sql = "SELECT id, login, senha_hash, tipo_perfil, doador_id, funcionario_id, ativo, data_criacao " +
                     "FROM credencial WHERE doador_id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doadorId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirCredencial(rs);
                }
            }
        }
        return null;
    }

    /**
     * @param funcionarioId 
     * @return 
     * @throws SQLException 
     */
    public Credencial buscarPorFuncionarioId(int funcionarioId) throws SQLException {
        String sql = "SELECT id, login, senha_hash, tipo_perfil, doador_id, funcionario_id, ativo, data_criacao " +
                     "FROM credencial WHERE funcionario_id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, funcionarioId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirCredencial(rs);
                }
            }
        }
        return null;
    }

    /**
     * @param login 
     * @return 
     * @throws SQLException 
     */
    public boolean existeLogin(String login) throws SQLException {
        String sql = "SELECT COUNT(*) FROM credencial WHERE login = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    @Override
    public List<Credencial> listar() throws SQLException {
        String sql = "SELECT id, login, senha_hash, tipo_perfil, doador_id, funcionario_id, ativo, data_criacao " +
                     "FROM credencial ORDER BY login";

        List<Credencial> credenciais = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                credenciais.add(construirCredencial(rs));
            }
        }
        return credenciais;
    }

    @Override
    public void atualizar(Credencial credencial) throws SQLException {
        String sql = "UPDATE credencial SET login = ?, tipo_perfil = ?, doador_id = ?, funcionario_id = ?, ativo = ? " +
                     "WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, credencial.getLogin());
            stmt.setString(2, credencial.getTipoPerfil().toString());

            if (credencial.getDoadorId() != null) {
                stmt.setInt(3, credencial.getDoadorId());
            } else {
                stmt.setNull(3, java.sql.Types.INTEGER);
            }

            if (credencial.getFuncionarioId() != null) {
                stmt.setInt(4, credencial.getFuncionarioId());
            } else {
                stmt.setNull(4, java.sql.Types.INTEGER);
            }

            stmt.setBoolean(5, credencial.isAtivo());
            stmt.setInt(6, credencial.getId());

            stmt.execute();
        }
    }

    /**
     * @param credencialId 
     * @param novoSenhaHash 
     * @throws SQLException 
     */
    public void atualizarSenha(int credencialId, String novoSenhaHash) throws SQLException {
        String sql = "UPDATE credencial SET senha_hash = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoSenhaHash);
            stmt.setInt(2, credencialId);

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas == 0) {
                throw new SQLException("Nenhuma credencial foi atualizada (ID não encontrado: " + credencialId + ")");
            }
        }
    }

    /**
     * @param credencialId 
     * @throws SQLException 
     */
    public void ativar(int credencialId) throws SQLException {
        atualizarStatus(credencialId, true);
    }

    /**
     * @param credencialId 
     * @throws SQLException 
     */
    public void desativar(int credencialId) throws SQLException {
        atualizarStatus(credencialId, false);
    }

    /**
     * @param credencialId 
     * @param ativo 
     * @throws SQLException 
     */
    private void atualizarStatus(int credencialId, boolean ativo) throws SQLException {
        String sql = "UPDATE credencial SET ativo = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, ativo);
            stmt.setInt(2, credencialId);

            stmt.execute();
        }
    }

    @Override
    public void apagar(int id) throws SQLException {
        String sql = "DELETE FROM credencial WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.execute();
        }
    }

    /**
     * @param rs 
     * @return 
     * @throws SQLException 
     */
    private Credencial construirCredencial(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String login = rs.getString("login");
        String senhaHash = rs.getString("senha_hash");
        TipoPerfil tipoPerfil = TipoPerfil.valueOf(rs.getString("tipo_perfil"));

        Integer doadorId = rs.getInt("doador_id");
        if (rs.wasNull()) {
            doadorId = null;
        }

        Integer funcionarioId = rs.getInt("funcionario_id");
        if (rs.wasNull()) {
            funcionarioId = null;
        }

        boolean ativo = rs.getBoolean("ativo");
        LocalDateTime dataCriacao = rs.getTimestamp("data_criacao").toLocalDateTime();

        return new Credencial(id, login, senhaHash, tipoPerfil, doadorId, funcionarioId, ativo, dataCriacao);
    }
}
