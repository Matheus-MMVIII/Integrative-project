package com.pi.controller;

import com.pi.exception.RecursoDuplicadoException;
import com.pi.exception.RecursoNaoEncontradoException;
import com.pi.exception.RegraDeNegocioException;
import com.pi.model.Sindico;
import com.pi.persistence.ICRUD;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class SindicoController {

    private final ICRUD dao;

    public SindicoController(ICRUD dao) {
        this.dao = dao;
    }

    public Sindico cadastrar(String nome, String email, String telefone,
                             String cpf, String senha) {
        try {
            Sindico c = montarEValidar(nome, email, telefone, cpf, senha);
            dao.inserir(c);
            return c;
        } catch (SQLException e) {
            // Tratamento para quando ja exste cadastro com os mesmos atributos unique
            if ("23505".equals(e.getSQLState())) {
                throw new RecursoDuplicadoException("Telefone ou email ja foram ultilizados no registro. ");
            }
        }
        return null;
    }

    public void alterar(String nome, String email, String telefone,
                        String cpf, String senha) {
        try {
            Sindico c = montarEValidar(nome, telefone, email, cpf, senha);
            dao.alterar(c);
        } catch (SQLException e) {
            // Tratamento para quando ja exste cadastro com os mesmos atributos unique
            if ("23505".equals(e.getSQLState())) {
                throw new RegraDeNegocioException("Telefone ou email ja foram ultilizados no registro. ");
            }
        }
    }

    public void excluir(long id) {
        try {
            dao.excluir(id);
        } catch (SQLException e) {
            // Tratamento para quando nao encontrar sindico com o id
            if ("23503".equals(e.getSQLState())) {
                throw new RecursoNaoEncontradoException("Síndico com esse id não encontrado. ");
            }
        }
    }

    public Sindico buscar(int id) {
        try {
            return (Sindico) dao.consultar(id);
        } catch (SQLException e) {
            // Tratamento para quando nao encontrar sindico com o id
            if ("23503".equals(e.getSQLState())) {
                throw new RecursoNaoEncontradoException("Síndico com esse id não encontrado. ");
            }
        }
        return null;
    }

    public List<Sindico> listar() {
        try {
            return dao.listagem();
        } catch (SQLException e) {
            // Tratamento para quando nao encontrar sindico com o id
            if ("23503".equals(e.getSQLState())) {
                throw new RecursoNaoEncontradoException("Nenhum síndico foi encontrado. ");
            }
        }
        return List.of();
    }

    private Sindico montarEValidar(String nome, String email, String telefone,
                                   String cpf, String senha) throws RegraDeNegocioException {
        nome = limpar(nome);
        telefone = limpar(telefone);
        email = limpar(email);
        cpf = limpar(cpf);
        senha = limpar(senha);

        if (nome.length() < 3)
            throw new RegraDeNegocioException("O nome deve ter pelo menos 3 letras.");
        if (!telefone.matches("[0-9 ()-]{8,20}"))
            throw new RegraDeNegocioException("Telefone inválido (use números, espaço, - e parênteses).");
        if (!email.matches("[^@ ]+@[^@ ]+\\.[^@ ]+"))
            throw new RegraDeNegocioException("E-mail inválido (exemplo: nome@site.com).");
        if (cpf.isEmpty())
            throw new RegraDeNegocioException("Informe o cpf.");
        if (senha.isEmpty())
            throw new RegraDeNegocioException("Informe a senha.");

        return new Sindico(nome, telefone, email, cpf, senha, LocalDateTime.now());
    }

    private String limpar(String texto) {
        return texto == null ? "" : texto.replace(";", " ").trim();
    }

}
