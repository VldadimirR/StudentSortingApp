package app.strategy;

import app.model.Student;
import java.util.Comparator;


public class InsertionSortStrategy implements SortStrategy {

    @Override
    public void sort(Student[] array, Comparator<Student> comparator) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        if (comparator == null) {
            throw new IllegalArgumentException("Компаратор не должен быть пустым");
        }

        int n = array.length;
        System.out.println("\n--- Исходный массив ---");

        for (Student s : array) {
            System.out.println(s);
        }

        for (int i = 1; i < n; i++) {
            Student key = array[i];
            int j = i - 1;

            while (j >= 0 && comparator.compare(array[j], key) > 0) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key;
        }
    }

    @Override
    public String getName() {
        return "Сортировка вставками";
    }
}
