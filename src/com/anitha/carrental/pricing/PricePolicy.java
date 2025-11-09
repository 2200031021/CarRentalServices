// com/anitha/carrental/pricing/PricePolicy.java
package com.anitha.carrental.pricing;

import com.anitha.carrental.core.Vehicle;

public interface PricePolicy {
    double compute(Vehicle vehicle, int days);
}
