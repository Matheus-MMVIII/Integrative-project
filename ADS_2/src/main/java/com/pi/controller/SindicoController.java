package com.pi.controller;

import com.pi.exception.RecursoDuplicadoException;
import com.pi.exception.RecursoNaoEncontradoException;
import com.pi.exception.RegraDeNegocioException;
import com.pi.model.Sindico;
import com.pi.persistence.ICRUD;
import com.pi.persistence.ISindicoAutenticacaoDAO;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

public class SindicoController {

    private final ICRUD<Sindico> dao;

    public SindicoController(ICRUD<Sindico> dao) {
        this.dao = dao;
    }

    public Sindico cadastrar(String nome, String email, String telefone,
                             String cpf, String senha) {

        Sindico sindico = montarEValidar(nome, email, telefone, cpf, senha);

        try {
            dao.inserir(sindico);
            return sindico;

        } catch (SQLException e) {
            tratarDuplicidade(e);
            throw erroPersistencia("cadastrar", e);
        }
    }

    public void alterar(long id, String nome, String email,
                        String telefone, String cpf, String senha) {

        try {
            Sindico existente = buscar(id);

            Sindico atualizado = montarEValidar(
                    nome, email, telefone, cpf, senha
            );

            atualizado.setId(id);

            // Preserva a data original de cadastro.
            atualizado.setDataCadastro(existente.getDataCadastro());

            dao.alterar(atualizado);

        } catch (SQLException e) {
            tratarDuplicidade(e);
            throw erroPersistencia("alterar", e);
        }
    }

    public void excluir(long id) {

        try {
            boolean excluido = dao.excluir(id);

            if (!excluido) {
                throw new RecursoNaoEncontradoException("Síndico com esse ID não encontrado.");
            }

        } catch (SQLException e) {

            if ("23503".equals(e.getSQLState())) {
                throw new RegraDeNegocioException("Não é possível excluir este síndico, " +
                                "pois existem registros vinculados.");
            }

            throw erroPersistencia("excluir", e);
        }
    }

    public Sindico buscar(long id) {

        try {
            Sindico sindico = dao.consultar(id);

            if (sindico == null) {
                throw new RecursoNaoEncontradoException("Síndico com esse ID não encontrado.");
            }

            return sindico;

        } catch (SQLException e) {
            throw erroPersistencia("buscar", e);
        }
    }

    public boolean autenticar(String email, String senha) {
        if (email == null || email.isBlank() || senha == null || senha.isBlank()) {
            return false;
        }
        if (!(dao instanceof ISindicoAutenticacaoDAO)) {
            throw new IllegalStateException("O DAO configurado não oferece autenticação.");
        }
        try {
            return ((ISindicoAutenticacaoDAO) dao).autenticar(email.trim(), senha);
        } catch (SQLException e) {
            throw erroPersistencia("autenticar", e);
        }
    }

    public List<Sindico> listar() {

        try {
            return dao.listagem();

        } catch (SQLException e) {
            throw erroPersistencia("listar", e);
        }
    }

    private Sindico montarEValidar(String nome, String email, String telefone, String cpf,
                                   String senha) {

        nome = limpar(nome);
        email = limpar(email).toLowerCase(Locale.ROOT);
        telefone = limpar(telefone);
        cpf = cpf == null ? "" : cpf.replaceAll("\\D", "");

        if (senha == null || senha.isBlank()) {
            throw new RegraDeNegocioException("Informe a senha.");
        }

        if (nome.length() < 3) {
            throw new RegraDeNegocioException("O nome deve ter pelo menos 3 caracteres.");
        }

        String digitosTelefone = telefone.replaceAll("\\D", "");

        if (!telefone.matches("[0-9()+. -]{8,20}") ||
                digitosTelefone.length() < 8 ||
                digitosTelefone.length() > 15) {

            throw new RegraDeNegocioException("Telefone inválido.");
        }

        if (!email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new RegraDeNegocioException("E-mail inválido.");
        }

        return new Sindico(
                nome,
                telefone,
                email,
                cpf,
                senha,
                LocalDateTime.now()
        );
    }

    private String limpar(String texto) {
        return texto == null ? "" : texto.trim();
    }

    private void tratarDuplicidade(SQLException e) {

        if ("23505".equals(e.getSQLState())) {
            throw new RecursoDuplicadoException("Telefone, e-mail ou CPF já cadastrados.");
        }
    }

    private IllegalStateException erroPersistencia(
            String operacao, SQLException e) {

        return new IllegalStateException("Erro ao " + operacao + " síndico no banco de dados.", e);
    }
}