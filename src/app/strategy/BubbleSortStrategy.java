package app.strategy;

import app.model.Student;
import java.util.Comparator;


public class BubbleSortStrategy implements SortStrategy {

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
            boolean flag = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (comparator.compare(array[j], array[j + 1]) > 0) {
                    Student temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    flag = true;
                }
            }

            if (!flag) {
                break;
            }
        }
    }

    @Override
    public String getName() {
        return "Пузырьковая сортировка";
    }
}
