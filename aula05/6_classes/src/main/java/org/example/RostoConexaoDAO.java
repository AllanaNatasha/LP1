package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class RostoConexaoDAO {
    Connection con;
    ResultSet rs;
    PreparedStatement ps;
    ConfigBD config;

    public RostoConexaoDAO() {
        config = new ConfigBD();
    }

    public ArrayList<Rosto> getListaRosto() throws SQLException {
        ArrayList<Rosto> t = new ArrayList<>();
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from rosto");
            rs = ps.executeQuery();
            while (rs.next()) {
                t.add(montar(rs));
            }
        } finally {
            fechar();
        }
        return t;
    }

    public Rosto buscarRosto(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            ps = con.prepareStatement("select * from rosto where ros_id = ?");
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

    public long inserirRosto(Rosto j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "INSERT INTO rosto (ros_olho, ros_nariz, ros_boca) VALUES (?,?,?)";
            ps = con.prepareStatement(q, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, j.getOlho());
            ps.setString(2, j.getNariz());
            ps.setString(3, j.getBoca());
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

    public int atualizarRosto(long id, Rosto j) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "UPDATE rosto SET ros_olho = ?, ros_nariz = ?, ros_boca = ? WHERE ros_id = ?";
            ps = con.prepareStatement(q);
            ps.setString(1, j.getOlho());
            ps.setString(2, j.getNariz());
            ps.setString(3, j.getBoca());
            ps.setLong(4, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    public int deletarRosto(long id) throws SQLException {
        try {
            con = DriverManager.getConnection(config.getUrl());
            String q = "DELETE FROM rosto WHERE ros_id = ?";
            ps = con.prepareStatement(q);
            ps.setLong(1, id);
            return ps.executeUpdate();
        } finally {
            fechar();
        }
    }

    private Rosto montar(ResultSet r) throws SQLException {
        Rosto j = new Rosto(r.getString("ros_olho"), r.getString("ros_nariz"), r.getString("ros_boca"));
        j.setId(r.getLong("ros_id"));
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
