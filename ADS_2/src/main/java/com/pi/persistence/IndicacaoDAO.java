package com.pi.persistence;

import com.pi.model.Indicacao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IndicacaoDAO implements ICRUD<Indicacao>, AutoCloseable {

    private final Connection conexao;

    public IndicacaoDAO() throws Exception {
        this.conexao = ConexaoBD.getConexao();
    }

    @Override
    public void inserir(Indicacao i) throws SQLException {

        String sql = "INSERT INTO Indicacao "
                + "(idMorador, idPrestador, idCategoria, dataIndicacao) "
                + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conexao.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setLong(1, i.getIdMorador());
            ps.setLong(2, i.getIdPrestador());
            ps.setLong(3, i.getIdCategoria());
            ps.setTimestamp(4, Timestamp.valueOf(i.getDataIndicacao()));

            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    i.setId(chaves.getInt(1));
                }
            }
        }
    }

    @Override
    public Indicacao consultar(long id) throws SQLException {

        String sql = "SELECT * FROM Indicacao WHERE idIndicacao = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montar(rs);
                }
            }
        }

        throw new SQLException("Indicação não encontrada.");
    }

    @Override
    public void alterar(Indicacao i) throws SQLException {

        String sql = "UPDATE Indicacao SET "
                + "idMorador = ?, idPrestador = ?, "
                + "idCategoria = ?, dataIndicacao = ? "
                + "WHERE idIndicacao = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setLong(1, i.getIdMorador());
            ps.setLong(2, i.getIdPrestador());
            ps.setLong(3, i.getIdCategoria());
            ps.setTimestamp(4, Timestamp.valueOf(i.getDataIndicacao()));
            ps.setLong(5, i.getId());

            if (ps.executeUpdate() == 0) {
                throw new SQLException(
                        "Indicação não encontrada para alteração.");
            }
        }
    }

    @Override
    public boolean excluir(long id) throws SQLException {

        String sql = "DELETE FROM Indicacao WHERE idIndicacao = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setLong(1, id);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Indicacao> listagem() throws SQLException {

        String sql = "SELECT * FROM Indicacao ORDER BY dataIndicacao DESC";

        try (PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Indicacao> lista = new ArrayList<>();

            while (rs.next()) {
                lista.add(montar(rs));
            }

            return lista;
        }
    }

    private Indicacao montar(ResultSet rs) throws SQLException {

        return new Indicacao(
                rs.getInt("idIndicacao"),
                rs.getInt("idMorador"),
                rs.getInt("idPrestador"),
                rs.getInt("idCategoria"),
                rs.getTimestamp("dataIndicacao").toLocalDateTime()
        );
    }

    @Override
    public void close() throws SQLException {
        conexao.close();
    }
}
