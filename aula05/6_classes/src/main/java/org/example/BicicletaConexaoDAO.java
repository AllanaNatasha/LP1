package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class BicicletaConexaoDAO {
    Connection con;
    ResultSet rs;
    PreparedStatement ps;
    ConfigBD config;

    public BicicletaConexaoDAO() {
        config = new ConfigBD();
    }

    public ArrayList<Bicicleta> getListaBicicleta() throws SQLException {
        ArrayList<Bicicleta> t = new ArrayList<>();
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from bicicleta");
            rs = ps.executeQuery();
            while (rs.next()) {
                t.add(montar(rs));
            }
        } finally {
            fechar();
        }
        return t;
    }

    public Bicicleta buscarBicicleta(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from bicicleta where bic_id = ?");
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

    public long inserirBicicleta(Bicicleta j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "INSERT INTO bicicleta (bic_cor, bic_modelo, bic_marca) VALUES (?,?,?)";
            ps = con.prepareStatement(q, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, j.getCor());
            ps.setString(2, j.getModelo());
            ps.setString(3, j.getMarca());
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

    public int atualizarBicicleta(long id, Bicicleta j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "UPDATE bicicleta SET bic_cor = ?, bic_modelo = ?, bic_marca = ? WHERE bic_id = ?";
            ps = con.prepareStatement(q);
            ps.setString(1, j.getCor());
            ps.setString(2, j.getModelo());
            ps.setString(3, j.getMarca());
            ps.setLong(4, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    public int deletarBicicleta(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "DELETE FROM bicicleta WHERE bic_id = ?";
            ps = con.prepareStatement(q);
            ps.setLong(1, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    private Bicicleta montar(ResultSet r) throws SQLException {
        Bicicleta j = new Bicicleta(r.getString("bic_cor"), r.getString("bic_modelo"), r.getString("bic_marca"));
        j.setId(r.getLong("bic_id"));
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
