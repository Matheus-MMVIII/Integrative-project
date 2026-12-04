package com.pi.persistence;

import com.pi.model.Pessoa;

import java.sql.SQLException;
import java.util.List;

public interface ICRUD<T extends Pessoa> {

    void inserir(T o) throws SQLException;

    T consultar(long id) throws SQLException;

    void alterar(T o) throws SQLException;

    boolean excluir(long id) throws SQLException;

    List<T> listagem() throws SQLException;
}
