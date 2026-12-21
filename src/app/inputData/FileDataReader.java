package app.inputData;

import app.model.Student;
import app.validation.StudentValidator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileDataReader implements DataReader {

    private final String filePath;

    public FileDataReader(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public Student[] read(int length) {
        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;

            while ((line = br.readLine()) != null && students.size() < length) {
                lineNumber++;
                line = line.trim();

                if (!line.isEmpty()) {
                    processLine(line, lineNumber, students);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }

        return students.toArray(new Student[0]);
    }

    private void processLine(String line, int lineNumber, List<Student> students) {
        try {
            Student student = parseline(line);
            StudentValidator.validate(student);
            students.add(student);
        } catch (IllegalArgumentException e) {
            System.out.println("Строка " + lineNumber + " пропущена: " + e.getMessage());
        }
    }

    private Student parseline(String line) {
        String[] parts = line.split(";");

        if(parts.length != 3) {
            throw new IllegalArgumentException("Количество полей не соответствует ожидаемому: " + parts.length);
        }

        int groupNumber;
        double averageGrade;

        try {
            groupNumber = Integer.parseInt(parts[0].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Некорректный номер группы: " + parts[0]);
        }

        try {
            averageGrade = Double.parseDouble(parts[1].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Некорректный средний бал: " + parts[1]);
        }

        String recordBook = parts[2].trim();

        return new Student.Builder()
                .groupNumber(groupNumber)
                .averageGrade(averageGrade)
                .recordBook(recordBook)
                .build();
    }
}
