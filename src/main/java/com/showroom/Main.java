package com.showroom;

import com.showroom.context.CarSorterContext;
import com.showroom.data.DatasetLoader;
import com.showroom.data.ScenarioBuilder;
import com.showroom.model.Car;
import com.showroom.strategy.MergeSortStrategy;
import com.showroom.strategy.ShellSortStrategy;
import com.showroom.strategy.SortResult;
import com.showroom.strategy.SortStrategy;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String csvPath = "data/car_data.csv";
        DatasetLoader loader = new DatasetLoader(csvPath);
        SortStrategy initialStrategy = new ShellSortStrategy();
        CarSorterContext context = new CarSorterContext(initialStrategy);
        ScenarioBuilder scenarioBuilder = new ScenarioBuilder();

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== SHOWROOM CAR SORTING CLI (CARDEKHO) ===");
                System.out.println("1. Urutkan data mobil berdasarkan tahun produksi (year)");
                System.out.println("0. Keluar");
                System.out.print("Pilih menu: ");

                String choice = scanner.nextLine().trim();
                if ("0".equals(choice)) {
                    System.out.println("Program selesai.");
                    break;
                }
                if (!"1".equals(choice)) {
                    System.out.println("Pilihan tidak valid.");
                    continue;
                }

                System.out.print("Masukkan ukuran data n (misal 100 - 1000): ");
                int n = Integer.parseInt(scanner.nextLine().trim());

                System.out.println("Pilih skenario: 1) Best Case  2) Average Case  3) Worst Case");
                System.out.print("Skenario: ");
                String scenarioChoice = scanner.nextLine().trim();

                System.out.println("Pilih algoritma: 1) Shell Sort (Iterative)  2) Merge Sort (Recursive)");
                System.out.print("Algoritma: ");
                String algoChoice = scanner.nextLine().trim();

                if ("1".equals(algoChoice)) {
                    context.setStrategy(new ShellSortStrategy());
                } else if ("2".equals(algoChoice)) {
                    context.setStrategy(new MergeSortStrategy());
                } else {
                    System.out.println("Pilihan algoritma tidak valid.");
                    continue;
                }

                List<Car> sampled = loader.loadSample(n);
                List<Car> prepared;
                String scenarioName;

                switch (scenarioChoice) {
                    case "1":
                        prepared = scenarioBuilder.buildBestCase(sampled);
                        scenarioName = "Best Case";
                        break;
                    case "2":
                        prepared = scenarioBuilder.buildAverageCase(sampled);
                        scenarioName = "Average Case";
                        break;
                    case "3":
                        prepared = scenarioBuilder.buildWorstCase(sampled);
                        scenarioName = "Worst Case";
                        break;
                    default:
                        System.out.println("Pilihan skenario tidak valid.");
                        continue;
                }

                SortResult result = context.executeSort(prepared, true);
                System.out.println("\n--- HASIL SORTING ---");
                System.out.println("Algoritma      : " + result.getAlgorithmName());
                System.out.println("Skenario       : " + scenarioName);
                System.out.println("Ukuran n       : " + n);
                System.out.println("Waktu (ns)     : " + result.getExecutionTimeNs());
                System.out.println("Perbandingan   : " + result.getComparisons());
                System.out.println("Contoh 5 teratas:");
                result.getSortedCars().stream().limit(5).forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan saat menjalankan program: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
