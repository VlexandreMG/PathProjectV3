package com.jak.pathprojectv3.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.jak.pathprojectv3.db.ConnectionOr;

public class Path {

    private String nom;
    private double distance;
    private double largeur;
    private Point pointDep;
    private Point pointArr;

    public Path() {}

    public Path(String nom, double distance, double largeur, Point pointDep, Point pointArr) {
        this.nom = nom;
        this.distance = distance;
        this.largeur = largeur;
        this.pointDep = pointDep;
        this.pointArr = pointArr;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLargeur(double largeur) {
        this.largeur = largeur;
    }

    public Point getPointDep() {
        return pointDep;
    }

    public void setPointDep(Point pointDep) {
        this.pointDep = pointDep;
    }

    public Point getPointArr() {
        return pointArr;
    }

    public void setPointArr(Point pointArr) {
        this.pointArr = pointArr;
    }

    // Create
    /**
     * Create a Path row. Because Point objects don't carry their DB id in the
     * model (per project convention), the caller must provide the DB ids for
     * the departure and arrival points.
     */
    public boolean create(int pointDepId, int pointArrId) {
        String sql = "INSERT INTO Path (nom, distance, largeur, PointDep, PointArr) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, this.nom);
            ps.setDouble(2, this.distance);
            ps.setDouble(3, this.largeur);
            ps.setInt(4, pointDepId);
            ps.setInt(5, pointArrId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Read by id
    public static Path findById(int id) {
        String sql = "SELECT nom, distance, largeur, PointDep, PointArr FROM Path WHERE id = ?";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int depId = rs.getInt("PointDep");
                    int arrId = rs.getInt("PointArr");
                    Point dep = Point.findById(depId);
                    Point arr = Point.findById(arrId);
                    return new Path(rs.getString("nom"), rs.getDouble("distance"), rs.getDouble("largeur"), dep, arr);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Read all
    public static List<Path> findAll() {
        String sql = "SELECT nom, distance, largeur, PointDep, PointArr FROM Path";
        List<Path> list = new ArrayList<>();
        try (Connection conn = ConnectionOr.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                int depId = rs.getInt("PointDep");
                int arrId = rs.getInt("PointArr");
                Point dep = Point.findById(depId);
                Point arr = Point.findById(arrId);
                list.add(new Path(rs.getString("nom"), rs.getDouble("distance"), rs.getDouble("largeur"), dep, arr));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update by id
    /**
     * Update the Path row identified by id. Caller must provide DB ids for points.
     */
    public boolean update(int id, int pointDepId, int pointArrId) {
        String sql = "UPDATE Path SET nom = ?, distance = ?, largeur = ?, PointDep = ?, PointArr = ? WHERE id = ?";
        try (Connection conn = ConnectionOr.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, this.nom);
            ps.setDouble(2, this.distance);
            ps.setDouble(3, this.largeur);
            ps.setInt(4, pointDepId);
            ps.setInt(5, pointArrId);
            ps.setInt(6, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete by id
    public static boolean delete(int id) {
        String sql = "DELETE FROM Path WHERE id = ?";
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
        return "Path{nom='" + nom + "', distance=" + distance + ", largeur=" + largeur + ", pointDep=" + (pointDep != null ? pointDep.toString() : "null") + ", pointArr=" + (pointArr != null ? pointArr.toString() : "null") + "}";
    }

    //Fandehany: recherche de chemins entre deux Points (compare par nom)
    public static List<Path> lalanaSousCondition(Point depart, Point desti) {
        List<Path> result = new ArrayList<>();
        List<Path> paths = findAll();
        for (Path elem : paths) {
            boolean matchDep = (elem.getPointDep() != null && depart != null && elem.getPointDep().getNom().equals(depart.getNom()));
            boolean matchArr = (elem.getPointArr() != null && desti != null && elem.getPointArr().getNom().equals(desti.getNom()));
            if (matchDep && matchArr) {
                result.add(elem);
            }
        }
        return result;
    }

    //Lalana dans lalana 
    public static List<List<Path>> lalanaDansLalana(Point depart, Point desti) {
        List<List<Path>> result = new ArrayList<>();
        List<Path> llSousCondition = lalanaSousCondition(depart, desti);

            for (Path llkwel : llSousCondition) {
                if (llkwel.getPointArr() == llkwel.getPointDep()) {
                    // Do something with the matching Path
                    // For example, you could add it to the result list
                    List<Path> newList = new ArrayList<>();
                    newList.add(llkwel);
                    result.add(newList);
                }
            }
        return result;
    }


}
