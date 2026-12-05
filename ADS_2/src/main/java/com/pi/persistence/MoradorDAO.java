
package com.pi.persistence;

import com.pi.model.Morador;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MoradorDAO implements ICRUD<Morador>, AutoCloseable {

    private final Connection conexao;

    public MoradorDAO() throws Exception {
        this.conexao = ConexaoBD.getConexao();
    }

    @Override
    public void inserir(Morador m) throws SQLException {

        String sql = "INSERT INTO Morador "
                + "(nome, email, telefone, bloco, unidade, ativo) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conexao.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getNome());
            ps.setString(2, m.getEmail());
            ps.setString(3, m.getTelefone());
            ps.setString(4, m.getBloco());
            ps.setString(5, m.getUnidade());
            ps.setBoolean(6, m.isAtivo());

            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    m.setId(chaves.getLong(1));
                }
            }
        }
    }

    @Override
    public Morador consultar(long id) throws SQLException {

        String sql = "SELECT * FROM Morador WHERE idMorador = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montar(rs);
                }
            }
        }

        throw new SQLException("Morador não encontrado.");
    }

    @Override
    public void alterar(Morador m) throws SQLException {

        String sql = "UPDATE Morador SET "
                + "nome = ?, email = ?, telefone = ?, "
                + "bloco = ?, unidade = ?, ativo = ? "
                + "WHERE idMorador = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, m.getNome());
            ps.setString(2, m.getEmail());
            ps.setString(3, m.getTelefone());
            ps.setString(4, m.getBloco());
            ps.setString(5, m.getUnidade());
            ps.setBoolean(6, m.isAtivo());
            ps.setLong(7, m.getId());

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Morador não encontrado para alteração.");
            }
        }
    }

    @Override
    public boolean excluir(long id) throws SQLException {

        String sql = "DELETE FROM Morador WHERE idMorador = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setLong(1, id);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Morador> listagem() throws SQLException {

        String sql = "SELECT * FROM Morador ORDER BY nome";

        try (PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Morador> lista = new ArrayList<>();

            while (rs.next()) {
                lista.add(montar(rs));
            }

            return lista;
        }
    }

    private Morador montar(ResultSet rs) throws SQLException {

        return new Morador(
                rs.getLong("idMorador"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("telefone"),
                rs.getString("bloco"),
                rs.getString("unidade"),
                rs.getBoolean("ativo")
        );
    }

    @Override
    public void close() throws SQLException {
        conexao.close();
    }
}
