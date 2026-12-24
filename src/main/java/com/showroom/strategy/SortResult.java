package com.showroom.strategy;

import com.showroom.model.Car;
import java.util.List;

public class SortResult {
    private final String algorithmName;
    private final List<Car> sortedCars;
    private final long executionTimeNs;
    private final long comparisons;

    public SortResult(String algorithmName, List<Car> sortedCars, long executionTimeNs, long comparisons) {
        this.algorithmName = algorithmName;
        this.sortedCars = sortedCars;
        this.executionTimeNs = executionTimeNs;
        this.comparisons = comparisons;
    }

    public String getAlgorithmName() {
        return algorithmName;
    }

    public List<Car> getSortedCars() {
        return sortedCars;
    }

    public long getExecutionTimeNs() {
        return executionTimeNs;
    }

    public double getExecutionTimeMs() {
        return executionTimeNs / 1_000_000.0;
    }

    public long getComparisons() {
        return comparisons;
    }
}
