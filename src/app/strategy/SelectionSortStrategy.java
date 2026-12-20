package app.strategy;

import app.model.Student;
import java.util.Comparator;


public class SelectionSortStrategy implements SortStrategy {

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

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(array[j], array[minIndex]) < 0) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                Student temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
            }
        }
    }

    @Override
    public String getName() {
        return "Сортировка выбором";
    }
}
