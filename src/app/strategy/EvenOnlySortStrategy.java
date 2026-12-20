package app.strategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;
import app.model.Student;


public class EvenOnlySortStrategy implements SortStrategy {

    private final SortStrategy delegate;
    private final ToIntFunction<Student> fieldExtractor;

    public EvenOnlySortStrategy(SortStrategy delegate, ToIntFunction<Student> fieldExtractor) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate не должен быть пустым");
        }

        if (fieldExtractor == null) {
            throw new IllegalArgumentException("fieldExtractor не должен быть пустым");
        }

        this.delegate = delegate;
        this.fieldExtractor = fieldExtractor;
    }

    @Override
    public void sort(Student[] array, Comparator<Student> comparator) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        if (comparator == null) {
            throw new IllegalArgumentException("Компаратор не должен быть пустым");
        }

        List<Integer> evenIndices = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if (fieldExtractor.applyAsInt(array[i]) % 2 == 0) {
                evenIndices.add(i);
            }
        }

        if (evenIndices.size() < 2) {
            return;
        }

        Student[] evenArray = new Student[evenIndices.size()];
        for (int k = 0; k < evenIndices.size(); k++) {
            evenArray[k] = array[evenIndices.get(k)];
        }

        delegate.sort(evenArray, comparator);

        for (int k = 0; k < evenIndices.size(); k++) {
            array[evenIndices.get(k)] = evenArray[k];
        }
    }

    @Override
    public String getName() {
        return delegate.getName() + " (только чётные)";
    }
}