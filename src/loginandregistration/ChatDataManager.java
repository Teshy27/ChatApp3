package loginandregistration;

import java.util.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatDataManager {
    private static final String DATA_FILE = "chat_data.txt";
    private static final String REPORT_FILE = "chat_report.txt";
    private List<Message> messages;
    private List<User> users;
    
    public ChatDataManager() {
        this.messages = new ArrayList<>();
        this.users = new ArrayList<>();
        loadData();
    }
    
    // Message class
    public static class Message {
        private String messageText;
        private String sender;
        private String receiver;
        private LocalDateTime timestamp;
        private boolean sent;
        private boolean received;
        private boolean read;
        
        public Message(String messageText, String sender, String receiver) {
            this.messageText = messageText;
            this.sender = sender;
            this.receiver = receiver;
            this.timestamp = LocalDateTime.now();
            this.sent = true;
            this.received = false;
            this.read = false;
        }
        
        // Getters
        public String getMessageText() { return messageText; }
        public String getSender() { return sender; }
        public String getReceiver() { return receiver; }
        public LocalDateTime getTimestamp() { return timestamp; }
        public boolean isSent() { return sent; }
        public boolean isReceived() { return received; }
        public boolean isRead() { return read; }
        
        public void setReceived(boolean received) { this.received = received; }
        public void setRead(boolean read) { this.read = read; }
        
        @Override
        public String toString() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            return String.format("[%s] %s → %s: %s", 
                timestamp.format(formatter), sender, receiver, messageText);
        }
    }
    
    // User class
    public static class User {
        private String username;
        private String firstName;
        private String lastName;
        private String phoneNumber;
        
        public User(String username, String firstName, String lastName, String phoneNumber) {
            this.username = username;
            this.firstName = firstName;
            this.lastName = lastName;
            this.phoneNumber = phoneNumber;
        }
        
        // Getters
        public String getUsername() { return username; }
        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public String getPhoneNumber() { return phoneNumber; }
        public String getFullName() { return firstName + " " + lastName; }
    }
    
    // Data management methods
    public void storeMessage(Message message) {
        messages.add(message);
        saveData();
    }
    
    public void storeUser(User user) {
        if (findUserByUsername(user.getUsername()) == null) {
            users.add(user);
            saveData();
        }
    }
    
    public void storeUser(Login loginUser) {
        User user = new User(
            loginUser.getUsername(),
            loginUser.getFirstName(),
            loginUser.getLastName(),
            loginUser.getCellPhoneNumber()
        );
        storeUser(user);
    }
    
    public User findUserByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }
    
    public List<Message> getMessages() {
        return new ArrayList<>(messages);
    }
    
    public List<User> getUsers() {
        return new ArrayList<>(users);
    }
    
    public int getTotalMessages() {
        return messages.size();
    }
    
    public int getTotalUsers() {
        return users.size();
    }
    
    public List<Message> getRecentMessages() {
        int count = Math.min(messages.size(), 10);
        return messages.subList(Math.max(0, messages.size() - count), messages.size());
    }
    
    // File operations
    private void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            // Save users
            for (User user : users) {
                writer.println("USER:" + user.getUsername() + ":" + 
                    user.getFirstName() + ":" + user.getLastName() + ":" + 
                    user.getPhoneNumber());
            }
            writer.println("END_USERS");
            
            // Save messages
            for (Message msg : messages) {
                writer.println("MESSAGE:" + msg.getTimestamp() + ":" + 
                    msg.getSender() + ":" + msg.getReceiver() + ":" + 
                    msg.getMessageText());
            }
            
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    private void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;
        
        try (Scanner scanner = new Scanner(file)) {
            boolean readingUsers = true;
            
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                
                if (line.equals("END_USERS")) {
                    readingUsers = false;
                    continue;
                }
                
                if (readingUsers && line.startsWith("USER:")) {
                    String[] parts = line.split(":");
                    if (parts.length >= 5) {
                        User user = new User(parts[1], parts[2], parts[3], parts[4]);
                        users.add(user);
                    }
                } else if (!readingUsers && line.startsWith("MESSAGE:")) {
                    String[] parts = line.split(":");
                    if (parts.length >= 5) {
                        try {
                            LocalDateTime timestamp = LocalDateTime.parse(parts[1]);
                            Message message = new Message(parts[4], parts[2], parts[3]);
                            messages.add(message);
                        } catch (Exception e) {
                            System.out.println("Error loading message: " + e.getMessage());
                        }
                    }
                }
            }
            
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
    
    // Task reporting
    public void displayTaskReport() {
        generateReport();
        showReportSummary();
    }
    
    private void generateReport() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(REPORT_FILE))) {
            writer.println("QUICKCHAT TASK REPORT");
            writer.println("Generated: " + LocalDateTime.now());
            writer.println();
            
            writer.println("USER STATISTICS:");
            writer.println("Total Registered Users: " + users.size());
            writer.println();
            
            writer.println("MESSAGE STATISTICS:");
            writer.println("Total Messages: " + messages.size());
            writer.println();
            
            writer.println("RECENT MESSAGES:");
            List<Message> recent = getRecentMessages();
            for (Message msg : recent) {
                writer.println(msg.toString());
            }
            
        } catch (IOException e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }
    
    private void showReportSummary() {
        System.out.println("Report generated: " + REPORT_FILE);
        System.out.println("Users: " + users.size() + ", Messages: " + messages.size());
    }
    
    public void clearAllData() {
        messages.clear();
        users.clear();
        new File(DATA_FILE).delete();
        new File(REPORT_FILE).delete();
    }
}