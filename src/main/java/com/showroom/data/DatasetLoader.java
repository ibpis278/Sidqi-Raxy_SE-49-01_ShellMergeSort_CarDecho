package com.showroom.data;

import com.showroom.model.Car;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DatasetLoader {

    private final String csvPath;

    public DatasetLoader(String csvPath) {
        this.csvPath = csvPath;
    }

    public List<Car> loadSample(int n) throws IOException {
        List<Car> allCars = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(this.csvPath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] cols = line.split(",");
                if (cols.length >= 8) {
                    String name = cols[0].trim();
                    int year = Integer.parseInt(cols[1].trim());
                    double price = Double.parseDouble(cols[2].trim());
                    String fuelType = cols[5].trim();
                    String transmission = cols[7].trim();
                    allCars.add(new Car(name, year, price, fuelType, transmission));
                }
            }
        }
        if (n <= 0) {
            return new ArrayList<>();
        }
        int limit = Math.min(n, allCars.size());
        return new ArrayList<>(allCars.subList(0, limit));
    }
}
