package metrics;

public class PerformanceTracker {
    public static int comparisons = 0;
    public static int swaps = 0;

    // Метод для сброса метрик
    public static void reset() {
        comparisons = 0;
        swaps = 0;
    }

    // Метод для увеличения счетчика сравнений
    public static void incrementComparisons() {
        comparisons++;
    }

    // Метод для увеличения счетчика обменов
    public static void incrementSwaps() {
        swaps++;
    }
}
