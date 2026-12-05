
package com.pi.controller;

import com.pi.exception.RecursoDuplicadoException;
import com.pi.exception.RecursoNaoEncontradoException;
import com.pi.exception.RegraDeNegocioException;
import com.pi.model.Prestador;
import com.pi.model.Categoria;
import com.pi.persistence.ICRUD;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

public class PrestadorController {

    private final ICRUD<Prestador> dao;

    public PrestadorController(ICRUD<Prestador> dao) {
        this.dao = dao;
    }

    public Prestador cadastrar(String nome, String email,
                               String telefone, Categoria categoria,
                               String descricao, boolean ativo) {

        Prestador prestador = montarEValidar(
                nome, email, telefone, categoria, descricao, ativo
        );

        try {
            dao.inserir(prestador);
            return prestador;

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                throw new RecursoDuplicadoException(
                        "Telefone ou e-mail já utilizados por outro prestador."
                );
            }

            if ("23503".equals(e.getSQLState())) {
                throw new RecursoNaoEncontradoException(
                        "Categoria informada não encontrada."
                );
            }

            throw erroPersistencia("cadastrar", e);
        }
    }

    public void alterar(long id, String nome, String email,
                        String telefone, Categoria categoria,
                        String descricao, boolean ativo) {

        buscar(id);

        Prestador prestador = montarEValidar(
                nome, email, telefone, categoria, descricao, ativo
        );

        prestador.setId(id);

        try {
            dao.alterar(prestador);

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                throw new RegraDeNegocioException(
                        "Telefone ou e-mail já utilizados por outro prestador."
                );
            }

            if ("23503".equals(e.getSQLState())) {
                throw new RecursoNaoEncontradoException(
                        "Categoria informada não encontrada."
                );
            }

            verificarNaoEncontrado(e, "Prestador");

            throw erroPersistencia("alterar", e);
        }
    }

    public void excluir(long id) {

        try {
            boolean excluido = dao.excluir(id);

            if (!excluido) {
                throw new RecursoNaoEncontradoException(
                        "Prestador com esse ID não encontrado."
                );
            }

        } catch (SQLException e) {

            if ("23503".equals(e.getSQLState())) {
                throw new RegraDeNegocioException(
                        "Não é possível excluir este prestador, "
                                + "pois existem indicações vinculadas."
                );
            }

            throw erroPersistencia("excluir", e);
        }
    }

    public Prestador buscar(long id) {

        try {
            return dao.consultar(id);

        } catch (SQLException e) {

            verificarNaoEncontrado(e, "Prestador");

            throw erroPersistencia("buscar", e);
        }
    }

    public List<Prestador> listar() {

        try {
            return dao.listagem();

        } catch (SQLException e) {
            throw erroPersistencia("listar", e);
        }
    }

    private Prestador montarEValidar(
            String nome, String email, String telefone,
            Categoria categoria, String descricao, boolean ativo) {

        nome = limpar(nome);
        email = limpar(email).toLowerCase(Locale.ROOT);
        telefone = limpar(telefone);
        descricao = limpar(descricao);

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

        if (categoria == null || categoria.getId() <= 0) {
            throw new RegraDeNegocioException(
                    "Selecione uma categoria válida."
            );
        }

        if (descricao.isEmpty()) {
            throw new RegraDeNegocioException(
                    "Informe a descrição do prestador."
            );
        }

        return new Prestador(
                0L, nome, email, telefone,
                categoria, descricao, ativo
        );
    }

    private String limpar(String texto) {
        return texto == null ? "" : texto.trim();
    }

    private void verificarNaoEncontrado(
            SQLException e, String recurso) {

        String mensagem = e.getMessage();

        if (mensagem != null) {
            String texto = mensagem.toLowerCase(Locale.ROOT);

            if (texto.contains("não encontrado")
                    || texto.contains("não encontrada")) {

                throw new RecursoNaoEncontradoException(
                        recurso + " não encontrado."
                );
            }
        }
    }

    private IllegalStateException erroPersistencia(
            String operacao, SQLException e) {

        return new IllegalStateException(
                "Erro ao " + operacao
                        + " prestador no banco de dados.",
                e
        );
    }
}
