package algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SortingAlgorithmsTest {

    // Тестируем уже отсортированный массив, чтобы убедиться, что алгоритм не нарушит порядок
    @Test
    public void testSortedArray() {
        Integer[] arr = {1, 2, 3, 4, 5};  // Используем Integer вместо int для универсальности
        ShellSort.shellSort(arr);  // Применяем сортировку
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, arr);  // Проверяем, что результат тот же
    }

    // Тестируем массив, отсортированный в обратном порядке, чтобы убедиться, что сортировка правильно работает на обратных данных
    @Test
    public void testReverseSortedArray() {
        Integer[] arr = {5, 4, 3, 2, 1};  // Обратный порядок для проверки алгоритма
        ShellSort.shellSort(arr);  // Применяем сортировку
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, arr);  // Проверяем, что результат отсортирован
    }

    // Тестируем массив с повторяющимися элементами, чтобы убедиться, что сортировка их правильно обрабатывает
    @Test
    public void testArrayWithDuplicates() {
        Integer[] arr = {5, 3, 5, 2, 5};  // Повторяющиеся элементы для проверки сортировки
        ShellSort.shellSort(arr);  // Применяем сортировку
        assertArrayEquals(new Integer[]{2, 3, 5, 5, 5}, arr);  // Проверяем, что все элементы отсортированы
    }

    // Тестируем пустой массив, чтобы убедиться, что алгоритм не ломается на пустых данных
    @Test
    public void testEmptyArray() {
        Integer[] arr = {};  // Пустой массив для проверки
        ShellSort.shellSort(arr);  // Применяем сортировку
        assertArrayEquals(new Integer[]{}, arr);  // Проверяем, что результат пуст
    }

    // Тестируем массив с одним элементом, чтобы убедиться, что алгоритм работает корректно на минимальном входе
    @Test
    public void testSingleElementArray() {
        Integer[] arr = {42};  // Массив с одним элементом
        ShellSort.shellSort(arr);  // Применяем сортировку
        assertArrayEquals(new Integer[]{42}, arr);  // Проверяем, что результат тот же
    }

    // Тестируем массив с отрицательными числами, чтобы убедиться, что алгоритм правильно обрабатывает их
    @Test
    public void testArrayWithNegativeNumbers() {
        Integer[] arr = {-1, -3, 2, 5, -4};  // Массив с отрицательными числами для проверки
        ShellSort.shellSort(arr);  // Применяем сортировку
        assertArrayEquals(new Integer[]{-4, -3, -1, 2, 5}, arr);  // Проверяем, что результат правильно отсортирован
    }

    // Тестируем массив с большим количеством элементов (10000), чтобы проверить производительность алгоритма
    @Test
    public void testLargeArray() {
        Integer[] arr = new Integer[10000];  // Большой массив для тестирования производительности
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int) (Math.random() * 10000);  // Заполняем массив случайными числами
        }
        ShellSort.shellSort(arr);  // Применяем сортировку
        // Проверяем, что все элементы отсортированы
        for (int i = 1; i < arr.length; i++) {
            assertTrue(arr[i - 1] <= arr[i]);  // Элементы должны быть отсортированы
        }
    }

    // Тестируем сортировку строк, чтобы проверить универсальность алгоритма
    @Test
    public void testStringArray() {
        String[] arr = {"apple", "orange", "banana", "grape"};  // Массив строк
        ShellSort.shellSort(arr);  // Применяем сортировку
        assertArrayEquals(new String[]{"apple", "banana", "grape", "orange"}, arr);  // Проверяем, что строки отсортированы
    }

    // Тестируем HeapSort, чтобы убедиться, что алгоритм правильно сортирует массив целых чисел
    @Test
    public void testHeapSort() {
        int[] arr = {5, 2, 9, 1, 5, 6};  // Исходный массив
        HeapSort.heapSort(arr);  // Применяем HeapSort
        assertArrayEquals(new int[]{1, 2, 5, 5, 6, 9}, arr);  // Проверяем, что результат отсортирован
    }
}
