package ru.t1.education;

import java.util.Stack;

public final class QuickSort {
    public static void quickSort(int[] arr) {
        // Проверяем, что массив не пустой и имеет более одного элемента
        if (arr == null || arr.length < 2) {
            return; // Ничего не делаем
        }

        // Создаем стек для хранения границ подмассивов
        Stack<int[]> stack = new Stack<>();
        // Добавляем начальные границы всего массива
        stack.push(new int[]{0, arr.length - 1});

        // Пока стек не пуст
        while (!stack.isEmpty()) {
            // Извлекаем границы текущего подмассива
            int[] bounds = stack.pop();
            int left = bounds[0];
            int right = bounds[1];

            // Проводим разбиение массива и получаем индекс опорного элемента
            int pivotIndex = partition(arr, left, right);

            // Если есть элементы слева от опорного элемента, добавляем их в стек
            if (pivotIndex - 1 > left) {
                stack.push(new int[]{left, pivotIndex - 1});
            }
            // Если есть элементы справа от опорного элемента, добавляем их в стек
            if (pivotIndex + 1 < right) {
                stack.push(new int[]{pivotIndex + 1, right});
            }
        }
    }

    // Метод для разбиения массива
    private static int partition(int[] arr, int left, int right) {
        // Выбираем опорный элемент (в данном случае - последний элемент)
        int pivot = arr[right];
        int i = left - 1; // Индекс меньшего элемента

        // Проходим по всем элементам от left до right
        for (int j = left; j < right; j++) {
            // Если текущий элемент меньше или равен опорному
            if (arr[j] <= pivot) {
                i++; // Увеличиваем индекс меньшего элемента
                // Меняем местами элементы
                swap(arr, i, j);
            }
        }
        // Меняем местами опорный элемент с элементом, который стоит после последнего меньшего
        swap(arr, i + 1, right);
        // Возвращаем индекс опорного элемента
        return i + 1;
    }

    // Метод для обмена двух элементов массива
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
