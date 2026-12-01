package br.vianna.hemominas.dao.impl;

import br.vianna.hemominas.dao.IGenericsDAO;
import br.vianna.hemominas.model.Unidade;
import br.vianna.hemominas.util.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class UnidadeDAO implements IGenericsDAO<Unidade> {

    @Override
    public void inserir(Unidade unidade) throws SQLException {
        String sql = "INSERT INTO unidade (nome, endereco) VALUES (?, ?)";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, unidade.getNome());
            stmt.setString(2, unidade.getEndereco());

            stmt.execute();
        }
    }

    @Override
    public Unidade buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, endereco FROM unidade WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirUnidade(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Unidade> listar() throws SQLException {
        String sql = "SELECT id, nome, endereco FROM unidade";
        List<Unidade> unidades = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                unidades.add(construirUnidade(rs));
            }
        }
        return unidades;
    }

    @Override
    public void atualizar(Unidade unidade) throws SQLException {
        String sql = "UPDATE unidade SET nome = ?, endereco = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, unidade.getNome());
            stmt.setString(2, unidade.getEndereco());
            stmt.setInt(3, unidade.getId());

            stmt.execute();
        }
    }

    @Override
    public void apagar(int id) throws SQLException {
        String sql = "DELETE FROM unidade WHERE id = ?";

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
    private Unidade construirUnidade(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        String endereco = rs.getString("endereco");

        return new Unidade(id, nome, endereco);
    }
}
