package br.vianna.hemominas.service;

import br.vianna.hemominas.dao.impl.DoadorDAO;
import br.vianna.hemominas.model.domain.FatorRh;
import br.vianna.hemominas.model.domain.SexoBiologico;
import br.vianna.hemominas.model.domain.TipoSanguineo;
import br.vianna.hemominas.model.user.Doador;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BuscaDoadorService {
    private final DoadorDAO doadorDAO;
    private final AptidaoService aptidaoService;

    public BuscaDoadorService() {
        this.doadorDAO = new DoadorDAO();
        this.aptidaoService = new AptidaoService();
    }

    public List<Doador> buscarComFiltro(SexoBiologico sexoBiologico, TipoSanguineo tipoSanguineo, 
                                         FatorRh fatorRh, LocalDate dataConsulta) {
        if (tipoSanguineo == null || fatorRh == null || dataConsulta == null) {
            return new ArrayList<>();
        }

        List<Doador> doadoresdAptos = new ArrayList<>();

        try {
            List<Doador> todosDoadores = doadorDAO.listar();

            for (Doador doador : todosDoadores) {
                if (sexoBiologico != null && !doador.getSexoBiologico().equals(sexoBiologico)) {
                    continue;
                }

                if (!doador.getTipoSanguineo().equals(tipoSanguineo)) {
                    continue;
                }

                if (!doador.getFatorRh().equals(fatorRh)) {
                    continue;
                }
                if (!aptidaoService.isElegivel(doador, dataConsulta)) {
                    continue;
                }

                doadoresdAptos.add(doador);
            }
        } catch (SQLException e) {
            return new ArrayList<>();
        }

        return doadoresdAptos;
    }

    public List<Doador> buscarComCompatibilidadeSanguinea(TipoSanguineo tipoSanguineoReceptor,
                                                          FatorRh fatorRhReceptor, LocalDate dataConsulta) {
        if (tipoSanguineoReceptor == null || fatorRhReceptor == null || dataConsulta == null) {
            return new ArrayList<>();
        }

        List<Doador> doadoresdAptos = new ArrayList<>();

        try {
            List<Doador> todosDoadores = doadorDAO.listar();

            for (Doador doador : todosDoadores) {
                if (!aptidaoService.isElegivel(doador, dataConsulta)) {
                    continue;
                }
                if (!ehCompativel(doador.getTipoSanguineo(), doador.getFatorRh(),
                                 tipoSanguineoReceptor, fatorRhReceptor)) {
                    continue;
                }

                doadoresdAptos.add(doador);
            }
        } catch (SQLException e) {
            return new ArrayList<>();
        }

        return doadoresdAptos;
    }

    private boolean ehCompativel(TipoSanguineo tipoDoador, FatorRh rhDoador,
                                  TipoSanguineo tipoReceptor, FatorRh rhReceptor) {
        if (rhReceptor == FatorRh.NEGATIVO && rhDoador == FatorRh.POSITIVO) {
            return false;
        }

        switch (tipoReceptor) {
            case O:
                return tipoDoador == TipoSanguineo.O;

            case A:
                return tipoDoador == TipoSanguineo.O || tipoDoador == TipoSanguineo.A;

            case B:
                return tipoDoador == TipoSanguineo.O || tipoDoador == TipoSanguineo.B;

            case AB:
                return true;

            default:
                return false;
        }
    }
}
