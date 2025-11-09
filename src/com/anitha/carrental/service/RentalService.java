// com/anitha/carrental/service/RentalService.java
package com.anitha.carrental.service;

import com.anitha.carrental.config.DbConfig;
import com.anitha.carrental.core.Vehicle;
import com.anitha.carrental.dao.CarDao;
import com.anitha.carrental.dao.CustomerDao;
import com.anitha.carrental.dao.RentalDao;
import com.anitha.carrental.pricing.*;

import java.sql.Connection;

public class RentalService {
    private final CarDao carDao = new CarDao();
    private final CustomerDao customerDao = new CustomerDao();
    private final RentalDao rentalDao = new RentalDao();

    // Polymorphic pricing pipeline
    private PricePolicy pricingFor(String customerId) {
        PricePolicy base = new StandardPricePolicy();
        base = new WeekendSurgePolicy(base);
        int loyalty = customerDao.getLoyalty(customerId);
        base = new LoyaltyDecorator(base, loyalty);
        return base;
    }

    public double quotePrice(String carId, String customerId, int days) {
        Vehicle v = carDao.findById(carId);
        if (v == null || !v.isAvailable()) throw new IllegalStateException("Car not available");
        return pricingFor(customerId).compute(v, days);
    }

    public void ensureCustomer(String customerId, String name) {
        if (!customerDao.exists(customerId)) {
            customerDao.insert(customerId, name);
        }
    }

    public int rent(String carId, String customerId, String customerName, int days) {
        try (Connection con = DbConfig.getConnection()) {
            con.setAutoCommit(false);
            ensureCustomer(customerId, customerName);

            Vehicle v = carDao.findById(carId);
            if (v == null || !v.isAvailable()) throw new IllegalStateException("Car not available");

            double price = pricingFor(customerId).compute(v, days);
            int rentalId = rentalDao.createRental(carId, customerId, days, price, con);
            carDao.updateAvailability(carId, false, con);
            // earn 10 points/day
            new CustomerDao().addLoyalty(customerId, 10 * days, con);

            con.commit();
            return rentalId;
        } catch (Exception e) {
            throw new RuntimeException("Rent failed", e);
        }
    }

    public void returnCar(String carId) {
        try (Connection con = DbConfig.getConnection()) {
            con.setAutoCommit(false);
            boolean ok = rentalDao.markReturned(carId, con);
            if (!ok) throw new IllegalStateException("Rental not found");
            carDao.updateAvailability(carId, true, con);
            con.commit();
        } catch (Exception e) {
            throw new RuntimeException("Return failed", e);
        }
    }
}
