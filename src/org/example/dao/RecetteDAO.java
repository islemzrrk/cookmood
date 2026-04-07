package org.example.dao;

import org.example.model.Mood;
import org.example.model.Recette;
import org.example.model.Weather;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecetteDAO {

    // ─── CREATE ──────────────────────────────────────────────────────────────

    public boolean save(Recette r) {
        String sql = """
            INSERT INTO recettes (name, mood, weather, ingredients, instructions, type, alcool)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, r.getName());
            ps.setString(2, r.getMood().name());
            ps.setString(3, r.getWeather().name());
            ps.setString(4, r.getIngredientsRaw());
            ps.setString(5, r.getInstructions());
            ps.setString(6, r.getType());
            ps.setInt(7, r.isAlcool() ? 1 : 0);
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) r.setId(keys.getInt(1));
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ─── READ ─────────────────────────────────────────────────────────────────

    public List<Recette> findAll() {
        List<Recette> list = new ArrayList<>();
        String sql = "SELECT * FROM recettes ORDER BY name";
        try (Connection con = DatabaseConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) list.add(map(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Recette findById(int id) {
        String sql = "SELECT * FROM recettes WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Recette> findByMoodAndWeather(Mood mood, Weather weather) {
        List<Recette> list = new ArrayList<>();
        String sql = "SELECT * FROM recettes WHERE mood = ? AND weather = ? ORDER BY name";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mood.name());
            ps.setString(2, weather.name());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Recette> search(String query) {
        List<Recette> list = new ArrayList<>();
        String sql = "SELECT * FROM recettes WHERE name LIKE ? OR ingredients LIKE ? ORDER BY name";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String q = "%" + query + "%";
            ps.setString(1, q);
            ps.setString(2, q);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ─── UPDATE ───────────────────────────────────────────────────────────────

    public boolean update(Recette r) {
        String sql = """
            UPDATE recettes SET name=?, mood=?, weather=?, ingredients=?,
                                instructions=?, type=?, alcool=?
            WHERE id=?
        """;
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, r.getName());
            ps.setString(2, r.getMood().name());
            ps.setString(3, r.getWeather().name());
            ps.setString(4, r.getIngredientsRaw());
            ps.setString(5, r.getInstructions());
            ps.setString(6, r.getType());
            ps.setInt(7, r.isAlcool() ? 1 : 0);
            ps.setInt(8, r.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────

    public boolean delete(int id) {
        String sql = "DELETE FROM recettes WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ─── Mapping ResultSet → Recette ──────────────────────────────────────────

    private Recette map(ResultSet rs) throws SQLException {
        return new Recette(
                rs.getInt("id"),
                rs.getString("name"),
                Mood.valueOf(rs.getString("mood")),
                Weather.valueOf(rs.getString("weather")),
                rs.getString("ingredients"),
                rs.getString("instructions"),
                rs.getString("type"),
                rs.getInt("alcool") == 1
        );
    }
}