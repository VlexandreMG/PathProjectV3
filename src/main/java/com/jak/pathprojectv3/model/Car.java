package com.jak.pathprojectv3.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.jak.pathprojectv3.db.ConnectionPg;

public class Car {

    private String nom;
    private double vitesseMax;
    private int idType;
    private double longueur;
    private double largeur;

    public Car() {}

    public Car(String nom, double vitesseMax, int idType, double longueur, double largeur) {
        this.nom = nom;
        this.vitesseMax = vitesseMax;
        this.idType = idType;
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getVitesseMax() {
        return vitesseMax;
    }

    public void setVitesseMax(double vitesseMax) {
        this.vitesseMax = vitesseMax;
    }

    public int getIdType() {
        return idType;
    }

    public void setIdType(int idType) {
        this.idType = idType;
    }

    public double getLongueur() {
        return longueur;
    }

    public void setLongueur(double longueur) {
        this.longueur = longueur;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLargeur(double largeur) {
        this.largeur = largeur;
    }

    // Create
    public boolean create() {
        String sql = "INSERT INTO Car (nom, vitesse_max, id_type, longueur, largeur) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionPg.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, this.nom);
            ps.setDouble(2, this.vitesseMax);
            ps.setInt(3, this.idType);
            ps.setDouble(4, this.longueur);
            ps.setDouble(5, this.largeur);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Read by id
    public static Car findById(int id) {
        String sql = "SELECT nom, vitesse_max, id_type, longueur, largeur FROM Car WHERE id = ?";
        try (Connection conn = ConnectionPg.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Car(rs.getString("nom"), rs.getDouble("vitesse_max"), rs.getInt("id_type"), rs.getDouble("longueur"), rs.getDouble("largeur"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Read all
    public static List<Car> findAll() {
        String sql = "SELECT nom, vitesse_max, id_type, longueur, largeur FROM Car";
        List<Car> list = new ArrayList<>();
        try (Connection conn = ConnectionPg.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Car(rs.getString("nom"), rs.getDouble("vitesse_max"), rs.getInt("id_type"), rs.getDouble("longueur"), rs.getDouble("largeur")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update by id
    public boolean update(int id) {
        String sql = "UPDATE Car SET nom = ?, vitesse_max = ?, id_type = ?, longueur = ?, largeur = ? WHERE id = ?";
        try (Connection conn = ConnectionPg.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, this.nom);
            ps.setDouble(2, this.vitesseMax);
            ps.setInt(3, this.idType);
            ps.setDouble(4, this.longueur);
            ps.setDouble(5, this.largeur);
            ps.setInt(6, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete by id
    public static boolean delete(int id) {
        String sql = "DELETE FROM Car WHERE id = ?";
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
        return "Car{nom='" + nom + "', vitesseMax=" + vitesseMax + ", idType=" + idType + ", longueur=" + longueur + ", largeur=" + largeur + "}";
    }
}
