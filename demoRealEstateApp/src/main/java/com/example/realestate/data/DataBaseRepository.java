package com.example.realestate.data;

import com.example.realestate.model.RealEstate;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataBaseRepository implements Repository {
    private final DataBaseConnector connector;

    // Конструктор: приймає конектор і одразу перевіряє/створює таблицю у файлі
    public DataBaseRepository(DataBaseConnector connector) {
        this.connector = connector;
        createTableIfNotExists();
    }

    // Автоматично створює таблицю в "файлі" БД, якщо її ще немає
    private void createTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS real_estate (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "address VARCHAR(255), " +
                "rooms INT, " +
                "living_area DOUBLE, " +
                "total_area DOUBLE, " +
                "floor INT, " +
                "price DOUBLE, " +
                "owner_phone VARCHAR(50))";
        try (Connection conn = connector.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Виводить усі раніше збережені у файлі дані на екран
    @Override
    public List<RealEstate> getAll() {
        List<RealEstate> list = new ArrayList<>();
        String sql = "SELECT * FROM real_estate";
        try (Connection conn = connector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapResultSetToRealEstate(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Вносить нові дані у файл бази даних
    @Override
    public boolean add(RealEstate estate) {
        String sql = "INSERT INTO real_estate (address, rooms, living_area, total_area, floor, price, owner_phone) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = connector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, estate.getAddress());
            pstmt.setInt(2, estate.getRooms());
            pstmt.setDouble(3, estate.getLivingArea());
            pstmt.setDouble(4, estate.getTotalArea());
            pstmt.setInt(5, estate.getFloor());
            pstmt.setDouble(6, estate.getPrice());
            pstmt.setString(7, estate.getOwnerPhone());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Фільтрація №1: За кількістю кімнат ТА діапазоном цін
    @Override
    public List<RealEstate> getByRoomsAndPriceRange(int rooms, double minPrice, double maxPrice) {
        List<RealEstate> list = new ArrayList<>();
        String sql = "SELECT * FROM real_estate WHERE rooms = ? AND price BETWEEN ? AND ?";
        try (Connection conn = connector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, rooms);
            pstmt.setDouble(2, minPrice);
            pstmt.setDouble(3, maxPrice);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToRealEstate(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Фільтрація №2: За кількістю кімнат ТА орієнтовною площею (загальною або житловою)
    @Override
    public List<RealEstate> getByRoomsAndArea(int rooms, double minArea, boolean searchByTotalArea) {
        List<RealEstate> list = new ArrayList<>();
        // Вибираємо колонку залежно від галочки користувача в інтерфейсі
        String columnName = searchByTotalArea ? "total_area" : "living_area";
        String sql = "SELECT * FROM real_estate WHERE rooms = ? AND " + columnName + " >= ?";

        try (Connection conn = connector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, rooms);
            pstmt.setDouble(2, minArea);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToRealEstate(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Допоміжний метод, який перетворює рядок з бази даних в об'єкт Java
    private RealEstate mapResultSetToRealEstate(ResultSet rs) throws SQLException {
        return new RealEstate(
                rs.getInt("id"),
                rs.getString("address"),
                rs.getInt("rooms"),
                rs.getDouble("living_area"),
                rs.getDouble("total_area"),
                rs.getInt("floor"),
                rs.getDouble("price"),
                rs.getString("owner_phone")
        );
    }
}