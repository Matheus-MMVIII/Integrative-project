package com.pi.model;

import java.time.LocalDateTime;

public class Indicacao {

    private int id;
    private int idMorador;
    private int idPrestador;
    private int idCategoria;
    private LocalDateTime dataIndicacao;

    public Indicacao(int id, int idMorador, int idPrestador, int idCategoria,
                     LocalDateTime dataIndicacao) {
        setId(id);
        setIdMorador(idMorador);
        setIdPrestador(idPrestador);
        setIdCategoria(idCategoria);
        setDataIndicacao(dataIndicacao);
    }

    public Indicacao(int idMorador, int idPrestador, int idCategoria,
                     LocalDateTime dataIndicacao) {
        this(-1, idMorador, idPrestador, idCategoria, dataIndicacao);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdMorador() {
        return idMorador;
    }

    public void setIdMorador(int idMorador) {
        this.idMorador = idMorador;
    }

    public int getIdPrestador() {
        return idPrestador;
    }

    public void setIdPrestador(int idPrestador) {
        this.idPrestador = idPrestador;
    }

    public int setIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public LocalDateTime getDataIndicacao() {
        return dataIndicacao;
    }

    public void setDataIndicacao(LocalDateTime dataIndicacao) {
        this.dataIndicacao = dataIndicacao;
    }
}
