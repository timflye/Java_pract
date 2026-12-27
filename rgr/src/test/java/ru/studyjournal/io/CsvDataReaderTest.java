package ru.studyjournal.io;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class CsvDataReaderTest {
    @TempDir Path tempDir;

    @Test
    void skipsInvalidStudentRowsAndReadsValidRows() throws IOException {
        Path file = tempDir.resolve("students.csv");
        Files.writeString(file, "id;name;group\n1;Иван;ПИ-31\nwrong;Мария;ПИ-31\n2;;ПИ-32\n");

        assertEquals(1, new CsvDataReader().readStudents(file).size());
    }

    @Test
    void skipsGradesOutsideAllowedRange() throws IOException {
        Path file = tempDir.resolve("grades.csv");
        Files.writeString(file, "studentId;subject;score\n1;Java;5\n1;Math;8\n");

        assertEquals(1, new CsvDataReader().readGrades(file).size());
    }
}
