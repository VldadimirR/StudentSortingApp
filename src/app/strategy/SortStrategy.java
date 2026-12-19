package app.strategy;

import app.model.Student;
import java.util.Comparator;


public interface SortStrategy {

    void sort(Student[] array, Comparator<Student> comparator);

    String getName();
}
