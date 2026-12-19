package app.strategy;

import app.model.Student;
import java.util.Comparator;
import java.util.concurrent.ThreadLocalRandom;


public class QuickSortStrategy implements SortStrategy {

    @Override
    public void sort(Student[] array, Comparator<Student> comparator) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        if (comparator == null) {
            throw new IllegalArgumentException("Компаратор не должен быть пустым");
        }

        System.out.println("\n--- Исходный массив ---");
        for (Student s : array) {
            System.out.println(s);
        }

        if (array.length < 2) {
            return;
        }

        quickSort(array, 0, array.length - 1, comparator);
    }

    private void quickSort(Student[] array, int low, int high, Comparator<Student> comparator) {
        if (low >= high) {
            return;
        }

        int pivotIndex = partition(array, low, high, comparator);
        quickSort(array, low, pivotIndex - 1, comparator);
        quickSort(array, pivotIndex + 1, high, comparator);
    }

    private int partition(Student[] array, int low, int high, Comparator<Student> comparator) {
        int pivotIndex = ThreadLocalRandom.current().nextInt(low, high + 1);
        Student pivot = array[pivotIndex];
        swap(array, pivotIndex, high);
        int i = low;

        for (int j = low; j < high; j++) {
            if (comparator.compare(array[j], pivot) < 0) {
                swap(array, i, j);
                i++;
            }
        }

        swap(array, i, high);
        return i;
    }

    private void swap(Student[] array, int i, int j) {
        Student temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    @Override
    public String getName() {
        return "Быстрая сортировка (QuickSort)";
    }
}
