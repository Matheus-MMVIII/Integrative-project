
package com.pi.controller;

import com.pi.exception.RecursoDuplicadoException;
import com.pi.exception.RecursoNaoEncontradoException;
import com.pi.exception.RegraDeNegocioException;
import com.pi.model.Indicacao;
import com.pi.persistence.ICRUD;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

public class IndicacaoController {

    private final ICRUD<Indicacao> dao;

    public IndicacaoController(ICRUD<Indicacao> dao) {
        this.dao = dao;
    }

    public Indicacao cadastrar(int idMorador, int idPrestador,
                               int idCategoria) {

        validarReferencias(idMorador, idPrestador, idCategoria);

        Indicacao indicacao = new Indicacao(
                0,
                idMorador,
                idPrestador,
                idCategoria,
                LocalDateTime.now()
        );

        try {
            dao.inserir(indicacao);
            return indicacao;

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                throw new RecursoDuplicadoException(
                        "Esta indicação já está cadastrada."
                );
            }

            if ("23503".equals(e.getSQLState())) {
                throw new RegraDeNegocioException(
                        "Morador, prestador ou categoria informados "
                                + "não existem."
                );
            }

            throw erroPersistencia("cadastrar", e);
        }
    }

    public void alterar(long id, int idMorador,
                        int idPrestador, int idCategoria,
                        LocalDateTime dataIndicacao) {

        buscar(id);

        validarReferencias(idMorador, idPrestador, idCategoria);

        if (dataIndicacao == null) {
            throw new RegraDeNegocioException(
                    "Informe a data da indicação."
            );
        }

        Indicacao indicacao = new Indicacao(
                (int) id,
                idMorador,
                idPrestador,
                idCategoria,
                dataIndicacao
        );

        try {
            dao.alterar(indicacao);

        } catch (SQLException e) {

            if ("23505".equals(e.getSQLState())) {
                throw new RegraDeNegocioException(
                        "Já existe uma indicação com os dados informados."
                );
            }

            if ("23503".equals(e.getSQLState())) {
                throw new RegraDeNegocioException(
                        "Morador, prestador ou categoria informados "
                                + "não existem."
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
                        "Indicação com esse ID não encontrada."
                );
            }

        } catch (SQLException e) {
            throw erroPersistencia("excluir", e);
        }
    }

    public Indicacao buscar(long id) {

        try {
            return dao.consultar(id);

        } catch (SQLException e) {

            verificarNaoEncontrado(e);

            throw erroPersistencia("buscar", e);
        }
    }

    public List<Indicacao> listar() {

        try {
            return dao.listagem();

        } catch (SQLException e) {
            throw erroPersistencia("listar", e);
        }
    }

    private void validarReferencias(
            int idMorador, int idPrestador, int idCategoria) {

        if (idMorador <= 0) {
            throw new RegraDeNegocioException(
                    "Informe um morador válido."
            );
        }

        if (idPrestador <= 0) {
            throw new RegraDeNegocioException(
                    "Informe um prestador válido."
            );
        }

        if (idCategoria <= 0) {
            throw new RegraDeNegocioException(
                    "Informe uma categoria válida."
            );
        }
    }

    private void verificarNaoEncontrado(SQLException e) {

        String mensagem = e.getMessage();

        if (mensagem != null) {
            String texto = mensagem.toLowerCase(Locale.ROOT);

            if (texto.contains("não encontrado")
                    || texto.contains("não encontrada")) {

                throw new RecursoNaoEncontradoException(
                        "Indicação não encontrada."
                );
            }
        }
    }

    private IllegalStateException erroPersistencia(
            String operacao, SQLException e) {

        return new IllegalStateException(
                "Erro ao " + operacao
                        + " indicação no banco de dados.",
                e
        );
    }
}
