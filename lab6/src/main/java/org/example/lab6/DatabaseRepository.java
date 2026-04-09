package org.example.lab6;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseRepository {
    // База даних буде збережена у файлі tours_db.mv.db у головній папці проєкту
    private static final String DB_URL = "jdbc:h2:./tours_db";
    private static final String USER = "sa";
    private static final String PASS = "";

    public DatabaseRepository() {
        // Створюємо таблицю, якщо її ще немає
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS tours (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "client_name VARCHAR(255), " +
                    "tour_name VARCHAR(255), " +
                    "duration INT, " +
                    "cost DOUBLE, " +
                    "is_paid BOOLEAN)";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addTour(String client, String tour, int duration, double cost, boolean isPaid) {
        String sql = "INSERT INTO tours (client_name, tour_name, duration, cost, is_paid) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, client);
            pstmt.setString(2, tour);
            pstmt.setInt(3, duration);
            pstmt.setDouble(4, cost);
            pstmt.setBoolean(5, isPaid);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<TourRecord> getAllTours() {
        return fetchTours("SELECT * FROM tours");
    }

    public List<TourRecord> searchToursByName(String tourName) {
        return fetchTours("SELECT * FROM tours WHERE LOWER(tour_name) = LOWER('" + tourName + "')");
    }

    private List<TourRecord> fetchTours(String query) {
        List<TourRecord> list = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                list.add(new TourRecord(
                        rs.getInt("id"),
                        rs.getString("client_name"),
                        rs.getString("tour_name"),
                        rs.getInt("duration"),
                        rs.getDouble("cost"),
                        rs.getBoolean("is_paid")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}