package com.showroom.strategy;

import com.showroom.model.Car;
import java.util.ArrayList;
import java.util.List;

public class MergeSortStrategy implements SortStrategy {

    private long comparisons;

    @Override
    public String getName() {
        return "Merge Sort (Recursive)";
    }

    @Override
    public SortResult sortByYear(List<Car> cars, boolean newestFirst) {
        List<Car> arr = new ArrayList<>(cars);
        comparisons = 0;

        long startTime = System.nanoTime();
        if (arr.size() > 1) {
            mergeSortRecursive(arr, 0, arr.size() - 1, newestFirst);
        }
        long endTime = System.nanoTime();

        return new SortResult(getName(), arr, endTime - startTime, comparisons);
    }

    private void mergeSortRecursive(List<Car> arr, int left, int right, boolean newestFirst) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;
        mergeSortRecursive(arr, left, mid, newestFirst);
        mergeSortRecursive(arr, mid + 1, right, newestFirst);
        merge(arr, left, mid, right, newestFirst);
    }

    private void merge(List<Car> arr, int left, int mid, int right, boolean newestFirst) {
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        List<Car> leftList = new ArrayList<>(leftSize);
        List<Car> rightList = new ArrayList<>(rightSize);

        for (int i = 0; i < leftSize; i++) {
            leftList.add(arr.get(left + i));
        }
        for (int j = 0; j < rightSize; j++) {
            rightList.add(arr.get(mid + 1 + j));
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < leftSize && j < rightSize) {
            comparisons++;
            boolean takeLeft = newestFirst
                    ? leftList.get(i).getYear() >= rightList.get(j).getYear()
                    : leftList.get(i).getYear() <= rightList.get(j).getYear();

            if (takeLeft) {
                arr.set(k, leftList.get(i));
                i++;
            } else {
                arr.set(k, rightList.get(j));
                j++;
            }
            k++;
        }

        while (i < leftSize) {
            arr.set(k, leftList.get(i));
            i++;
            k++;
        }

        while (j < rightSize) {
            arr.set(k, rightList.get(j));
            j++;
            k++;
        }
    }
}
