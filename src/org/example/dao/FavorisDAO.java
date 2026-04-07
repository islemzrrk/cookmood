package org.example.dao;

import org.example.model.Recette;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FavorisDAO {

    // ─── Ajouter un favori ────────────────────────────────────────────────────

    public boolean add(int userId, int recetteId) {
        String sql = "INSERT OR IGNORE INTO favoris (user_id, recette_id) VALUES (?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, recetteId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ─── Retirer un favori ────────────────────────────────────────────────────

    public boolean remove(int userId, int recetteId) {
        String sql = "DELETE FROM favoris WHERE user_id=? AND recette_id=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, recetteId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ─── Recettes favorites d'un user ─────────────────────────────────────────

    public List<Recette> findByUser(int userId) {
        List<Recette> list = new ArrayList<>();
        String sql = """
            SELECT r.* FROM recettes r
            JOIN favoris f ON r.id = f.recette_id
            WHERE f.user_id = ?
            ORDER BY r.name
        """;
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            RecetteDAO dao = new RecetteDAO();
            while (rs.next()) {
                list.add(new org.example.model.Recette(
                        rs.getInt("id"),
                        rs.getString("name"),
                        org.example.model.Mood.valueOf(rs.getString("mood")),
                        org.example.model.Weather.valueOf(rs.getString("weather")),
                        rs.getString("ingredients"),
                        rs.getString("instructions"),
                        rs.getString("type"),
                        rs.getInt("alcool") == 1
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ─── Vérifier si déjà favori ──────────────────────────────────────────────

    public boolean isFavori(int userId, int recetteId) {
        String sql = "SELECT 1 FROM favoris WHERE user_id=? AND recette_id=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, recetteId);
            return ps.executeQuery().next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}