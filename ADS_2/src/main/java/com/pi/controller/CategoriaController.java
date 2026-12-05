
package com.pi.controller;

import com.pi.exception.RecursoDuplicadoException;
import com.pi.exception.RecursoNaoEncontradoException;
import com.pi.exception.RegraDeNegocioException;
import com.pi.model.Categoria;
import com.pi.persistence.ICRUD;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;

public class CategoriaController {

    private final ICRUD<Categoria> dao;

    public CategoriaController(ICRUD<Categoria> dao) {
        this.dao = dao;
    }

    public Categoria cadastrar(String nome, String descricao) {

        Categoria categoria = montarEValidar(nome, descricao);

        try {
            dao.inserir(categoria);
            return categoria;

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                throw new RecursoDuplicadoException(
                        "Já existe uma categoria com esse nome."
                );
            }

            throw erroPersistencia("cadastrar", e);
        }
    }

    public void alterar(long id, String nome, String descricao) {

        buscar(id);

        Categoria categoria = montarEValidar(nome, descricao);
        categoria.setId((int) id);

        try {
            dao.alterar(categoria);

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                throw new RegraDeNegocioException(
                        "Já existe outra categoria com esse nome."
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
                        "Categoria com esse ID não encontrada."
                );
            }

        } catch (SQLException e) {

            if ("23503".equals(e.getSQLState())) {
                throw new RegraDeNegocioException(
                        "Não é possível excluir esta categoria, "
                                + "pois existem prestadores ou indicações "
                                + "vinculados a ela."
                );
            }

            throw erroPersistencia("excluir", e);
        }
    }

    public Categoria buscar(long id) {

        try {
            return dao.consultar(id);

        } catch (SQLException e) {

            verificarNaoEncontrado(e);

            throw erroPersistencia("buscar", e);
        }
    }

    public List<Categoria> listar() {

        try {
            return dao.listagem();

        } catch (SQLException e) {
            throw erroPersistencia("listar", e);
        }
    }

    private Categoria montarEValidar(
            String nome, String descricao) {

        nome = limpar(nome);
        descricao = limpar(descricao);

        if (nome.length() < 3) {
            throw new RegraDeNegocioException(
                    "O nome da categoria deve ter pelo menos 3 caracteres."
            );
        }

        if (descricao.isEmpty()) {
            throw new RegraDeNegocioException(
                    "Informe a descrição da categoria."
            );
        }

        Categoria categoria = new Categoria();

        categoria.setNome(nome);
        categoria.setDescricao(descricao);

        return categoria;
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
                        "Categoria não encontrada."
                );
            }
        }
    }

    private IllegalStateException erroPersistencia(
            String operacao, SQLException e) {

        return new IllegalStateException(
                "Erro ao " + operacao
                        + " categoria no banco de dados.",
                e
        );
    }
}
