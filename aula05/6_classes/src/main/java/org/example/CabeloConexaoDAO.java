package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class CabeloConexaoDAO {
    Connection con;
    ResultSet rs;
    PreparedStatement ps;
    ConfigBD config;

    public CabeloConexaoDAO() {
        config = new ConfigBD();
    }

    public ArrayList<Cabelo> getListaCabelo() throws SQLException {
        ArrayList<Cabelo> t = new ArrayList<>();
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from cabelo");
            rs = ps.executeQuery();
            while (rs.next()) {
                t.add(montar(rs));
            }
        } finally {
            fechar();
        }
        return t;
    }

    public Cabelo buscarCabelo(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from cabelo where cab_id = ?");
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

    public long inserirCabelo(Cabelo j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "INSERT INTO cabelo (cab_cor, cab_tamanho, cab_textura) VALUES (?,?,?)";
            ps = con.prepareStatement(q, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, j.getCor());
            ps.setDouble(2, j.getTamanho());
            ps.setString(3, j.getTextura());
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

    public int atualizarCabelo(long id, Cabelo j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "UPDATE cabelo SET cab_cor = ?, cab_tamanho = ?, cab_textura = ? WHERE cab_id = ?";
            ps = con.prepareStatement(q);
            ps.setString(1, j.getCor());
            ps.setDouble(2, j.getTamanho());
            ps.setString(3, j.getTextura());
            ps.setLong(4, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    public int deletarCabelo(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "DELETE FROM cabelo WHERE cab_id = ?";
            ps = con.prepareStatement(q);
            ps.setLong(1, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    private Cabelo montar(ResultSet r) throws SQLException {
        Cabelo j = new Cabelo(r.getString("cab_cor"), r.getDouble("cab_tamanho"), r.getString("cab_textura"));
        j.setId(r.getLong("cab_id"));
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
