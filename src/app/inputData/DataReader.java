package app.inputData;

import app.model.Student;

public interface DataReader {
    Student[] read(int length);
}
