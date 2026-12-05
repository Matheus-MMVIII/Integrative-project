package com.pi.persistence;

import com.pi.model.Sindico;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class SindicoDAO implements ICRUD<Sindico>, ISindicoAutenticacaoDAO, AutoCloseable {

    private final Connection conexao;

    public SindicoDAO() throws Exception {
        this.conexao = ConexaoBD.getConexao();
    }

    @Override
    public void inserir(Sindico s) throws SQLException {
        String sql = "insert into Sindico(nome,email,telefone,cpf,senha,dataCadastro) values(?,?,?,?,?,?)";
        try (PreparedStatement ps = conexao.prepareStatement(sql,
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, s.getNome());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getTelefone());
            ps.setString(4, s.getCpf());
            ps.setString(5, s.getSenha());
            ps.setTimestamp(6, Timestamp.valueOf(s.getDataCadastro()));
            ps.executeUpdate();
            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) s.setId(chaves.getLong(1));
            }
        }
    }

    @Override
    public Sindico consultar(long id) throws SQLException {
        String sql = "select * from Sindico where idSindico = ?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return montar(rs);
            }
        }
        throw new SQLException("Síndico não encontrado.");
    }

    @Override
    public void alterar(Sindico s) throws SQLException {
        String sql = "update Sindico set nome=?, email=?, telefone=?, cpf=?, senha=? "
                + "where idSindico=?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, s.getNome());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getTelefone());
            ps.setString(4, s.getCpf());
            ps.setString(5, s.getSenha());
            ps.setLong(6, s.getId());
            if (ps.executeUpdate() == 0) {
                throw new SQLException("Síndico não encontrado para alteração.");
            }
        }
    }

    @Override
    public boolean excluir(long id) throws SQLException {
        String sql = "delete from Sindico where idSindico = ?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public List<Sindico> listagem() throws SQLException {
        String sql = "select * from Sindico order by nome";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
             try (ResultSet rs = ps.executeQuery()) {
                 List<Sindico> lista = new ArrayList<>();
                 while (rs.next()) {
                     lista.add(montar(rs));
                 }
                 return lista;
             }
        }
    }

    @Override
    public boolean autenticar(String email, String senha) throws SQLException {
        String sql = "SELECT senha FROM Sindico WHERE LOWER(email) = LOWER(?)";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, email == null ? "" : email.trim());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private Sindico montar(ResultSet rs) throws SQLException {
        return new Sindico(rs.getLong("idSindico"), rs.getString("nome"),
                rs.getString("email"), rs.getString("telefone"),
                rs.getString("cpf"), rs.getString("senha"),
                rs.getTimestamp("dataCadastro").toLocalDateTime());
    }

    @Override
    public void close() throws SQLException {
        conexao.close();
    }
}
