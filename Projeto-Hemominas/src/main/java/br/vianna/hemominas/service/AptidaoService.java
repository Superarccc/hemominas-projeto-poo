package br.vianna.hemominas.service;

import br.vianna.hemominas.dao.impl.DoacaoDAO;
import br.vianna.hemominas.model.Doacao;
import br.vianna.hemominas.model.domain.StatusDoacao;
import br.vianna.hemominas.model.domain.SexoBiologico;
import br.vianna.hemominas.model.user.Doador;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Year;
import java.util.List;

public class AptidaoService {
    private DoacaoDAO doacaoDAO;

    public AptidaoService() {
        this.doacaoDAO = new DoacaoDAO();
    }

    public boolean isElegivel(Doador doador) {
        return isElegivel(doador, LocalDate.now());
    }

    public boolean isElegivel(Doador doador, LocalDate dataReferencia) {
        if (doador == null || dataReferencia == null) {
            return false;
        }

        if (!doador.estaAptoParaDoar(dataReferencia)) {
            return false;
        }

        try {
            LocalDate ultimaDoacao = obterUltimaDoacaoConcluida(doador.getId());

            if (ultimaDoacao != null) {
                int intervaloMinimo = getIntervaloMinimo(doador);
                LocalDate proximaElegivel = ultimaDoacao.plusDays(intervaloMinimo);

                if (dataReferencia.isBefore(proximaElegivel)) {
                    return false;
                }
            }

            int doacoesNoAno = contarDoacoesNoAno(
                doador.getId(),
                dataReferencia.getYear()
            );

            int limiteAnual = getLimiteAnual(doador);

            return doacoesNoAno < limiteAnual;

        } catch (SQLException e) {
            System.err.println("Erro ao verificar aptidão: " + e.getMessage());
            return false;
        }
    }

    public LocalDate getProximaDataElegivel(Doador doador) {
        try {
            LocalDate ultimaDoacao = obterUltimaDoacaoConcluida(doador.getId());
            
            if (ultimaDoacao == null) {
                return LocalDate.now();
            }
            
            int intervaloMinimo = getIntervaloMinimo(doador);
            LocalDate proximaElegivel = ultimaDoacao.plusDays(intervaloMinimo);
            
            if (LocalDate.now().isAfter(proximaElegivel)) {
                return LocalDate.now();
            }
            
            return proximaElegivel;
        } catch (SQLException e) {
            System.err.println("Erro ao calcular próxima data: " + e.getMessage());
            return null;
        }
    }

    public int getDiasFaltando(Doador doador) {
        try {
            LocalDate ultimaDoacao = obterUltimaDoacaoConcluida(doador.getId());
            
            if (ultimaDoacao == null) {
                return 0;
            }
            
            int intervaloMinimo = getIntervaloMinimo(doador);
            LocalDate proximaElegivel = ultimaDoacao.plusDays(intervaloMinimo);
            
            long diasFaltando = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), proximaElegivel);
            return (int) diasFaltando;
        } catch (SQLException e) {
            System.err.println("Erro ao calcular dias faltando: " + e.getMessage());
            return -1;
        }
    }

    public int getDoacoesAnoAtual(int doadorId) {
        try {
            List<Doacao> doacoes = doacaoDAO.listarPorDoador(doadorId);
            int anoAtual = Year.now().getValue();
            
            return (int) doacoes.stream()
                .filter(d -> d.getStatus() == StatusDoacao.CONCLUIDA && 
                            d.getDataEfetiva() != null &&
                            d.getDataEfetiva().getYear() == anoAtual)
                .count();
        } catch (SQLException e) {
            System.err.println("Erro ao contar doações do ano: " + e.getMessage());
            return 0;
        }
    }
    private int contarDoacoesNoAno(int doadorId, int ano) throws SQLException {
        List<Doacao> doacoes = doacaoDAO.listarPorDoador(doadorId);

        return (int) doacoes.stream()
            .filter(d -> d.getStatus() == StatusDoacao.CONCLUIDA
                    && d.getDataEfetiva() != null
                    && d.getDataEfetiva().getYear() == ano)
            .count();
    }

    public int getIntervaloMinimo(Doador doador) {
        return doador.getSexoBiologico() == SexoBiologico.MASCULINO ? 60 : 90;
    }

    public int getLimiteAnual(Doador doador) {
        return doador.getSexoBiologico() == SexoBiologico.MASCULINO ? 4 : 3;
    }

    public String getMotivoDaRestricao(Doador doador) {
        try {
            if (isElegivel(doador)) {
                return null;
            }
            
            LocalDate ultimaDoacao = obterUltimaDoacaoConcluida(doador.getId());
            if (ultimaDoacao != null) {
                int intervaloMinimo = getIntervaloMinimo(doador);
                LocalDate proximaElegivel = ultimaDoacao.plusDays(intervaloMinimo);
                
                if (LocalDate.now().isBefore(proximaElegivel)) {
                    return "Intervalo mínimo entre doações";
                }
            }
            
            int doacoesAnoAtual = getDoacoesAnoAtual(doador.getId());
            int limiteAnual = getLimiteAnual(doador);
            
            if (doacoesAnoAtual >= limiteAnual) {
                return "Limite anual de doações atingido";
            }
            
            return "Motivo desconhecido";
        } catch (SQLException e) {
            System.err.println("Erro ao obter motivo: " + e.getMessage());
            return "Erro ao verificar elegibilidade";
        }
    }

    private LocalDate obterUltimaDoacaoConcluida(int doadorId) throws SQLException {
        List<Doacao> doacoes = doacaoDAO.listarPorDoador(doadorId);
        
        return doacoes.stream()
            .filter(d -> d.getStatus() == StatusDoacao.CONCLUIDA && d.getDataEfetiva() != null)
            .map(d -> d.getDataEfetiva().toLocalDate())
            .max(java.time.LocalDate::compareTo)
            .orElse(null);
    }
}
