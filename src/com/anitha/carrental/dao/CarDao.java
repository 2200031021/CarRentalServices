// com/anitha/carrental/dao/CarDao.java
package com.anitha.carrental.dao;

import com.anitha.carrental.config.DbConfig;
import com.anitha.carrental.core.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarDao {
    public List<Vehicle> listAvailable() {
        String sql = "SELECT * FROM cars WHERE is_available=1";
        List<Vehicle> list = new ArrayList<>();
        try (Connection con = DbConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (Exception e) {
            throw new RuntimeException("listAvailable failed", e);
        }
    }

    public Vehicle findById(String id) {
        String sql = "SELECT * FROM cars WHERE id=?";
        try (Connection con = DbConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        } catch (Exception e) {
            throw new RuntimeException("findById failed", e);
        }
    }

    public void updateAvailability(String id, boolean available, Connection con) throws Exception {
        String sql = "UPDATE cars SET is_available=? WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBoolean(1, available);
            ps.setString(2, id);
            ps.executeUpdate();
        }
    }

    private Vehicle mapRow(ResultSet rs) throws Exception {
        String id = rs.getString("id");
        String brand = rs.getString("brand");
        String model = rs.getString("model");
        double price = rs.getDouble("base_price_per_day");
        boolean avail = rs.getBoolean("is_available");
        CarType type = CarType.valueOf(rs.getString("type"));
        Integer range = (Integer) rs.getObject("battery_range_km");

        if (type == CarType.ELECTRIC) {
            return new ElectricCar(id, brand, model, price, avail, range == null ? 0 : range);
        } else {
            return new Car(id, brand, model, price, avail, type);
        }
    }
}
