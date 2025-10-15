package Login;

import loginandregistration.Login;
import org.junit.Test;
import static org.junit.Assert.*;  // ✅ JUnit 4 assertions

public class LoginTest {

    @Test
    public void testCheckUserName_CorrectlyFormatted() {
        Login login = new Login("John", "Doe");
        assertTrue("Username with underscore and ≤5 chars should be valid",
                login.checkUserName("kyl_1"));
    }

    @Test
    public void testCheckUserName_NoUnderscore() {
        Login login = new Login("John", "Doe");
        assertFalse("Username without underscore should be invalid",
                login.checkUserName("kyle1"));
    }

    @Test
    public void testCheckUserName_TooLong() {
        Login login = new Login("John", "Doe");
        assertFalse("Username longer than 5 chars should be invalid",
                login.checkUserName("kyle_123"));
    }
}
