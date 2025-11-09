// com/anitha/carrental/core/Vehicle.java
package com.anitha.carrental.core;

public abstract class Vehicle {
    // Encapsulation: private fields with getters
    private final String id;
    private final String brand;
    private final String model;
    private final double basePricePerDay;
    private boolean available;

    protected Vehicle(String id, String brand, String model, double basePricePerDay, boolean available) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
        this.available = available;
    }

    // Abstraction: subclasses implement type-specific descriptor
    public abstract CarType getType();

    // Polymorphism hook for pricing modifiers (can override)
    public double typeMultiplier() {
        return 1.0;
    }

    // Encapsulation: getters only where needed
    public String getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getBasePricePerDay() { return basePricePerDay; }
    public boolean isAvailable() { return available; }
    public void markRented() { this.available = false; }
    public void markReturned() { this.available = true; }
}
