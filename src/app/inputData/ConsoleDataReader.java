package app.inputData;

import app.model.Student;

public class ConsoleDataReader implements DataReader {

    @Override
    public Student[] read(int length) {
        Student[] students = new Student[length];

        System.out.println("ConsoleDataReader");
        return students;
    }

}
