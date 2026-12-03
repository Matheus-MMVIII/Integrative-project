package com.pi.model;

import java.time.LocalDateTime;

public class Prestador extends Pessoa {

    private Categoria categoria;
    private String descricao;
    private boolean ativo;

    public Prestador(long id, String nome, String email, String telefone,
                     Categoria categoria, String descricao, boolean ativo) {
        super(id, nome, email, telefone);
        setCategoria(categoria);
        setDescricao(descricao);
        setAtivo(ativo);
    }

    public Prestador(String nome, String email, String telefone,
                     Categoria categoria, String descricao, boolean ativo) {
        this(-1, nome, email, telefone, categoria, descricao, ativo);
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
