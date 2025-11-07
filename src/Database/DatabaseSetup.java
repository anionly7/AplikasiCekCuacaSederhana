/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {

    public static void main(String[] args) {
        // SQL untuk membuat tabel kota favorit
        String sqlKotaFavorit = "CREATE TABLE IF NOT EXISTS kota_favorite ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nama_kota TEXT NOT NULL"
                + ");";

        String sqlRiwayat = "CREATE TABLE IF NOT EXISTS riwayat_cuaca ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "kota TEXT NOT NULL, "
                + "kondisi TEXT NOT NULL, "
                + "suhu TEXT NOT NULL, "
                + "kelembapan TEXT NOT NULL, "
                + "angin TEXT NOT NULL"
                + ");";

        try (Connection conn = DatabaseConnection.getConnection(); Statement stmt = conn.createStatement()) {

            stmt.execute(sqlKotaFavorit);
            stmt.execute(sqlRiwayat);
            System.out.println("Tabel 'kota_favorite' dan 'Riwayat' berhasil dibuat atau sudah ada.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
