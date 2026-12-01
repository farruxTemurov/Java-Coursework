import org.junit.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class EmailValidatorTest {

    private boolean isValidEmail(String email) {
        String regex = "^[a-zA-Z0-9._%+-]+@([a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    @Test
    public void testEmailValidation() {
        assertTrue(isValidEmail("test@example.com"));
        assertTrue(isValidEmail("test@stu.vistula.edu.pl"));

        assertFalse(isValidEmail("test@examplecom"));
        assertFalse(isValidEmail("test@vistula..pl"));
    }
}