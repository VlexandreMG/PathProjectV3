package com.jak.pathprojectv3.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.jak.pathprojectv3.db.ConnectionOr;

public class Hole {

    private int idPath;
    private int degres;
    private int debut;
    private int fin;

    public Hole() {}

    public Hole(int idPath, int degres, int debut, int fin) {
        this.idPath = idPath;
        this.degres = degres;
        this.debut = debut;
        this.fin = fin;
    }

    public int getIdPath() {
        return idPath;
    }

    public void setIdPath(int idPath) {
        this.idPath = idPath;
    }

    public int getDegres() {
        return degres;
    }

    public void setDegres(int degres) {
        this.degres = degres;
    }

    public int getDebut() {
        return debut;
    }

    public void setDebut(int debut) {
        this.debut = debut;
    }

    public int getFin() {
        return fin;
    }

    public void setFin(int fin) {
        this.fin = fin;
    }

    // Create
    public boolean create() {
        String sql = "INSERT INTO Hole (idPath, degres, debut, fin) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, this.idPath);
            ps.setInt(2, this.degres);
            ps.setInt(3, this.debut);
            ps.setInt(4, this.fin);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Read by id
    public static Hole findById(int id) {
        String sql = "SELECT idPath, degres, debut, fin FROM Hole WHERE id = ?";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Hole(rs.getInt("idPath"), rs.getInt("degres"), rs.getInt("debut"), rs.getInt("fin"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Read all
    public static List<Hole> findAll() {
        String sql = "SELECT idPath, degres, debut, fin FROM Hole";
        List<Hole> list = new ArrayList<>();
        try (Connection conn = ConnectionOr.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Hole(rs.getInt("idPath"), rs.getInt("degres"), rs.getInt("debut"), rs.getInt("fin")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update by id
    public boolean update(int id) {
        String sql = "UPDATE Hole SET idPath = ?, degres = ?, debut = ?, fin = ? WHERE id = ?";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, this.idPath);
            ps.setInt(2, this.degres);
            ps.setInt(3, this.debut);
            ps.setInt(4, this.fin);
            ps.setInt(5, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete by id
    public static boolean delete(int id) {
        String sql = "DELETE FROM Hole WHERE id = ?";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public String toString() {
        return "Hole{idPath=" + idPath + ", degres=" + degres + ", debut=" + debut + ", fin=" + fin + "}";
    }
}
