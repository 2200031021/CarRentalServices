package com.anitha.carrental.pricing;

import com.anitha.carrental.core.Vehicle;

public class LoyaltyDecorator implements PricePolicy {

    private final PricePolicy base;
    private final int loyaltyPoints;

    public LoyaltyDecorator(PricePolicy base, int loyaltyPoints) {
        this.base = base;
        this.loyaltyPoints = loyaltyPoints;
    }

    @Override
    public double compute(Vehicle v, int days) {
        double price = base.compute(v, days);
        
        // discount = 1% every 100 points, max 10%
        double discount = Math.min((loyaltyPoints / 100.0) * 0.01, 0.10);

        return price * (1 - discount);
    }
}
