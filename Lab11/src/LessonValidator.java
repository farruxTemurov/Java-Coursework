import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LessonValidator {

    public static void main(String[] args) {
        String filePath = "Lab11/lessons.txt";

        String regex = "^(MON|TUE|WED|THU|FRI) " +
                "(([01]\\d|2[0-3]):([0-5]\\d))-(([01]\\d|2[0-3]):([0-5]\\d)) " +
                "(\\d{3}) " +
                "([A-Z][a-zA-Z]+(?: [a-zA-Z]+)*)$";

        Pattern pattern = Pattern.compile(regex);

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (isValidLesson(line, pattern)) {
                    System.out.println("VALID   -> " + line);
                } else {
                    System.out.println("INVALID -> " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static boolean isValidLesson(String line, Pattern pattern) {
        Matcher matcher = pattern.matcher(line);

        if (!matcher.matches()) {
            return false;
        }

        int startHour = Integer.parseInt(matcher.group(3));
        int startMin  = Integer.parseInt(matcher.group(4));
        int endHour   = Integer.parseInt(matcher.group(6));
        int endMin    = Integer.parseInt(matcher.group(7));

        int startTotalMinutes = startHour * 60 + startMin;
        int endTotalMinutes   = endHour * 60 + endMin;

        return endTotalMinutes > startTotalMinutes;
    }
}