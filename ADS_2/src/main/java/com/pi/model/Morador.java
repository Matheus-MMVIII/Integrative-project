package com.pi.model;

public class Morador extends Pessoa {

    private String bloco;
    private String unidade;
    private boolean ativo;

    public Morador(long id, String nome, String email, String telefone,
                   String bloco, String unidade, boolean ativo) {
        super(id, nome, email, telefone);
        setBloco(bloco);
        setUnidade(unidade);
        setAtivo(ativo);
    }

    public Morador(String nome, String email, String telefone,
                   String bloco, String unidade, boolean ativo) {
        this(-1, nome, email, telefone, bloco, unidade, ativo);
    }

    public String getBloco() {
        return bloco;
    }

    public void setBloco(String bloco) {
        this.bloco = bloco;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
