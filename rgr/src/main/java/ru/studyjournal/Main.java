package ru.studyjournal;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import ru.studyjournal.io.CsvDataReader;
import ru.studyjournal.io.ReportWriter;
import ru.studyjournal.model.Grade;
import ru.studyjournal.model.Student;
import ru.studyjournal.model.StudentResult;
import ru.studyjournal.service.GradeService;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Path studentsFile = Path.of("data", "students.csv");
        Path gradesFile = Path.of("data", "grades.csv");
        Path outputDirectory = Path.of("output");
        LOGGER.info("Запуск программы «Учебный журнал»");

        try {
            CsvDataReader reader = new CsvDataReader();
            List<Student> students = reader.readStudents(studentsFile);
            List<Grade> grades = reader.readGrades(gradesFile);
            GradeService service = new GradeService();
            List<StudentResult> results = service.calculateResults(students, grades);
            new ReportWriter().writeReports(results, outputDirectory);

            System.out.println("\nРЕЗУЛЬТАТЫ РАСЧЁТА GPA");
            results.forEach(result -> System.out.printf(
                    "%d | %s | %s | GPA: %.2f%n",
                    result.student().id(), result.student().name(),
                    result.student().group(), result.gpa()));
            System.out.println("\nДолжников: " + service.findDebtors(results).size());
            System.out.println("Отчёты сохранены в папке output.");
            LOGGER.info("Работа программы завершена успешно");
        } catch (IOException exception) {
            LOGGER.log(Level.SEVERE, "Не удалось прочитать входные файлы или записать отчёты", exception);
            System.err.println("Ошибка работы с файлами. Проверьте наличие data/students.csv и data/grades.csv.");
        }
    }
}
