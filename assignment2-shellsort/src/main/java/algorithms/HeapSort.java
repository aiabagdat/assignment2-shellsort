package algorithms;

public class HeapSort {

    // Основной метод для сортировки
    public static void heapSort(int[] arr) {
        int n = arr.length;

        // Строим кучу (перестроение элементов начиная с последнего родительского узла)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Один за другим извлекаем элементы из кучи
        for (int i = n - 1; i > 0; i--) {
            // Перемещаем корень в конец
            swap(arr, 0, i);

            // "Просеиваем" заново
            heapify(arr, i, 0);
        }
    }

    // Метод для восстановления кучи
    private static void heapify(int[] arr, int n, int i) {
        int largest = i; // Инициализируем корень как наибольший элемент
        int left = 2 * i + 1; // Левый потомок
        int right = 2 * i + 2; // Правый потомок

        // Если левый потомок больше корня
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        // Если правый потомок больше, чем наибольший элемент
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // Если наибольший элемент не корень, меняем их местами
        if (largest != i) {
            swap(arr, i, largest);

            // Рекурсивно восстанавливаем кучу
            heapify(arr, n, largest);
        }
    }

    // Метод для обмена элементов
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

