package cli;

import algorithms.HeapSort;  // Импортируем класс HeapSort
import metrics.PerformanceTracker;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000, 100000}; // Размеры входных данных

        for (int size : sizes) {
            // Генерация случайного массива для каждого размера
            int[] arr = generateRandomArray(size);
            PerformanceTracker.reset(); // Сбросим счетчики перед каждым запуском

            // Засекаем время начала сортировки
            long startTime = System.nanoTime();
            HeapSort.heapSort(arr); // Сортировка массива с использованием Heap Sort
            long endTime = System.nanoTime();

            // Вычисляем продолжительность выполнения и выводим результаты
            long duration = endTime - startTime;
            System.out.println("Размер массива: " + size + " Время сортировки: " + duration + " нс");
            System.out.println("Количество сравнений: " + PerformanceTracker.comparisons);
            System.out.println("Количество обменов: " + PerformanceTracker.swaps);
        }
    }

    // Метод для генерации случайного массива
    private static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        // Заполняем массив случайными числами от 0 до 99
        for (int i = 0; i < size; i++) {
            arr[i] = (int)(Math.random() * 100);
        }
        return arr;
    }
}
