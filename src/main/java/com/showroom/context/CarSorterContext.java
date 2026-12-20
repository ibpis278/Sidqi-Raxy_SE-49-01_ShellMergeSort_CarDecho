package com.showroom.context;

import com.showroom.model.Car;
import com.showroom.strategy.SortResult;
import com.showroom.strategy.SortStrategy;
import java.util.List;

public class CarSorterContext {
    private SortStrategy strategy;

    public CarSorterContext(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public String getActiveStrategyName() {
        return strategy.getName();
    }

    public SortResult executeSort(List<Car> cars, boolean newestFirst) {
        return strategy.sortByYear(cars, newestFirst);
    }
}
