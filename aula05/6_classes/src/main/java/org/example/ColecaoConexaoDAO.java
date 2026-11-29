package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class ColecaoConexaoDAO {
    Connection con;
    ResultSet rs;
    PreparedStatement ps;
    ConfigBD config;

    public ColecaoConexaoDAO() {
        config = new ConfigBD();
    }

    public ArrayList<Colecao> getListaColecao() throws SQLException {
        ArrayList<Colecao> t = new ArrayList<>();
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from colecao");
            rs = ps.executeQuery();
            while (rs.next()) {
                t.add(montar(rs));
            }
        } finally {
            fechar();
        }
        return t;
    }

    public Colecao buscarColecao(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from colecao where col_id = ?");
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return montar(rs);
            }
            return null;
        } finally {
            fechar();
        }
    }

    public long inserirColecao(Colecao j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "INSERT INTO colecao (col_tipo, col_quantidade, col_valor) VALUES (?,?,?)";
            ps = con.prepareStatement(q, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, j.getTipo());
            ps.setInt(2, j.getQuantidade());
            ps.setDouble(3, j.getValor());
            ps.executeUpdate();
            rs = ps.getGeneratedKeys();
            long id = 0;
            if (rs.next()) {
                id = rs.getLong(1);
            }
            return id;
        } finally {
            fechar();
        }
    }

    public int atualizarColecao(long id, Colecao j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "UPDATE colecao SET col_tipo = ?, col_quantidade = ?, col_valor = ? WHERE col_id = ?";
            ps = con.prepareStatement(q);
            ps.setString(1, j.getTipo());
            ps.setInt(2, j.getQuantidade());
            ps.setDouble(3, j.getValor());
            ps.setLong(4, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    public int deletarColecao(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "DELETE FROM colecao WHERE col_id = ?";
            ps = con.prepareStatement(q);
            ps.setLong(1, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    private Colecao montar(ResultSet r) throws SQLException {
        Colecao j = new Colecao(r.getString("col_tipo"), r.getInt("col_quantidade"), r.getDouble("col_valor"));
        j.setId(r.getLong("col_id"));
        return j;
    }

    private void fechar() throws SQLException {
        if (rs != null) {
            rs.close();
            rs = null;
        }
        if (ps != null) {
            ps.close();
            ps = null;
        }
        if (con != null) {
            con.close();
            con = null;
        }
    }
}
