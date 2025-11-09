// com/anitha/carrental/dao/RentalDao.java
package com.anitha.carrental.dao;

import com.anitha.carrental.config.DbConfig;

import java.sql.*;

public class RentalDao {
    public int createRental(String carId, String customerId, int days, double pricePaid, Connection con) throws Exception {
        String sql = "INSERT INTO rentals (car_id, customer_id, days, price_paid) VALUES (?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, carId);
            ps.setString(2, customerId);
            ps.setInt(3, days);
            ps.setDouble(4, pricePaid);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }
        }
    }

    public boolean markReturned(String carId, Connection con) throws Exception {
        String sql = """
            UPDATE rentals 
               SET returned_at = CURRENT_TIMESTAMP 
             WHERE car_id=? AND returned_at IS NULL
             ORDER BY rented_at DESC
             LIMIT 1
            """;
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, carId);
            return ps.executeUpdate() > 0;
        }
    }
}
