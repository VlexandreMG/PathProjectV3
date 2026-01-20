package com.jak.pathprojectv3.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.jak.pathprojectv3.db.ConnectionOr;

/**
 * Modèle Point (sans champ id). CRUD simple intégré.
 */
public class Point {

    private String nom;

    public Point() {}

    public Point(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    // Create: insert this point (does not set id)
    public boolean create() {
        String sql = "INSERT INTO Point (nom) VALUES (?)";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, this.nom);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Read by id (return a Point without id field)
    public static Point findById(int id) {
        String sql = "SELECT nom FROM Point WHERE id = ?";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Point(rs.getString("nom"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Read all
    public static List<Point> findAll() {
        String sql = "SELECT nom FROM Point";
        List<Point> list = new ArrayList<>();
        try (Connection conn = ConnectionOr.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Point(rs.getString("nom")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update by id using values from this instance
    public boolean update(int id) {
        String sql = "UPDATE Point SET nom = ? WHERE id = ?";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, this.nom);
            ps.setInt(2, id);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete by id
    public static boolean delete(int id) {
        String sql = "DELETE FROM Point WHERE id = ?";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public String toString() {
        return "Point{nom='" + nom + "'}";
    }
}
