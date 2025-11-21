package loginandregistration;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ChatApplication extends JFrame {
    private Login currentUser;
    private ChatDataManager dataManager;
    
    private JTextArea txtMessageArea;
    private JTextField txtRecipient, txtMessage;
    private JButton btnSend, btnShowRecent, btnTaskReport, btnLogout;
    private JLabel lblStatus;

    public ChatApplication(Login user) {
        this.currentUser = user;
        this.dataManager = new ChatDataManager();
        
        setTitle("QuickChat - " + user.getFullName());
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        createComponents();
        setupLayout();
        setupEvents();
        
        loadMessages();
        updateStatus("Ready! Users: " + dataManager.getTotalUsers() + ", Messages: " + dataManager.getTotalMessages());
    }
    
    private void createComponents() {
        txtMessageArea = new JTextArea();
        txtMessageArea.setEditable(false);
        txtMessageArea.setLineWrap(true);
        txtMessageArea.setWrapStyleWord(true);
        
        txtRecipient = new JTextField(10);
        txtMessage = new JTextField(20);
        
        btnSend = new JButton("Send");
        btnShowRecent = new JButton("Recent");
        btnTaskReport = new JButton("Report");
        btnLogout = new JButton("Logout");
        
        lblStatus = new JLabel("Status: Ready");
    }
    
    private void setupLayout() {
        // Top panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Chatting as: " + currentUser.getFullName()));
        add(topPanel, BorderLayout.NORTH);
        
        // Center
        JScrollPane scrollPane = new JScrollPane(txtMessageArea);
        add(scrollPane, BorderLayout.CENTER);
        
        // Input panel
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("To:"));
        inputPanel.add(txtRecipient);
        inputPanel.add(new JLabel("Message:"));
        inputPanel.add(txtMessage);
        inputPanel.add(btnSend);
        add(inputPanel, BorderLayout.SOUTH);
        
        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.add(btnShowRecent);
        controlPanel.add(btnTaskReport);
        controlPanel.add(btnLogout);
        
        // Status panel
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.add(lblStatus, BorderLayout.WEST);
        statusPanel.add(controlPanel, BorderLayout.EAST);
        add(statusPanel, BorderLayout.NORTH);
    }
    
    private void setupEvents() {
        btnSend.addActionListener(e -> sendMessage());
        btnShowRecent.addActionListener(e -> showRecent());
        btnTaskReport.addActionListener(e -> generateReport());
        btnLogout.addActionListener(e -> logout());
        txtMessage.addActionListener(e -> sendMessage());
    }
    
    private void sendMessage() {
        String to = txtRecipient.getText().trim();
        String text = txtMessage.getText().trim();
        
        if (to.isEmpty() || text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter recipient and message!");
            return;
        }
        
        ChatDataManager.Message message = new ChatDataManager.Message(text, currentUser.getUsername(), to);
        dataManager.storeMessage(message);
        
        txtMessageArea.append("To " + to + ": " + text + "\n");
        txtMessage.setText("");
        updateStatus("Message sent! Total: " + dataManager.getTotalMessages());
    }
    
    private void showRecent() {
        List<ChatDataManager.Message> recent = dataManager.getRecentMessages();
        txtMessageArea.setText("=== RECENT MESSAGES ===\n\n");
        for (ChatDataManager.Message msg : recent) {
            txtMessageArea.append(msg.toString() + "\n\n");
        }
        updateStatus("Showing " + recent.size() + " recent messages");
    }
    
    private void generateReport() {
        dataManager.displayTaskReport();
        JOptionPane.showMessageDialog(this, 
            "Report Generated!\nUsers: " + dataManager.getTotalUsers() + 
            "\nMessages: " + dataManager.getTotalMessages());
        updateStatus("Report generated!");
    }
    
    private void logout() {
        new LoginAndRegistration().setVisible(true);
        this.dispose();
    }
    
    private void loadMessages() {
        List<ChatDataManager.Message> messages = dataManager.getMessages();
        if (!messages.isEmpty()) {
            txtMessageArea.append("=== PREVIOUS MESSAGES ===\n");
            for (ChatDataManager.Message msg : messages) {
                txtMessageArea.append(msg.toString() + "\n");
            }
            txtMessageArea.append("\n");
        }
    }
    
    private void updateStatus(String message) {
        lblStatus.setText("Status: " + message);
    }
}