package com.pi.persistence;

import com.pi.model.Pessoa;

import java.sql.SQLException;

public interface ICRUD {

    public void inserir(Pessoa usuario) throws SQLException;

    public Pessoa consultar(int id) throws SQLException;

    public void alterar(Pessoa usuario) throws SQLException;

    public void excluir(int id) throws SQLException;
}
