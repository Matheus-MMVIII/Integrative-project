package com.pi.model;

public class Pessoa {

    private long id;
    private String nome;
    private String email;
    private String telefone;

    public Pessoa(long id, String nome, String email, String telefone) {
        setId(id);
        setNome(nome);
        setEmail(email);
        setTelefone(telefone);
    }

    public Pessoa(String nome, String email, String telefone) {
        this(-1, nome, email, telefone);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome.matches("^[\\p{L}\\p{M}]+(?:[ '\\-][\\p{L}\\p{M}]+)*$")) {
            this.nome = nome;
            return;
        }
        throw new IllegalArgumentException("Nome inválido. ");
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            this.email = email;
            return;
        }
        throw new IllegalArgumentException("Email inválido. ");
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone.matches("^\\(?[1-9]{2}\\)?\\s?(?:9\\d{4}|[2-8]\\d{3})-?\\d{4}$")) {
            this.telefone = telefone;
            return;
        }
        throw new IllegalArgumentException("Telefone inválido. ");
    }

}
