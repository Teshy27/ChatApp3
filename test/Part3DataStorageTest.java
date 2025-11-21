

import org.junit.Test;
import static org.junit.Assert.*;
import java.io.File;
import java.util.List;
import loginandregistration.ChatDataManager;
import loginandregistration.Login;

public class Part3DataStorageTest {
    
    @Test
    public void testMessageCreation() {
        ChatDataManager.Message message = new ChatDataManager.Message("Hello", "user1", "user2");
        assertEquals("Hello", message.getMessageText());
        assertEquals("user1", message.getSender());
        assertEquals("user2", message.getReceiver());
        assertTrue(message.isSent());
    }
    
    @Test
    public void testStoreMessage() {
        ChatDataManager dm = new ChatDataManager();
        int startCount = dm.getTotalMessages();
        
        ChatDataManager.Message msg = new ChatDataManager.Message("Test", "u1", "u2");
        dm.storeMessage(msg);
        
        assertEquals(startCount + 1, dm.getTotalMessages());
    }
    
    @Test
    public void testStoreUser() {
        ChatDataManager dm = new ChatDataManager();
        Login user = new Login("John", "Doe");
        user.registerUser("john_1", "Pass123!", "+27831234567");
        
        dm.storeUser(user);
        assertTrue(dm.getTotalUsers() >= 1);
    }
    
    @Test
    public void testReportGeneration() {
        ChatDataManager dm = new ChatDataManager();
        dm.storeMessage(new ChatDataManager.Message("Report", "u1", "u2"));
        dm.displayTaskReport();
        
        File report = new File("chat_report.txt");
        assertTrue(report.exists());
    }
}