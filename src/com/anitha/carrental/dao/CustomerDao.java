// com/anitha/carrental/dao/CustomerDao.java
package com.anitha.carrental.dao;

import com.anitha.carrental.config.DbConfig;
import java.sql.*;

public class CustomerDao {
    public void insert(String id, String name) {
        String sql = "INSERT INTO customers (id, name, loyalty_points) VALUES (?,?,0)";
        try (Connection con = DbConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.setString(2, name);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("insert customer failed", e);
        }
    }

    public boolean exists(String id) {
        String sql = "SELECT 1 FROM customers WHERE id=?";
        try (Connection con = DbConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        } catch (Exception e) {
            throw new RuntimeException("exists customer failed", e);
        }
    }

    public int getLoyalty(String id) {
        String sql = "SELECT loyalty_points FROM customers WHERE id=?";
        try (Connection con = DbConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (Exception e) {
            throw new RuntimeException("getLoyalty failed", e);
        }
    }

    public void addLoyalty(String id, int points, Connection con) throws Exception {
        String sql = "UPDATE customers SET loyalty_points = loyalty_points + ? WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, points);
            ps.setString(2, id);
            ps.executeUpdate();
        }
    }
}
