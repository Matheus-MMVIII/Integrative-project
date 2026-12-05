package com.pi.persistence;

import com.pi.model.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO implements ICRUD<Categoria>, AutoCloseable {

    private final Connection conexao;

    public CategoriaDAO() throws Exception {
        this.conexao = ConexaoBD.getConexao();
    }

    @Override
    public void inserir(Categoria c) throws SQLException {

        String sql = "INSERT INTO Categoria (nome, descricao) "
                + "VALUES (?, ?)";

        try (PreparedStatement ps = conexao.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, c.getNome());
            ps.setString(2, c.getDescricao());

            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    c.setId(chaves.getLong(1));
                }
            }
        }
    }

    @Override
    public Categoria consultar(long id) throws SQLException {

        String sql = "SELECT * FROM Categoria WHERE idCategoria = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montar(rs);
                }
            }
        }

        throw new SQLException("Categoria não encontrada.");
    }

    @Override
    public void alterar(Categoria c) throws SQLException {

        String sql = "UPDATE Categoria SET "
                + "nome = ?, descricao = ? "
                + "WHERE idCategoria = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, c.getNome());
            ps.setString(2, c.getDescricao());
            ps.setLong(3, c.getId());

            if (ps.executeUpdate() == 0) {
                throw new SQLException(
                        "Categoria não encontrada para alteração.");
            }
        }
    }

    @Override
    public boolean excluir(long id) throws SQLException {

        String sql = "DELETE FROM Categoria WHERE idCategoria = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setLong(1, id);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Categoria> listagem() throws SQLException {

        String sql = "SELECT * FROM Categoria ORDER BY nome";

        try (PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Categoria> lista = new ArrayList<>();

            while (rs.next()) {
                lista.add(montar(rs));
            }

            return lista;
        }
    }

    private Categoria montar(ResultSet rs) throws SQLException {

        Categoria c = new Categoria();

        c.setId(rs.getInt("idCategoria"));
        c.setNome(rs.getString("nome"));
        c.setDescricao(rs.getString("descricao"));

        return c;
    }

    @Override
    public void close() throws SQLException {
        conexao.close();
    }
}
