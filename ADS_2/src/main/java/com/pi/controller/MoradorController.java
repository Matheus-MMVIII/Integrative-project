
package com.pi.controller;

import com.pi.exception.RecursoDuplicadoException;
import com.pi.exception.RecursoNaoEncontradoException;
import com.pi.exception.RegraDeNegocioException;
import com.pi.model.Morador;
import com.pi.persistence.ICRUD;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

public class MoradorController {

    private final ICRUD<Morador> dao;

    public MoradorController(ICRUD<Morador> dao) {
        this.dao = dao;
    }

    public Morador cadastrar(String nome, String email,
                             String telefone, String bloco,
                             String unidade, boolean ativo) {

        Morador morador = montarEValidar(
                nome, email, telefone, bloco, unidade, ativo
        );

        try {
            dao.inserir(morador);
            return morador;

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                throw new RecursoDuplicadoException(
                        "Telefone ou e-mail já utilizados por outro morador."
                );
            }

            throw erroPersistencia("cadastrar", e);
        }
    }

    public void alterar(long id, String nome, String email,
                        String telefone, String bloco,
                        String unidade, boolean ativo) {

        buscar(id);

        Morador morador = montarEValidar(
                nome, email, telefone, bloco, unidade, ativo
        );

        morador.setId(id);

        try {
            dao.alterar(morador);

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                throw new RegraDeNegocioException(
                        "Telefone ou e-mail já utilizados por outro morador."
                );
            }

            verificarNaoEncontrado(e);

            throw erroPersistencia("alterar", e);
        }
    }

    public void excluir(long id) {

        try {
            boolean excluido = dao.excluir(id);

            if (!excluido) {
                throw new RecursoNaoEncontradoException(
                        "Morador com esse ID não encontrado."
                );
            }

        } catch (SQLException e) {

            if ("23503".equals(e.getSQLState())) {
                throw new RegraDeNegocioException(
                        "Não é possível excluir este morador, "
                                + "pois existem indicações vinculadas."
                );
            }

            throw erroPersistencia("excluir", e);
        }
    }

    public Morador buscar(long id) {

        try {
            return dao.consultar(id);

        } catch (SQLException e) {

            verificarNaoEncontrado(e);

            throw erroPersistencia("buscar", e);
        }
    }

    public List<Morador> listar() {

        try {
            return dao.listagem();

        } catch (SQLException e) {
            throw erroPersistencia("listar", e);
        }
    }

    private Morador montarEValidar(
            String nome, String email, String telefone,
            String bloco, String unidade, boolean ativo) {

        nome = limpar(nome);
        email = limpar(email).toLowerCase(Locale.ROOT);
        telefone = limpar(telefone);
        bloco = limpar(bloco);
        unidade = limpar(unidade);

        if (nome.length() < 3) {
            throw new RegraDeNegocioException(
                    "O nome deve ter pelo menos 3 caracteres."
            );
        }

        if (!email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new RegraDeNegocioException(
                    "E-mail inválido."
            );
        }

        String digitosTelefone = telefone.replaceAll("\\D", "");

        if (!telefone.matches("[0-9()+. -]{8,20}")
                || digitosTelefone.length() < 8
                || digitosTelefone.length() > 15) {

            throw new RegraDeNegocioException(
                    "Telefone inválido."
            );
        }

        if (bloco.isEmpty()) {
            throw new RegraDeNegocioException(
                    "Informe o bloco do morador."
            );
        }

        if (unidade.isEmpty()) {
            throw new RegraDeNegocioException(
                    "Informe a unidade do morador."
            );
        }

        return new Morador(
                0L, nome, email, telefone,
                bloco, unidade, ativo
        );
    }

    private String limpar(String texto) {
        return texto == null ? "" : texto.trim();
    }

    private void verificarNaoEncontrado(SQLException e) {

        String mensagem = e.getMessage();

        if (mensagem != null) {
            String texto = mensagem.toLowerCase(Locale.ROOT);

            if (texto.contains("não encontrado")
                    || texto.contains("não encontrada")) {

                throw new RecursoNaoEncontradoException(
                        "Morador não encontrado."
                );
            }
        }
    }

    private IllegalStateException erroPersistencia(
            String operacao, SQLException e) {

        return new IllegalStateException(
                "Erro ao " + operacao
                        + " morador no banco de dados.",
                e
        );
    }
}
