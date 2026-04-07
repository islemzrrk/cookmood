package org.example.data;

import org.example.dao.DatabaseConnection;

import java.sql.Connection;
import java.sql.Statement;

public class DataSeeder {

    public static void seed() {

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // ✅ Création de la table recettes
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS recettes (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nom TEXT,
                    mood TEXT,
                    weather TEXT,
                    ingredients TEXT,
                    instructions TEXT,
                    type TEXT,
                    alcool INTEGER
                )
            """);

            System.out.println("✅ Table recettes prête");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}