package model;

import enums.FuelType;
import enums.Transmission;
import repository.Identifiable;

import java.util.Objects;
import java.util.UUID;

public final class Car implements Identifiable {
    private final UUID id;
    private final String brand;
    private final String model;
    private final int year;
    private final FuelType fuelType;
    private final Transmission transmission;
    private final double basePrice;

    public Car(String brand, String model, int year, FuelType fuelType, Transmission transmission, double basePrice) {
        this.id = UUID.randomUUID();
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
        this.transmission = transmission;
        this.basePrice = basePrice;
    }

    public UUID getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public FuelType getFuelType() { return fuelType; }
    public Transmission getTransmission() { return transmission; }
    public double getBasePrice() { return basePrice; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        Car car = (Car) o;
        return id.equals(car.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return String.format("%s %s (%d) - %.2f USD [%s, %s]",
                brand, model, year, basePrice, fuelType, transmission);
    }
}
