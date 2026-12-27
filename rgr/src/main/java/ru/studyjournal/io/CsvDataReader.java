package ru.studyjournal.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import ru.studyjournal.model.Grade;
import ru.studyjournal.model.Student;

public class CsvDataReader {
    private static final Logger LOGGER = Logger.getLogger(CsvDataReader.class.getName());

    public List<Student> readStudents(Path path) throws IOException {
        List<Student> students = new ArrayList<>();
        Set<Integer> ids = new HashSet<>();
        List<String> lines = Files.readAllLines(path);

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty() || line.startsWith("id;")) {
                continue;
            }
            try {
                String[] parts = line.split(";", -1);
                if (parts.length != 3) {
                    throw new IllegalArgumentException("Ожидается 3 поля");
                }
                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                String group = parts[2].trim();
                if (id <= 0 || name.isEmpty() || group.isEmpty() || !ids.add(id)) {
                    throw new IllegalArgumentException(
                            "Некорректный или повторяющийся ID/пустое поле");
                }
                students.add(new Student(id, name, group));
            } catch (IllegalArgumentException exception) {
                LOGGER.warning("Файл " + path + ", строка " + (i + 1) + ": " + exception.getMessage()
                        + ". Строка пропущена.");
            }
        }
        return students;
    }

    public List<Grade> readGrades(Path path) throws IOException {
        List<Grade> grades = new ArrayList<>();
        List<String> lines = Files.readAllLines(path);

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty() || line.startsWith("studentId;")) {
                continue;
            }
            try {
                String[] parts = line.split(";", -1);
                if (parts.length != 3) {
                    throw new IllegalArgumentException("Ожидается 3 поля");
                }
                int studentId = Integer.parseInt(parts[0].trim());
                String subject = parts[1].trim();
                int score = Integer.parseInt(parts[2].trim());
                if (studentId <= 0 || subject.isEmpty() || score < 2 || score > 5) {
                    throw new IllegalArgumentException(
                            "ID, предмет или оценка имеют недопустимое значение");
                }
                grades.add(new Grade(studentId, subject, score));
            } catch (IllegalArgumentException exception) {
                LOGGER.warning("Файл " + path + ", строка " + (i + 1) + ": " + exception.getMessage()
                        + ". Строка пропущена.");
            }
        }
        return grades;
    }
}
