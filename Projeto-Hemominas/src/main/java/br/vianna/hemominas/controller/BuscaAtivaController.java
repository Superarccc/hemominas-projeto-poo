package br.vianna.hemominas.controller;

import br.vianna.hemominas.model.domain.FatorRh;
import br.vianna.hemominas.model.domain.SexoBiologico;
import br.vianna.hemominas.model.domain.TipoSanguineo;
import br.vianna.hemominas.model.domain.TipoPerfil;
import br.vianna.hemominas.model.user.Doador;
import br.vianna.hemominas.service.BuscaDoadorService;
import br.vianna.hemominas.service.SessionContext;

import java.time.LocalDate;
import java.util.List;

public class BuscaAtivaController {
    private BuscaDoadorService buscaDoadorService;

    public BuscaAtivaController() {
        this.buscaDoadorService = new BuscaDoadorService();
    }

    public List<Doador> buscarComFiltro(SexoBiologico sexoBiologico, TipoSanguineo tipoSanguineo,
                                         FatorRh fatorRh, LocalDate dataConsulta) {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
            throw new RuntimeException("Acesso restrito a funcionários.");
        }

        if (tipoSanguineo == null || fatorRh == null || dataConsulta == null) {
            throw new IllegalArgumentException("Tipo sanguíneo, fator Rh e data são obrigatórios.");
        }

        return buscaDoadorService.buscarComFiltro(sexoBiologico, tipoSanguineo, fatorRh, dataConsulta);
    }

    public List<Doador> buscarComCompatibilidadeSanguinea(TipoSanguineo tipoSanguineoReceptor,
                                                          FatorRh fatorRhReceptor, LocalDate dataConsulta) {
        if (SessionContext.getInstance().getTipoPerfil() != TipoPerfil.FUNCIONARIO) {
            throw new RuntimeException("Acesso restrito a funcionários.");
        }

        if (tipoSanguineoReceptor == null || fatorRhReceptor == null || dataConsulta == null) {
            throw new IllegalArgumentException("Tipo sanguíneo, fator Rh e data são obrigatórios.");
        }

        return buscaDoadorService.buscarComCompatibilidadeSanguinea(tipoSanguineoReceptor, 
                                                                   fatorRhReceptor, dataConsulta);
    }
}
