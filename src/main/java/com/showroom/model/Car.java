package com.showroom.model;

public class Car {
    private final String name;
    private final int year;
    private final double sellingPrice;
    private final String fuel;
    private final String transmission;

    public Car(String name, int year, double sellingPrice, String fuel, String transmission) {
        this.name = name;
        this.year = year;
        this.sellingPrice = sellingPrice;
        this.fuel = fuel;
        this.transmission = transmission;
    }

    public String getName() {
        return name;
    }

    public int getYear() {
        return year;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public String getFuel() {
        return fuel;
    }

    public String getTransmission() {
        return transmission;
    }

    @Override
    public String toString() {
        return String.format("Year: %d | %-28s | Fuel: %-8s | Trans: %-9s | Price: %.2f",
                year, name, fuel, transmission, sellingPrice);
    }
}
