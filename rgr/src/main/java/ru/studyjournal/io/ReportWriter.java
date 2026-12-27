package ru.studyjournal.io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import ru.studyjournal.model.StudentResult;

public class ReportWriter {
    public void writeReports(List<StudentResult> results, Path outputDirectory) throws IOException {
        Files.createDirectories(outputDirectory);
        writeResults(results, outputDirectory.resolve("gpa_report.txt"));
        writeResults(results.stream().filter(result -> result.gpa() < 3.0).toList(),
                outputDirectory.resolve("debtors.txt"));

        StringBuilder groups = new StringBuilder("ОТЧЁТЫ ПО ГРУППАМ\n\n");
        results.stream().map(result -> result.student().group()).distinct().sorted().forEach(group -> {
            groups.append("Группа: ").append(group).append('\n');
            results.stream()
                    .filter(result -> result.student().group().equals(group))
                    .forEach(result -> groups.append(format(result)).append('\n'));
            groups.append('\n');
        });
        Files.writeString(outputDirectory.resolve("group_reports.txt"), groups, StandardCharsets.UTF_8);
    }

    private void writeResults(List<StudentResult> results, Path path) throws IOException {
        StringBuilder content = new StringBuilder("ID;Имя;Группа;GPA;Количество оценок\n");
        results.forEach(result -> content.append(result.student().id()).append(';')
                .append(result.student().name()).append(';')
                .append(result.student().group()).append(';')
                .append(String.format(Locale.US, "%.2f", result.gpa())).append(';')
                .append(result.gradeCount()).append('\n'));
        Files.writeString(path, content, StandardCharsets.UTF_8);
    }

    private String format(StudentResult result) {
        return result.student().id() + ";" + result.student().name() + ";"
                + String.format(Locale.US, "%.2f", result.gpa());
    }
}
