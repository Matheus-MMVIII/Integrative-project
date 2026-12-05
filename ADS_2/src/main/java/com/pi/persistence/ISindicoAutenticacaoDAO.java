package com.pi.persistence;

import java.sql.SQLException;

public interface ISindicoAutenticacaoDAO {
    boolean autenticar(String email, String senha) throws SQLException;
}
