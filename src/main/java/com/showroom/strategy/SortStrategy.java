package com.showroom.strategy;

import com.showroom.model.Car;
import java.util.List;

public interface SortStrategy {
    String getName();

    SortResult sortByYear(List<Car> cars, boolean newestFirst);
}
