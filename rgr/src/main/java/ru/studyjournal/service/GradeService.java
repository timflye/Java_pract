package ru.studyjournal.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import ru.studyjournal.model.Grade;
import ru.studyjournal.model.Student;
import ru.studyjournal.model.StudentResult;

public class GradeService {
    private static final Logger LOGGER = Logger.getLogger(GradeService.class.getName());
    private static final double DEBTOR_LIMIT = 3.0;

    public List<StudentResult> calculateResults(List<Student> students, List<Grade> grades) {
        Map<Integer, List<Grade>> gradesByStudent = grades.stream()
                .collect(Collectors.groupingBy(Grade::studentId));
        List<StudentResult> results = new ArrayList<>();
        int threadCount = Math.max(1, Math.min(students.size(), Runtime.getRuntime().availableProcessors()));

        if (students.isEmpty()) {
            return results;
        }

        LOGGER.info("Начат параллельный расчёт GPA. Студентов: " + students.size());
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        try {
            List<Future<StudentResult>> futures = new ArrayList<>();
            for (Student student : students) {
                List<Grade> studentGrades = gradesByStudent.getOrDefault(student.id(), List.of());
                futures.add(executor.submit(new StudentGpaTask(student, studentGrades)));
            }
            for (Future<StudentResult> future : futures) {
                try {
                    results.add(future.get());
                } catch (ExecutionException exception) {
                    LOGGER.log(Level.SEVERE, "Ошибка при расчёте GPA", exception.getCause());
                }
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            LOGGER.log(Level.SEVERE, "Расчёт был прерван", exception);
        } finally {
            executor.shutdown();
        }
        LOGGER.info("Расчёт GPA завершён. Результатов: " + results.size());
        return results;
    }

    public List<StudentResult> findDebtors(List<StudentResult> results) {
        return results.stream().filter(result -> result.gpa() < DEBTOR_LIMIT).toList();
    }

    public List<StudentResult> findByGroup(List<StudentResult> results, String group) {
        return results.stream()
                .filter(result -> result.student().group().equalsIgnoreCase(group))
                .toList();
    }
}
