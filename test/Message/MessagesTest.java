package Message;

import org.junit.*;
import static org.junit.Assert.*;

import java.nio.file.*;
import java.util.List;
import loginandregistration.Messages;

public class MessagesTest {

    private Messages messages;
    private final Path filePath = Paths.get("messages.json");

    @Before
    public void setUp() throws Exception {
        messages = new Messages();
        Files.deleteIfExists(filePath);
    }

    @After
    public void tearDown() throws Exception {
        Files.deleteIfExists(filePath);
    }

    @Test
    public void testCheckMessageID_Valid() {
        assertTrue(messages.checkMessageID("MSG1"));
        // ...
    }

    // All your other tests...
}
