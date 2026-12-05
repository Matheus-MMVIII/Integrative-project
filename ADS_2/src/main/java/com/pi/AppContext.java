package com.pi;

import com.pi.controller.CategoriaController;
import com.pi.controller.IndicacaoController;
import com.pi.controller.MoradorController;
import com.pi.controller.PrestadorController;
import com.pi.controller.SindicoController;
import com.pi.persistence.CategoriaDAO;
import com.pi.persistence.IndicacaoDAO;
import com.pi.persistence.MoradorDAO;
import com.pi.persistence.PrestadorDAO;
import com.pi.persistence.SindicoDAO;
import java.sql.SQLException;

/** Monta uma única vez as dependências compartilhadas pelas telas. */
public final class AppContext implements AutoCloseable {
    private final CategoriaDAO categoriaDAO;
    private final MoradorDAO moradorDAO;
    private final PrestadorDAO prestadorDAO;
    private final IndicacaoDAO indicacaoDAO;
    private final SindicoDAO sindicoDAO;

    private final CategoriaController categoriaController;
    private final MoradorController moradorController;
    private final PrestadorController prestadorController;
    private final IndicacaoController indicacaoController;
    private final SindicoController sindicoController;

    public AppContext() throws Exception {
        CategoriaDAO categoria = null;
        MoradorDAO morador = null;
        PrestadorDAO prestador = null;
        IndicacaoDAO indicacao = null;
        SindicoDAO sindico = null;
        try {
            categoria = new CategoriaDAO();
            morador = new MoradorDAO();
            prestador = new PrestadorDAO();
            indicacao = new IndicacaoDAO();
            sindico = new SindicoDAO();
        } catch (Exception erro) {
            fecharSilenciosamente(sindico);
            fecharSilenciosamente(indicacao);
            fecharSilenciosamente(prestador);
            fecharSilenciosamente(morador);
            fecharSilenciosamente(categoria);
            throw erro;
        }
        this.categoriaDAO = categoria;
        this.moradorDAO = morador;
        this.prestadorDAO = prestador;
        this.indicacaoDAO = indicacao;
        this.sindicoDAO = sindico;

        this.categoriaController = new CategoriaController(categoriaDAO);
        this.moradorController = new MoradorController(moradorDAO);
        this.prestadorController = new PrestadorController(prestadorDAO);
        this.indicacaoController = new IndicacaoController(indicacaoDAO);
        this.sindicoController = new SindicoController(sindicoDAO);
    }

    public CategoriaController getCategoriaController() { return categoriaController; }
    public MoradorController getMoradorController() { return moradorController; }
    public PrestadorController getPrestadorController() { return prestadorController; }
    public IndicacaoController getIndicacaoController() { return indicacaoController; }
    public SindicoController getSindicoController() { return sindicoController; }

    private static void fecharSilenciosamente(AutoCloseable recurso) {
        if (recurso != null) {
            try { recurso.close(); } catch (Exception ignored) { }
        }
    }

    @Override
    public void close() throws SQLException {
        SQLException primeira = null;
        AutoCloseable[] recursos = {sindicoDAO, indicacaoDAO, prestadorDAO, moradorDAO, categoriaDAO};
        for (AutoCloseable recurso : recursos) {
            try {
                recurso.close();
            } catch (Exception erro) {
                if (primeira == null) primeira = new SQLException("Falha ao fechar conexões.", erro);
                else primeira.addSuppressed(erro);
            }
        }
        if (primeira != null) throw primeira;
    }
}
