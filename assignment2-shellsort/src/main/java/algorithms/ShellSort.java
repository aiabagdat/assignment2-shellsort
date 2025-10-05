package algorithms;

import metrics.PerformanceTracker;  // Импортируем класс PerformanceTracker

public class ShellSort {

    public static void main(String[] args) {
        // Пример массива для сортировки
        Integer[] arr = {5, 2, 9, 1, 5, 6};  // Используем Integer вместо int

        // Вывод массива до сортировки
        System.out.println("Before sorting:");
        printArray(arr);

        // Выполнение сортировки
        shellSort(arr);

        // Вывод массива после сортировки
        System.out.println("After sorting:");
        printArray(arr);

        // Вывод метрик производительности
        System.out.println("Comparisons: " + PerformanceTracker.comparisons);
        System.out.println("Swaps: " + PerformanceTracker.swaps);
    }

    // Метод shellSort с использованием Седжвиковой последовательности
    public static <T extends Comparable<T>> void shellSort(T[] arr) {
        int n = arr.length;

        // Используем Седжвикову последовательность
        int[] gaps = {701, 301, 109, 41, 19, 5, 1};  // Седжвиковы промежутки

        // Сортировка с использованием заданных промежутков
        for (int gap : gaps) {
            for (int i = gap; i < n; i++) {
                T temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap].compareTo(temp) > 0; j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
        }
    }

    // Метод для вывода массива
    public static void printArray(Integer[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
