package br.vianna.hemominas.dao.impl;

import br.vianna.hemominas.dao.IGenericsDAO;
import br.vianna.hemominas.model.Doacao;
import br.vianna.hemominas.model.Unidade;
import br.vianna.hemominas.model.domain.StatusDoacao;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.model.user.Funcionario;
import br.vianna.hemominas.util.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class DoacaoDAO implements IGenericsDAO<Doacao> {

    @Override
    public void inserir(Doacao doacao) throws SQLException {
        String sql = "INSERT INTO doacao (doador_id, data_agendamento, data_efetiva, status, " +
                     "funcionario_id, unidade_id, identificador_bolsa) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doacao.getDoador().getId());
            stmt.setDate(2, java.sql.Date.valueOf(doacao.getDataAgendamento()));

            if (doacao.getDataEfetiva() != null) {
                stmt.setTimestamp(3, java.sql.Timestamp.valueOf(doacao.getDataEfetiva()));
            } else {
                stmt.setNull(3, java.sql.Types.TIMESTAMP);
            }

            stmt.setString(4, doacao.getStatus().toString());

            if (doacao.getFuncionario() != null) {
                stmt.setInt(5, doacao.getFuncionario().getId());
            } else {
                stmt.setNull(5, java.sql.Types.INTEGER);
            }

            if (doacao.getUnidade() != null) {
                stmt.setInt(6, doacao.getUnidade().getId());
            } else {
                stmt.setNull(6, java.sql.Types.INTEGER);
            }

            stmt.setString(7, doacao.getIdentificadorBolsa());

            stmt.execute();
        }
    }

    @Override
    public Doacao buscarPorId(int id) throws SQLException {
        String sql = "SELECT d.id, d.doador_id, d.data_agendamento, d.data_efetiva, d.status, " +
                     "d.funcionario_id, d.unidade_id, d.identificador_bolsa, " +
                     "do.nome as doador_nome, do.cpf as doador_cpf, do.telefone as doador_telefone, " +
                     "do.email as doador_email, do.data_nascimento as doador_data_nascimento, " +
                     "do.peso, do.tipo_sanguineo, do.fator_rh, do.sexo_biologico, " +
                     "do.codigo_convite, " +
                     "f.nome as func_nome, f.cpf as func_cpf, f.telefone as func_telefone, " +
                     "f.email as func_email, f.data_nascimento as func_data_nascimento, " +
                     "f.especialidade, " +
                     "u.nome as unidade_nome, u.endereco as unidade_endereco " +
                     "FROM doacao d " +
                     "JOIN doador do ON d.doador_id = do.id " +
                     "LEFT JOIN funcionario f ON d.funcionario_id = f.id " +
                     "LEFT JOIN unidade u ON d.unidade_id = u.id " +
                     "WHERE d.id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirDoacao(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Doacao> listar() throws SQLException {
        String sql = "SELECT d.id, d.doador_id, d.data_agendamento, d.data_efetiva, d.status, " +
                     "d.funcionario_id, d.unidade_id, d.identificador_bolsa, " +
                     "do.nome as doador_nome, do.cpf as doador_cpf, do.telefone as doador_telefone, " +
                     "do.email as doador_email, do.data_nascimento as doador_data_nascimento, " +
                     "do.peso, do.tipo_sanguineo, do.fator_rh, do.sexo_biologico, " +
                     "do.codigo_convite, " +
                     "f.nome as func_nome, f.cpf as func_cpf, f.telefone as func_telefone, " +
                     "f.email as func_email, f.data_nascimento as func_data_nascimento, " +
                     "f.especialidade, " +
                     "u.nome as unidade_nome, u.endereco as unidade_endereco " +
                     "FROM doacao d " +
                     "JOIN doador do ON d.doador_id = do.id " +
                     "LEFT JOIN funcionario f ON d.funcionario_id = f.id " +
                     "LEFT JOIN unidade u ON d.unidade_id = u.id";
        List<Doacao> doacoes = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                doacoes.add(construirDoacao(rs));
            }
        }
        return doacoes;
    }

    @Override
    public void atualizar(Doacao doacao) throws SQLException {
        String sql = "UPDATE doacao SET doador_id = ?, data_agendamento = ?, data_efetiva = ?, " +
                     "status = ?, funcionario_id = ?, unidade_id = ?, identificador_bolsa = ? " +
                     "WHERE id = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doacao.getDoador().getId());
            stmt.setDate(2, java.sql.Date.valueOf(doacao.getDataAgendamento()));

            if (doacao.getDataEfetiva() != null) {
                stmt.setTimestamp(3, java.sql.Timestamp.valueOf(doacao.getDataEfetiva()));
            } else {
                stmt.setNull(3, java.sql.Types.TIMESTAMP);
            }

            stmt.setString(4, doacao.getStatus().toString());

            if (doacao.getFuncionario() != null) {
                stmt.setInt(5, doacao.getFuncionario().getId());
            } else {
                stmt.setNull(5, java.sql.Types.INTEGER);
            }

            if (doacao.getUnidade() != null) {
                stmt.setInt(6, doacao.getUnidade().getId());
            } else {
                stmt.setNull(6, java.sql.Types.INTEGER);
            }

            stmt.setString(7, doacao.getIdentificadorBolsa());
            stmt.setInt(8, doacao.getId());

            stmt.execute();
        }
    }

    @Override
    public void apagar(int id) throws SQLException {
        throw new SQLException("A exclusão física de doações não é permitida. " +
                            "Use o método cancelar() para alterar o status para CANCELADA.");
    }

    /**
     * @param id 
     * @throws SQLException 
     */
    public void cancelar(int id) throws SQLException {
        String sql = "UPDATE doacao SET status = 'CANCELADA' WHERE id = ? AND status != 'CANCELADA'";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.execute();
        }
    }

    /**
     * @param id 
     * @param conn 
     * @return 
     * @throws SQLException 
     */
    public Doacao buscarPorId(int id, Connection conn) throws SQLException {
        String sql = "SELECT d.id, d.doador_id, d.data_agendamento, d.data_efetiva, d.status, " +
                     "d.funcionario_id, d.unidade_id, d.identificador_bolsa, " +
                     "do.nome as doador_nome, do.cpf as doador_cpf, do.telefone as doador_telefone, " +
                     "do.email as doador_email, do.data_nascimento as doador_data_nascimento, " +
                     "do.peso, do.tipo_sanguineo, do.fator_rh, do.sexo_biologico, " +
                     "do.codigo_convite, " +
                     "f.nome as func_nome, f.cpf as func_cpf, f.telefone as func_telefone, " +
                     "f.email as func_email, f.data_nascimento as func_data_nascimento, " +
                     "f.especialidade, " +
                     "u.nome as unidade_nome, u.endereco as unidade_endereco " +
                     "FROM doacao d " +
                     "JOIN doador do ON d.doador_id = do.id " +
                     "LEFT JOIN funcionario f ON d.funcionario_id = f.id " +
                     "LEFT JOIN unidade u ON d.unidade_id = u.id " +
                     "WHERE d.id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construirDoacao(rs);
                }
            }
        }
        return null;
    }

    /**
     * @param doacao 
     * @param conn 
     * @throws SQLException 
     */
    public void atualizar(Doacao doacao, Connection conn) throws SQLException {
        String sql = "UPDATE doacao SET doador_id = ?, data_agendamento = ?, data_efetiva = ?, " +
                     "status = ?, funcionario_id = ?, unidade_id = ?, identificador_bolsa = ? " +
                     "WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doacao.getDoador().getId());
            stmt.setDate(2, java.sql.Date.valueOf(doacao.getDataAgendamento()));

            if (doacao.getDataEfetiva() != null) {
                stmt.setTimestamp(3, java.sql.Timestamp.valueOf(doacao.getDataEfetiva()));
            } else {
                stmt.setNull(3, java.sql.Types.TIMESTAMP);
            }

            stmt.setString(4, doacao.getStatus().toString());

            if (doacao.getFuncionario() != null) {
                stmt.setInt(5, doacao.getFuncionario().getId());
            } else {
                stmt.setNull(5, java.sql.Types.INTEGER);
            }

            if (doacao.getUnidade() != null) {
                stmt.setInt(6, doacao.getUnidade().getId());
            } else {
                stmt.setNull(6, java.sql.Types.INTEGER);
            }

            stmt.setString(7, doacao.getIdentificadorBolsa());
            stmt.setInt(8, doacao.getId());

            stmt.execute();
        }
    }

    /**
     * @param doadorId 
     * @param conn 
     * @return 
     * @throws SQLException 
     */
    public int contarDoacoesConcluidas(int doadorId, Connection conn) throws SQLException {
        String sql = "SELECT COUNT(*) FROM doacao WHERE doador_id = ? AND status = 'CONCLUIDA'";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, doadorId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    /**
     * @param doacaoId 
     * @param novoStatus 
     * @param dataEfetiva 
     * @param conn
     * @throws SQLException 
     */
    public void atualizarStatusEData(int doacaoId, StatusDoacao novoStatus, 
                                     LocalDateTime dataEfetiva, Connection conn) 
        throws SQLException {
        String sql = "UPDATE doacao SET status = ?, data_efetiva = ? WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, novoStatus.toString());
            stmt.setTimestamp(2, java.sql.Timestamp.valueOf(dataEfetiva));
            stmt.setInt(3, doacaoId);
            stmt.execute();
        }
    }

    /**
     * @param id 
     * @param conn 
     * @return 
     * @throws SQLException 
     */
    public Doacao buscarPorIdComBloqueio(int id, Connection conn) throws SQLException {
   
        String sqlLock = "SELECT id FROM doacao WHERE id = ? FOR UPDATE";
        try (PreparedStatement stmtLock = conn.prepareStatement(sqlLock)) {
            stmtLock.setInt(1, id);
            try (ResultSet rsLock = stmtLock.executeQuery()) {
                if (!rsLock.next()) {
                    return null; 
                }
            }
        }
        return buscarPorId(id, conn);
    }

    /**
     * @param doadorId 
     * @return
     * @throws SQLException
     */
    public LocalDate buscarDataUltimaDoacaoConcluida(int doadorId) throws SQLException {
        String sql = "SELECT MAX(data_agendamento) as ultima_data FROM doacao " +
                     "WHERE doador_id = ? AND status = 'CONCLUIDA'";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doadorId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    java.sql.Date sqlDate = rs.getDate("ultima_data");
                    if (sqlDate != null) {
                        return sqlDate.toLocalDate();
                    }
                }
            }
        }
        return null;
    }

    /**
     * @param doadorId 
     * @param ano
     * @return
     * @throws SQLException
     */
    public int contarDoacoesConcluidasNoAno(int doadorId, int ano) throws SQLException {
        String sql = "SELECT COUNT(*) FROM doacao " +
                     "WHERE doador_id = ? AND status = 'CONCLUIDA' " +
                     "AND YEAR(data_agendamento) = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doadorId);
            stmt.setInt(2, ano);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    /**
     * @param doadorId 
     * @return 
     * @throws SQLException
     */
    public List<Doacao> listarPorDoador(int doadorId) throws SQLException {
        String sql = "SELECT d.id, d.doador_id, d.data_agendamento, d.data_efetiva, d.status, " +
                     "d.funcionario_id, d.unidade_id, d.identificador_bolsa, " +
                     "do.nome as doador_nome, do.cpf as doador_cpf, do.telefone as doador_telefone, " +
                     "do.email as doador_email, do.data_nascimento as doador_data_nascimento, " +
                     "do.peso, do.tipo_sanguineo, do.fator_rh, do.sexo_biologico, " +
                     "do.codigo_convite, " +
                     "f.nome as func_nome, f.cpf as func_cpf, f.telefone as func_telefone, " +
                     "f.email as func_email, f.data_nascimento as func_data_nascimento, " +
                     "f.especialidade, " +
                     "u.nome as unidade_nome, u.endereco as unidade_endereco " +
                     "FROM doacao d " +
                     "JOIN doador do ON d.doador_id = do.id " +
                     "LEFT JOIN funcionario f ON d.funcionario_id = f.id " +
                     "LEFT JOIN unidade u ON d.unidade_id = u.id " +
                     "WHERE d.doador_id = ? " +
                     "ORDER BY d.data_agendamento DESC";
        
        List<Doacao> doacoes = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, doadorId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    doacoes.add(construirDoacao(rs));
                }
            }
        }
        return doacoes;
    }

    /**
     * @param rs 
     * @return
     * @throws SQLException 
     */
    private Doacao construirDoacao(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");

    
        int doadorId = rs.getInt("doador_id");
        String doadorNome = rs.getString("doador_nome");
        String doadorCpf = rs.getString("doador_cpf");
        String doadorTelefone = rs.getString("doador_telefone");
        String doadorEmail = rs.getString("doador_email");
        LocalDate doadorDataNascimento = rs.getDate("doador_data_nascimento").toLocalDate();
        double doadorPeso = rs.getDouble("peso");
        String tipoSanguineoStr = rs.getString("tipo_sanguineo");
        String fatorRhStr = rs.getString("fator_rh");
        String sexoBiologicoStr = rs.getString("sexo_biologico");
        String codigoConvite = rs.getString("codigo_convite");

        Doador doador = new Doador(
            doadorId, doadorNome, doadorCpf, doadorTelefone, doadorEmail, doadorDataNascimento,
            br.vianna.hemominas.model.domain.SexoBiologico.valueOf(sexoBiologicoStr),
            doadorPeso,
            br.vianna.hemominas.model.domain.TipoSanguineo.valueOf(tipoSanguineoStr),
            br.vianna.hemominas.model.domain.FatorRh.valueOf(fatorRhStr),
            codigoConvite,
            null 
        );

        Funcionario funcionario = null;
        int funcionarioId = rs.getInt("funcionario_id");
        if (!rs.wasNull()) {
            String funcNome = rs.getString("func_nome");
            String funcCpf = rs.getString("func_cpf");
            String funcTelefone = rs.getString("func_telefone");
            String funcEmail = rs.getString("func_email");
            LocalDate funcDataNascimento = rs.getDate("func_data_nascimento").toLocalDate();
            String especialidade = rs.getString("especialidade");

            funcionario = new Funcionario(
                funcionarioId, funcNome, funcCpf, funcTelefone, funcEmail, funcDataNascimento,
                especialidade
            );
        }

        Unidade unidade = null;
        int unidadeId = rs.getInt("unidade_id");
        if (!rs.wasNull()) {
            String unidadeNome = rs.getString("unidade_nome");
            String unidadeEndereco = rs.getString("unidade_endereco");

            unidade = new Unidade(unidadeId, unidadeNome, unidadeEndereco);
        }

     
        LocalDate dataAgendamento = rs.getDate("data_agendamento").toLocalDate();
        LocalDateTime dataEfetiva = null;
        if (rs.getTimestamp("data_efetiva") != null) {
            dataEfetiva = rs.getTimestamp("data_efetiva").toLocalDateTime();
        }

        StatusDoacao status = StatusDoacao.valueOf(rs.getString("status"));
        String identificadorBolsa = rs.getString("identificador_bolsa");

        Doacao doacao = new Doacao(
            id, doador, dataAgendamento, dataEfetiva, status, funcionario, unidade,
            identificadorBolsa
        );

        return doacao;
    }
}
