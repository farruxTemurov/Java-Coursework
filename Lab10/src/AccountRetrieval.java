import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Scanner;

public class AccountRetrieval {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first three digits of your bank account (e.g., 101, 102, 114): ");
        String userCode = scanner.nextLine().trim();

        if (!userCode.matches("\\d{3}")) {
            System.out.println("Invalid input! Please enter exactly 3 digits.");
            return;
        }

        String fileUrl = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";
        boolean found = false;

        try {
            URL url = URI.create(fileUrl).toURL();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream(), Charset.forName("CP852")))) {

                String line;
                while ((line = reader.readLine()) != null) {
                    String[] columns = line.split("\t");

                    if (columns.length >= 2) {
                        String abbreviatedBankNumber = columns[0].trim();
                        String bankName = columns[1].trim();

                        if (abbreviatedBankNumber.equals(userCode)) {
                            System.out.println("\nMatch found!");
                            System.out.println("Abbreviated bank number: " + abbreviatedBankNumber);
                            System.out.println("Bank name: " + bankName);
                            found = true;
                            break;
                        }
                    }
                }
            }

            if (!found) {
                System.out.println("No bank found with the code: " + userCode);
            }

        } catch (IOException e) {
            System.out.println("Could not download or read the NBP file: " + e.getMessage());
        }
    }
}