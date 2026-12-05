package com.pi.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexaoBD {

    private static final String URL      = "jdbc:postgresql://localhost:5432/indica_ai";
    private static final String USUARIO  = "indica_app";
    private static final String SENHA    = "indica_dev";

    private ConexaoBD() {
    }

    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
