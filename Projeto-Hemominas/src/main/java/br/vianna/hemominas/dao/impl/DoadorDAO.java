package br.vianna.hemominas.dao.impl;

import br.vianna.hemominas.dao.IGenericsDAO;
import br.vianna.hemominas.model.domain.FatorRh;
import br.vianna.hemominas.model.domain.SexoBiologico;
import br.vianna.hemominas.model.domain.TipoSanguineo;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.util.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class DoadorDAO implements IGenericsDAO<Doador> {

    @Override
    public void inserir(Doador doador) throws SQLException {
        Connection conn = ConnectionFactory.obterConexao();
        try {
            inserir(doador, conn);
        } finally {
            conn.close();
        }
    }

    /**
     * @param doador 
     * @param conn 
     * @throws SQLException 
     */
    public void inserir(Doador doador, Connection conn) throws SQLException {
    
        String sql = "INSERT INTO doador (nome, cpf, telefone, email, data_nascimento, " +
                     "peso, tipo_sanguineo, fator_rh, sexo_biologico, codigo_convite, indicado_por) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

         
            stmt.setString(1, doador.getNome());
            stmt.setString(2, doador.getCpf());
            stmt.setString(3, doador.getTelefone());
            stmt.setString(4, doador.getEmail());
            stmt.setDate(5, java.sql.Date.valueOf(doador.getDataNascimento()));

            
            stmt.setDouble(6, doador.getPeso());
            stmt.setString(7, doador.getTipoSanguineo().toString());
            stmt.setString(8, doador.getFatorRh().toString());
            stmt.setString(9, doador.getSexoBiologico().toString());
            stmt.setString(10, doador.getCodigoConvite());

            if (doador.getIndicadoPor() != null) {
                stmt.setInt(11, doador.getIndicadoPor().getId());
            } else {
                stmt.setNull(11, java.sql.Types.INTEGER);
            }

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    doador.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Doador buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, email, data_nascimento, " +
                     "peso, tipo_sanguineo, fator_rh, sexo_biologico, " +
                     "codigo_convite, indicado_por " +
                     "FROM doador " +
                     "WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirDoador(rs, false);
                }
            }
        }
        return null;
    }

    /**
     * @param id 
     * @return 
     * @throws SQLException 
     */
    public Doador buscarComIndicador(int id) throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, email, data_nascimento, " +
                     "peso, tipo_sanguineo, fator_rh, sexo_biologico, " +
                     "codigo_convite, indicado_por " +
                     "FROM doador " +
                     "WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirDoador(rs, true);
                }
            }
        }
        return null;
    }

    /**
     * @param doadorIndicadorId 
     * @return 
     * @throws SQLException 
     */
    public List<Doador> buscarIndicadosPor(int doadorIndicadorId) throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, email, data_nascimento, " +
                     "peso, tipo_sanguineo, fator_rh, sexo_biologico, " +
                     "codigo_convite, indicado_por, data_criacao " +
                     "FROM doador " +
                     "WHERE indicado_por = ? " +
                     "ORDER BY data_criacao DESC";
        List<Doador> indicados = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doadorIndicadorId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    indicados.add(construirDoador(rs, false));
                }
            }
        }
        return indicados;
    }

    @Override
    public List<Doador> listar() throws SQLException {
        String sql = "SELECT id, nome, cpf, telefone, email, data_nascimento, " +
                     "peso, tipo_sanguineo, fator_rh, sexo_biologico, " +
                     "codigo_convite, indicado_por " +
                     "FROM doador";
        List<Doador> doadores = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                doadores.add(construirDoador(rs, false));
            }
        }
        return doadores;
    }

    @Override
    public void atualizar(Doador doador) throws SQLException {
        String sql = "UPDATE doador SET nome = ?, cpf = ?, telefone = ?, email = ?, " +
                     "data_nascimento = ?, peso = ?, tipo_sanguineo = ?, fator_rh = ?, " +
                     "sexo_biologico = ?, codigo_convite = ?, indicado_por = ? " +
                     "WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, doador.getNome());
            stmt.setString(2, doador.getCpf());
            stmt.setString(3, doador.getTelefone());
            stmt.setString(4, doador.getEmail());
            stmt.setDate(5, java.sql.Date.valueOf(doador.getDataNascimento()));
            stmt.setDouble(6, doador.getPeso());
            stmt.setString(7, doador.getTipoSanguineo().toString());
            stmt.setString(8, doador.getFatorRh().toString());
            stmt.setString(9, doador.getSexoBiologico().toString());
            stmt.setString(10, doador.getCodigoConvite());

            if (doador.getIndicadoPor() != null) {
                stmt.setInt(11, doador.getIndicadoPor().getId());
            } else {
                stmt.setNull(11, java.sql.Types.INTEGER);
            }

            stmt.setInt(12, doador.getId());
            stmt.execute();
        }
    }

    @Override
    public void apagar(int id) throws SQLException {
        
        String sqlVerifica = "SELECT COUNT(*) FROM doacao WHERE doador_id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmtVerifica = conn.prepareStatement(sqlVerifica)) {

            stmtVerifica.setInt(1, id);

            try (ResultSet rs = stmtVerifica.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    throw new SQLException("Não é possível apagar doador com histórico de doações");
                }
            }

            
            String sqlDelete = "DELETE FROM doador WHERE id = ?";

            try (PreparedStatement stmtDelete = conn.prepareStatement(sqlDelete)) {
                stmtDelete.setInt(1, id);
                stmtDelete.execute();
            }
        }
    }

    /**
     * @param rs
     * @param carregarIndicador 
     * @return 
     * @throws SQLException 
     */
    private Doador construirDoador(ResultSet rs, boolean carregarIndicador) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        String cpf = rs.getString("cpf");
        String telefone = rs.getString("telefone");
        String email = rs.getString("email");
        LocalDate dataNascimento = rs.getDate("data_nascimento").toLocalDate();
        double peso = rs.getDouble("peso");
        TipoSanguineo tipoSanguineo = TipoSanguineo.valueOf(rs.getString("tipo_sanguineo"));
        FatorRh fatorRh = FatorRh.valueOf(rs.getString("fator_rh"));
        SexoBiologico sexoBiologico = SexoBiologico.valueOf(rs.getString("sexo_biologico"));
        String codigoConvite = rs.getString("codigo_convite");

       
        LocalDate dataCriacao = null;
        try {
            java.sql.Timestamp tsDataCriacao = rs.getTimestamp("data_criacao");
            if (tsDataCriacao != null) {
                dataCriacao = tsDataCriacao.toLocalDateTime().toLocalDate();
            }
        } catch (SQLException e) {
            
        }

        Doador indicadoPor = null;
        if (carregarIndicador) {
            int indicadoPorId = rs.getInt("indicado_por");
            if (!rs.wasNull()) {
                
                try {
                    Doador indicador = buscarPorId(indicadoPorId);
                    indicadoPor = indicador;
                } catch (SQLException e) {
                
                }
            }
        }

        Doador doador = new Doador(id, nome, cpf, telefone, email, dataNascimento,
                         sexoBiologico, peso, tipoSanguineo, fatorRh,
                         codigoConvite, indicadoPor);
        doador.setDataCadastro(dataCriacao);
        return doador;
    }
}
