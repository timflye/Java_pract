package ru.studyjournal.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;
import ru.studyjournal.model.Grade;
import ru.studyjournal.model.Student;
import ru.studyjournal.model.StudentResult;

class GradeServiceTest {
    private final GradeService service = new GradeService();

    @Test
    void calculatesAverageForEachStudent() {
        List<Student> students = List.of(
                new Student(1, "Иван", "ПИ-31"), new Student(2, "Мария", "ПИ-31"));
        List<Grade> grades = List.of(
                new Grade(1, "Java", 5), new Grade(1, "Базы данных", 4), new Grade(2, "Java", 3));

        List<StudentResult> results = service.calculateResults(students, grades);

        assertEquals(2, results.size());
        assertEquals(4.5, results.get(0).gpa(), 0.001);
        assertEquals(3.0, results.get(1).gpa(), 0.001);
    }

    @Test
    void studentWithoutGradesGetsZeroAverage() {
        List<StudentResult> results = service.calculateResults(
                List.of(new Student(1, "Иван", "ПИ-31")), List.of());

        assertEquals(0.0, results.get(0).gpa(), 0.001);
        assertEquals(0, results.get(0).gradeCount());
    }

    @Test
    void findsOnlyStudentsWithAverageBelowThree() {
        List<StudentResult> results = List.of(
                new StudentResult(new Student(1, "Иван", "ПИ-31"), 2.5, 2),
                new StudentResult(new Student(2, "Мария", "ПИ-31"), 3.0, 2));

        assertEquals(1, service.findDebtors(results).size());
        assertEquals("Иван", service.findDebtors(results).get(0).student().name());
    }

    @Test
    void filtersStudentsByGroup() {
        List<StudentResult> results = List.of(
                new StudentResult(new Student(1, "Иван", "ПИ-31"), 4.0, 2),
                new StudentResult(new Student(2, "Мария", "ПИ-32"), 3.5, 2));

        assertEquals(1, service.findByGroup(results, "пи-31").size());
        assertTrue(service.findByGroup(results, "ПИ-33").isEmpty());
    }
}
