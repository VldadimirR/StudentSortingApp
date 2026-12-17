package app.inputData;

import app.model.Student;

import java.util.Random;

public class RandomDataGenerator implements DataReader {
    private static final int MIN_GROUPNUMBER = 1;
    private static final int MAX_GROUPNUMBER = 10;
    private static final double MIN_AVERAGEGRADE = 2.0;
    private static final double MAX_AVERAGEGRADE = 5.0;
    private static final int MAX_RECORDBOOK = 10000;

    private final Random random = new Random();

    @Override
    public Student[] read(int length) {

        Student[] students = new Student[length];

        for (int i = 0; i < length; i++) {
            int groupNunber = random.nextInt(MAX_GROUPNUMBER - MIN_GROUPNUMBER + 1) + MIN_GROUPNUMBER;
            double averageGrade = Math.round((MIN_AVERAGEGRADE + (MAX_AVERAGEGRADE - MIN_AVERAGEGRADE) * random.nextDouble()) * 100.0) /100.0;
            String recordBook = generateRecordBook();

            students[i] = new Student.Builder()
                    .groupNumber(groupNunber)
                    .averageGrade(averageGrade)
                    .recordBook(recordBook)
                    .build();

            // добавить ВАЛИДАТОР !!!
        }
        return students;
    }

    String generateRecordBook() {
        int number = random.nextInt(MAX_RECORDBOOK);
        return String.format("%04d", number);
    }
}
