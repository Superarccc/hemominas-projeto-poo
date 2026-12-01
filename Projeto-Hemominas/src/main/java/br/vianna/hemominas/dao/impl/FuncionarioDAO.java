package br.vianna.hemominas.dao.impl;

import br.vianna.hemominas.dao.IGenericsDAO;
import br.vianna.hemominas.model.user.Funcionario;
import br.vianna.hemominas.util.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class FuncionarioDAO implements IGenericsDAO<Funcionario> {

    @Override
    public void inserir(Funcionario funcionario) throws SQLException {
        Connection conn = ConnectionFactory.obterConexao();
        try {
            inserir(funcionario, conn);
        } finally {
            conn.close();
        }
    }

    /**
     * @param funcionario 
     * @param conn 
     * @throws SQLException 
     */
    public void inserir(Funcionario funcionario, Connection conn) throws SQLException {
    
        String sql = "INSERT INTO funcionario (nome, cpf, telefone, email, data_nascimento, especialidade) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

        
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCpf());
            stmt.setString(3, funcionario.getTelefone());
            stmt.setString(4, funcionario.getEmail());
            stmt.setDate(5, java.sql.Date.valueOf(funcionario.getDataNascimento()));

          
            stmt.setString(6, funcionario.getEspecialidade());

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    funcionario.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Funcionario buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, email, data_nascimento, especialidade " +
                     "FROM funcionario " +
                     "WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirFuncionario(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Funcionario> listar() throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, email, data_nascimento, especialidade " +
                     "FROM funcionario";
        List<Funcionario> funcionarios = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                funcionarios.add(construirFuncionario(rs));
            }
        }
        return funcionarios;
    }

    @Override
    public void atualizar(Funcionario funcionario) throws SQLException {
        String sql = "UPDATE funcionario SET nome = ?, cpf = ?, telefone = ?, email = ?, " +
                     "data_nascimento = ?, especialidade = ? " +
                     "WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCpf());
            stmt.setString(3, funcionario.getTelefone());
            stmt.setString(4, funcionario.getEmail());
            stmt.setDate(5, java.sql.Date.valueOf(funcionario.getDataNascimento()));
            stmt.setString(6, funcionario.getEspecialidade());
            stmt.setInt(7, funcionario.getId());

            stmt.execute();
        }
    }

    @Override
    public void apagar(int id) throws SQLException {
     
        String sqlVerifica = "SELECT COUNT(*) FROM doacao WHERE funcionario_id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmtVerifica = conn.prepareStatement(sqlVerifica)) {

            stmtVerifica.setInt(1, id);

            try (ResultSet rs = stmtVerifica.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    throw new SQLException("Não é possível apagar funcionário com histórico de doações");
                }
            }

           
            String sqlDelete = "DELETE FROM funcionario WHERE id = ?";

            try (PreparedStatement stmtDelete = conn.prepareStatement(sqlDelete)) {
                stmtDelete.setInt(1, id);
                stmtDelete.execute();
            }
        }
    }

    /**
     * @param rs 
     * @return 
     * @throws SQLException 
     */
    private Funcionario construirFuncionario(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        String cpf = rs.getString("cpf");
        String telefone = rs.getString("telefone");
        String email = rs.getString("email");
        LocalDate dataNascimento = rs.getDate("data_nascimento").toLocalDate();
        String especialidade = rs.getString("especialidade");

        return new Funcionario(id, nome, cpf, telefone, email, dataNascimento, especialidade);
    }
}
