package app.model;

import app.validation.StudentValidator;

import java.util.Objects;

public class Student {

    private final int groupNumber;
    private final double averageGrade;
    private final String recordBook;



    private Student(Builder builder) {
        groupNumber = builder.groupNumber;
        averageGrade = builder.averageGrade;
        recordBook = builder.recordBook;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getGroupNumber() {
        return groupNumber;
    }

    public double getAverageGrade() {
        return averageGrade;
    }

    public String getRecordBook() {
        return recordBook;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student s)) return false;
        return groupNumber == s.groupNumber
                && Double.compare(averageGrade, s.averageGrade) == 0
                && recordBook.equals(s.recordBook);
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupNumber, averageGrade, recordBook);
    }

    @Override
    public String toString() {
        return groupNumber + ";" + averageGrade + ";" + recordBook;
    }

    public static class Builder{

        private int groupNumber;
        private double averageGrade;
        private String recordBook;

        public Builder groupNumber(int value) {
            groupNumber = value;
            return this;
        }

        public Builder averageGrade(double value) {
            averageGrade = value;
            return this;
        }

        public Builder recordBook(String value) {
            recordBook = value;
            return this;
        }

        public Student build() {
            StudentValidator.validate(groupNumber,averageGrade,recordBook);
            return new Student(this);
        }
    }
}
