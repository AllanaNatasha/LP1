package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DesenhoConexaoDAO {
    Connection con;
    ResultSet rs;
    PreparedStatement ps;
    ConfigBD config;

    public DesenhoConexaoDAO() {
        config = new ConfigBD();
    }

    public ArrayList<Desenho> getListaDesenho() throws SQLException {
        ArrayList<Desenho> t = new ArrayList<>();
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from desenho");
            rs = ps.executeQuery();
            while (rs.next()) {
                t.add(montar(rs));
            }
        } finally {
            fechar();
        }
        return t;
    }

    public Desenho buscarDesenho(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from desenho where des_id = ?");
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

    public long inserirDesenho(Desenho j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "INSERT INTO desenho (des_estilo, des_cor, des_autor) VALUES (?,?,?)";
            ps = con.prepareStatement(q, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, j.getEstilo());
            ps.setString(2, j.getCor());
            ps.setString(3, j.getAutor());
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

    public int atualizarDesenho(long id, Desenho j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "UPDATE desenho SET des_estilo = ?, des_cor = ?, des_autor = ? WHERE des_id = ?";
            ps = con.prepareStatement(q);
            ps.setString(1, j.getEstilo());
            ps.setString(2, j.getCor());
            ps.setString(3, j.getAutor());
            ps.setLong(4, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    public int deletarDesenho(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "DELETE FROM desenho WHERE des_id = ?";
            ps = con.prepareStatement(q);
            ps.setLong(1, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    private Desenho montar(ResultSet r) throws SQLException {
        Desenho j = new Desenho(r.getString("des_estilo"), r.getString("des_cor"), r.getString("des_autor"));
        j.setId(r.getLong("des_id"));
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
