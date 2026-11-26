import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Lab10M {
    public static void main(String[] args) {
        String inputFile = "Lab10/studentsEN.txt";
        String outputFile = "Lab10/students_grade_5.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile, StandardCharsets.UTF_16));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().endsWith("5")) {
                    System.out.println("Writing: " + line);
                    writer.write(line);
                    writer.newLine();
                }
            }

            System.out.println("Finished!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}