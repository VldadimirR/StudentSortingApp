package app.inputData;

import app.model.Student;

public class FileDataReader implements DataReader {
    @Override
    public Student[] read(int length) {
        Student[] students = new Student[length];

        System.out.println("FileDataReader");

        return students;

    }
}
