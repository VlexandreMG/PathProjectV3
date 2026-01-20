package com.jak.pathprojectv3.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.jak.pathprojectv3.db.ConnectionPg;

public class Type {

    private String nom;

    public Type() {}

    public Type(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    // Create (Postgres, id is SERIAL so omitted)
    public boolean create() {
        String sql = "INSERT INTO Type (nom) VALUES (?)";
        try (Connection conn = ConnectionPg.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, this.nom);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Read by id
    public static Type findById(int id) {
        String sql = "SELECT nom FROM Type WHERE id = ?";
        try (Connection conn = ConnectionPg.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Type(rs.getString("nom"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Read all
    public static List<Type> findAll() {
        String sql = "SELECT nom FROM Type";
        List<Type> list = new ArrayList<>();
        try (Connection conn = ConnectionPg.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Type(rs.getString("nom")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update by id
    public boolean update(int id) {
        String sql = "UPDATE Type SET nom = ? WHERE id = ?";
        try (Connection conn = ConnectionPg.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, this.nom);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete by id
    public static boolean delete(int id) {
        String sql = "DELETE FROM Type WHERE id = ?";
        try (Connection conn = ConnectionPg.getConnection();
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
        return "Type{nom='" + nom + "'}";
    }
}
