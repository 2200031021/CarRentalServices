// com/anitha/carrental/core/Car.java
package com.anitha.carrental.core;

public class Car extends Vehicle {
    private final CarType type;

    public Car(String id, String brand, String model, double basePricePerDay, boolean available, CarType type) {
        super(id, brand, model, basePricePerDay, available);
        this.type = type;
    }

    @Override
    public CarType getType() {
        return type;
    }

    // Different classes can override multipliers if needed
    @Override
    public double typeMultiplier() {
        return switch (type) {
            case SEDAN -> 1.0;
            case SUV -> 1.25;
            case LUXURY -> 2.0;
            case ELECTRIC -> 1.1; // handled by ElectricCar as well
        };
    }
}
