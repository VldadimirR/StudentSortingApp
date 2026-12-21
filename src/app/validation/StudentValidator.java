package app.validation;

import app.model.Student;

import java.util.Objects;

public final  class StudentValidator {

    private StudentValidator() {}

    public static void validate(int groupNumber, double averageGrade, String recordBook) {
        validateGroupNumber(groupNumber);
        validateAverageGrade(averageGrade);
        validateRecordBook(recordBook);
    }

    public static void validate(Student student){
        Objects.requireNonNull(student, "Student не должен быть null");

        validate(student.getGroupNumber(),
                 student.getAverageGrade(),
                 student.getRecordBook());
    }


    public static void validateGroupNumber(int groupNumber) {
        if (groupNumber < 1 || groupNumber > 9999) {
            throw new IllegalArgumentException(
                    "номер группы не может быть меньше 1 и больше 9999");
        }
    }

    public static void validateAverageGrade(double averageGrade) {
        if (!(averageGrade >= 2 && averageGrade <= 5)) {
            throw new IllegalArgumentException(
                    "средний балл не может быть ниже 2 или больше 5");
        }
    }

    public static void validateRecordBook(String recordBook) {
        if (recordBook == null || !recordBook.matches("\\d{4}")) {
            throw new IllegalArgumentException(
                    "Номер зачётной книжки должен состоять ровно из 4 цифр");
        }
    }



}