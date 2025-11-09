// com/anitha/carrental/core/ElectricCar.java
package com.anitha.carrental.core;

public class ElectricCar extends Car {
    private final int batteryRangeKm;

    public ElectricCar(String id, String brand, String model, double basePricePerDay, boolean available, int batteryRangeKm) {
        super(id, brand, model, basePricePerDay, available, CarType.ELECTRIC);
        this.batteryRangeKm = batteryRangeKm;
    }

    public int getBatteryRangeKm() { return batteryRangeKm; }

    @Override
    public double typeMultiplier() {
        // Example: slight premium but discount if great range
        double base = 1.1;
        if (batteryRangeKm >= 300) base -= 0.05;
        return base;
    }
}
