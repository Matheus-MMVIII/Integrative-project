
package com.pi.persistence;

import com.pi.model.Prestador;
import com.pi.model.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrestadorDAO implements ICRUD<Prestador>, AutoCloseable {

    private final Connection conexao;

    public PrestadorDAO() throws Exception {
        this.conexao = ConexaoBD.getConexao();
    }

    @Override
    public void inserir(Prestador p) throws SQLException {

        String sql = "INSERT INTO Prestador "
                + "(nome, email, telefone, idCategoria, descricao, ativo) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conexao.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, p.getNome());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getTelefone());
            ps.setLong(4, p.getCategoria().getId());
            ps.setString(5, p.getDescricao());
            ps.setBoolean(6, p.isAtivo());

            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    p.setId(chaves.getLong(1));
                }
            }
        }
    }

    @Override
    public Prestador consultar(long id) throws SQLException {

        String sql = "SELECT p.idPrestador, p.nome, p.email, "
                + "p.telefone, p.descricao, p.ativo, "
                + "c.idCategoria, c.nome AS categoriaNome, "
                + "c.descricao AS categoriaDescricao "
                + "FROM Prestador p "
                + "INNER JOIN Categoria c "
                + "ON p.idCategoria = c.idCategoria "
                + "WHERE p.idPrestador = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montar(rs);
                }
            }
        }

        throw new SQLException("Prestador não encontrado.");
    }

    @Override
    public void alterar(Prestador p) throws SQLException {

        String sql = "UPDATE Prestador SET "
                + "nome = ?, email = ?, telefone = ?, "
                + "idCategoria = ?, descricao = ?, ativo = ? "
                + "WHERE idPrestador = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, p.getNome());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getTelefone());
            ps.setLong(4, p.getCategoria().getId());
            ps.setString(5, p.getDescricao());
            ps.setBoolean(6, p.isAtivo());
            ps.setLong(7, p.getId());

            if (ps.executeUpdate() == 0) {
                throw new SQLException(
                        "Prestador não encontrado para alteração.");
            }
        }
    }

    @Override
    public boolean excluir(long id) throws SQLException {

        String sql = "DELETE FROM Prestador WHERE idPrestador = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setLong(1, id);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Prestador> listagem() throws SQLException {

        String sql = "SELECT p.idPrestador, p.nome, p.email, "
                + "p.telefone, p.descricao, p.ativo, "
                + "c.idCategoria, c.nome AS categoriaNome, "
                + "c.descricao AS categoriaDescricao "
                + "FROM Prestador p "
                + "INNER JOIN Categoria c "
                + "ON p.idCategoria = c.idCategoria "
                + "ORDER BY p.nome";

        try (PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Prestador> lista = new ArrayList<>();

            while (rs.next()) {
                lista.add(montar(rs));
            }

            return lista;
        }
    }

    private Prestador montar(ResultSet rs) throws SQLException {

        Categoria categoria = new Categoria();

        categoria.setId(rs.getInt("idCategoria"));
        categoria.setNome(rs.getString("categoriaNome"));
        categoria.setDescricao(rs.getString("categoriaDescricao"));

        return new Prestador(
                rs.getLong("idPrestador"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("telefone"),
                categoria,
                rs.getString("descricao"),
                rs.getBoolean("ativo")
        );
    }

    @Override
    public void close() throws SQLException {
        conexao.close();
    }
}
