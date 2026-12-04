package com.pi.model;

import com.pi.exception.RegraDeNegocioException;

import java.time.LocalDateTime;

public class Sindico extends Pessoa {

    private String cpf;
    private String senha;
    private LocalDateTime dataCadastro;

    public Sindico(long id, String nome, String email, String telefone,
                   String cpf, String senha, LocalDateTime dataCadastro) {
        super(id, nome, email, telefone);
        setCpf(cpf);
        setSenha(senha);
        setDataCadastro(dataCadastro);
    }

    public Sindico(String nome, String email, String telefone,
                   String cpf, String senha, LocalDateTime dataCadastro) {
        this(-1, nome, email, telefone, cpf, senha, dataCadastro);
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (CpfValidator.isValid(cpf)) {
            this.cpf = cpf;
            return;
        }
        throw new RegraDeNegocioException("Cpf inválido. ");
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        if (senha.matches("^(?=.{8,30}$)(?=.*[^\\p{L}\\p{N}\\s]).+$")) {
            this.senha = senha;
            return;
        }
        throw new IllegalArgumentException("Senha inválido. ");
    }
}
