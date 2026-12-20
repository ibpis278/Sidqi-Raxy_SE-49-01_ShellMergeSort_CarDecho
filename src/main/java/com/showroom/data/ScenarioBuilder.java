package com.showroom.data;

import com.showroom.model.Car;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class ScenarioBuilder {

    public List<Car> buildBestCase(List<Car> source) {
        List<Car> copy = new ArrayList<>(source);
        copy.sort(Comparator.comparingInt(Car::getYear));
        return copy;
    }

    public List<Car> buildAverageCase(List<Car> source) {
        List<Car> copy = new ArrayList<>(source);
        Collections.shuffle(copy, new Random(42));
        return copy;
    }

    public List<Car> buildWorstCase(List<Car> source) {
        List<Car> copy = new ArrayList<>(source);
        copy.sort(Comparator.comparingInt(Car::getYear).reversed());
        return copy;
    }
}
