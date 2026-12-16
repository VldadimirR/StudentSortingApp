package app.model;

public class Student {

    private final int groupNumber;
    private final double averageGrade;
    private final int recordBook;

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

    public int getRecordBook() {
        return recordBook;
    }

    public static class Builder{

        private int groupNumber;
        private double averageGrade;
        private int recordBook;

        public Builder groupNumber(int value) {
            groupNumber = value;
            return this;
        }

        public Builder averageGrade(double value) {
            averageGrade = value;
            return this;
        }

        public Builder recordBook(int value) {
            recordBook = value;
            return this;
        }

        public Student build() {

            return new Student(this);
        }
    }
}
