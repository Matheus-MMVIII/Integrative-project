package com.pi.model;

import java.time.LocalDateTime;

public class Indicacao {

    private long id;
    private long idMorador;
    private long idPrestador;
    private long idCategoria;
    private LocalDateTime dataIndicacao;

    public Indicacao(long id, long idMorador, long idPrestador, long idCategoria,
                     LocalDateTime dataIndicacao) {
        setId(id);
        setIdMorador(idMorador);
        setIdPrestador(idPrestador);
        setIdCategoria(idCategoria);
        setDataIndicacao(dataIndicacao);
    }

    public Indicacao(long idMorador, long idPrestador, long idCategoria,
                     LocalDateTime dataIndicacao) {
        this(-1, idMorador, idPrestador, idCategoria, dataIndicacao);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getIdMorador() {
        return idMorador;
    }

    public void setIdMorador(long idMorador) {
        this.idMorador = idMorador;
    }

    public long getIdPrestador() {
        return idPrestador;
    }

    public void setIdPrestador(long idPrestador) {
        this.idPrestador = idPrestador;
    }

    public long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public LocalDateTime getDataIndicacao() {
        return dataIndicacao;
    }

    public void setDataIndicacao(LocalDateTime dataIndicacao) {
        this.dataIndicacao = dataIndicacao;
    }
}
