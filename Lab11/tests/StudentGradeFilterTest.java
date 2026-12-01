import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentGradeFilterTest {

    @TempDir
    Path tempDir;

    private Path inputFile;
    private Path outputFile;

    @BeforeEach
    public void setUp() throws IOException {
        inputFile = tempDir.resolve("students_input.txt");
        outputFile = tempDir.resolve("students_output.txt");

        List<String> sampleStudents = Arrays.asList(
                "Acikgoz\tEnes\t5",
                "Adem\tAdil\t5",
                "Adilet\tYeraly\t5",
                "Aksoy\tMuhammed\t4",
                "Aksoy\tFatih\t3",
                "Aleksankin\tMaksym\t2",
                "Alex Paul\tAdwaidh\t2",
                "Ali\tAbdulhakeem\t5",
                "Aliat\tAmdjed\t5",
                "Aliat\tAchraf\t4",
                "Aliev\tTilek\t5"
        );
        Files.write(inputFile, sampleStudents, StandardCharsets.UTF_8);

        Files.createFile(outputFile);
    }

    @Test
    public void testFilterStudentsWithGrade5() throws IOException {
        StudentGradeFilter filter = new StudentGradeFilter();
        filter.filterStudentsWithGrade5(inputFile.toString(), outputFile.toString());

        List<String> actualOutput = Files.readAllLines(outputFile, StandardCharsets.UTF_8);

        List<String> expectedOutput = Arrays.asList(
                "Acikgoz\tEnes\t5",
                "Adem\tAdil\t5",
                "Adilet\tYeraly\t5",
                "Ali\tAbdulhakeem\t5",
                "Aliat\tAmdjed\t5",
                "Aliev\tTilek\t5"
        );

        assertEquals(expectedOutput, actualOutput);
    }
}