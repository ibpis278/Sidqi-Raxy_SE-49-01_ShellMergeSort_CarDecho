package com.showroom.strategy;

import com.showroom.model.Car;
import java.util.ArrayList;
import java.util.List;

public class ShellSortStrategy implements SortStrategy {

    @Override
    public String getName() {
        return "Shell Sort (Iterative)";
    }

    @Override
    public SortResult sortByYear(List<Car> cars, boolean newestFirst) {
        List<Car> arr = new ArrayList<>(cars);
        int n = arr.size();
        long comparisons = 0;

        long startTime = System.nanoTime();

        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Car temp = arr.get(i);
                int j = i;

                while (j >= gap) {
                    comparisons++;
                    boolean shouldShift = newestFirst
                            ? arr.get(j - gap).getYear() < temp.getYear()
                            : arr.get(j - gap).getYear() > temp.getYear();

                    if (shouldShift) {
                        arr.set(j, arr.get(j - gap));
                        j -= gap;
                    } else {
                        break;
                    }
                }
                arr.set(j, temp);
            }
        }

        long endTime = System.nanoTime();
        return new SortResult(getName(), arr, endTime - startTime, comparisons);
    }
}
