package br.vianna.hemominas.dao.impl;

import br.vianna.hemominas.dao.IGenericsDAO;
import br.vianna.hemominas.model.Conquista;
import br.vianna.hemominas.util.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



public class ConquistaDAO implements IGenericsDAO<Conquista> {

    @Override
    public void inserir(Conquista conquista) throws SQLException {
        String sql = "INSERT INTO conquista (nome, descricao, requisito_doacoes, tipo_icone) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, conquista.getNome());
            stmt.setString(2, conquista.getDescricao());
            stmt.setInt(3, conquista.getRequisitoDoacoes());
            stmt.setString(4, conquista.getTipoIcone());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    conquista.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Conquista buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, descricao, requisito_doacoes, tipo_icone " +
                     "FROM conquista " +
                     "WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirConquista(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Conquista> listar() throws SQLException {
        String sql = "SELECT id, nome, descricao, requisito_doacoes, tipo_icone " +
                     "FROM conquista " +
                     "ORDER BY requisito_doacoes ASC";

        List<Conquista> conquistas = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                conquistas.add(construirConquista(rs));
            }
        }
        return conquistas;
    }

    @Override
    public void atualizar(Conquista conquista) throws SQLException {
        String sql = "UPDATE conquista " +
                     "SET nome = ?, descricao = ?, requisito_doacoes = ?, tipo_icone = ? " +
                     "WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, conquista.getNome());
            stmt.setString(2, conquista.getDescricao());
            stmt.setInt(3, conquista.getRequisitoDoacoes());
            stmt.setString(4, conquista.getTipoIcone());
            stmt.setInt(5, conquista.getId());

            stmt.executeUpdate();
        }
    }

    @Override
    public void apagar(int id) throws SQLException {
        String sql = "DELETE FROM conquista WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    /**
     * @param nome
     * @return 
     * @throws SQLException 
     */
    public Conquista buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT id, nome, descricao, requisito_doacoes, tipo_icone " +
                     "FROM conquista " +
                     "WHERE nome = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirConquista(rs);
                }
            }
        }
        return null;
    }

    /** 
     * @param conn
     * @return 
     * @throws SQLException 
     */
    public List<Conquista> listar(Connection conn) throws SQLException {
        String sql = "SELECT id, nome, descricao, requisito_doacoes, tipo_icone " +
                     "FROM conquista " +
                     "ORDER BY requisito_doacoes ASC";

        List<Conquista> conquistas = new ArrayList<>();

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                conquistas.add(construirConquista(rs));
            }
        }
        return conquistas;
    }

    /**
     * @param rs 
     * @return 
     * @throws SQLException 
     */
    private Conquista construirConquista(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        String descricao = rs.getString("descricao");
        int requisitoDoacoes = rs.getInt("requisito_doacoes");
        String tipoIcone = rs.getString("tipo_icone");

        return new Conquista(id, nome, descricao, requisitoDoacoes, tipoIcone);
    }
}
