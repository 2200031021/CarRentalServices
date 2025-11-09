// com/anitha/carrental/pricing/StandardPricePolicy.java
package com.anitha.carrental.pricing;

import com.anitha.carrental.core.Vehicle;

public class StandardPricePolicy implements PricePolicy {
    @Override
    public double compute(Vehicle v, int days) {
        return v.getBasePricePerDay() * v.typeMultiplier() * days;
    }
}
