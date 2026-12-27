package ru.studyjournal.service;

import java.util.List;
import java.util.concurrent.Callable;
import ru.studyjournal.model.Grade;
import ru.studyjournal.model.Student;
import ru.studyjournal.model.StudentResult;

public class StudentGpaTask implements Callable<StudentResult> {
    private final Student student;
    private final List<Grade> grades;

    public StudentGpaTask(Student student, List<Grade> grades) {
        this.student = student;
        this.grades = grades;
    }

    @Override
    public StudentResult call() {
        double average = grades.stream().mapToInt(Grade::score).average().orElse(0.0);
        return new StudentResult(student, average, grades.size());
    }
}
