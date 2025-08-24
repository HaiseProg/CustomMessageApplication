package com.cspc.messaging;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class MessagingGUI extends JFrame {
    private MessageService messageService;
    private String currentUser;

    private JTextField usernameField;
    private JTextField receiverField;
    private JTextArea messageArea;
    private JTextArea chatArea;
    private JButton loginButton;
    private JButton sendButton;
    private JButton refreshButton;
    private JLabel statusLabel;
    private JComboBox<String> userComboBox;

    private final Color DARK_BG = Color.BLACK;
    private final Color TEXT_COLOR = Color.WHITE;
    private final Color ACCENT_ORANGE = new Color(255, 153, 0); // #FF9900
    private final Color FIELD_BG = new Color(40, 40, 40); // dark grayish background

    public MessagingGUI() {
        messageService = new MessageService();
        initializeGUI();
        startMessageRefreshTimer();
    }

    private void initializeGUI() {
        setTitle("Custom Messaging Application - JMS & XML Integration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(DARK_BG);

        UIManager.put("TitledBorder.titleColor", ACCENT_ORANGE);
        UIManager.put("Label.foreground", TEXT_COLOR);

        createLoginPanel();
        createMessagingPanel();
        createChatPanel();
        createStatusPanel();

        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(true);
        enableMessagingComponents(false);
    }

    private void createLoginPanel() {
        JPanel loginPanel = new JPanel(new FlowLayout());
        loginPanel.setBorder(new TitledBorder("User Login"));
        loginPanel.setBackground(DARK_BG);

        JLabel label = new JLabel("Username:");
        label.setForeground(TEXT_COLOR);
        loginPanel.add(label);

        usernameField = new JTextField(15);
        usernameField.setBackground(FIELD_BG);
        usernameField.setForeground(TEXT_COLOR);
        loginPanel.add(usernameField);

        loginButton = new JButton("Login");
        styleButton(loginButton);
        loginButton.addActionListener(new LoginActionListener());
        loginPanel.add(loginButton);

        add(loginPanel, BorderLayout.NORTH);
    }

    private void createMessagingPanel() {
        JPanel messagingPanel = new JPanel(new BorderLayout());
        messagingPanel.setBorder(new TitledBorder("Send Message"));
        messagingPanel.setBackground(DARK_BG);

        JPanel receiverPanel = new JPanel(new FlowLayout());
        receiverPanel.setBackground(DARK_BG);

        JLabel toLabel = new JLabel("To:");
        toLabel.setForeground(TEXT_COLOR);
        receiverPanel.add(toLabel);

        receiverField = new JTextField(20);
        receiverField.setBackground(FIELD_BG);
        receiverField.setForeground(TEXT_COLOR);
        receiverPanel.add(receiverField);

        JPanel messagePanel = new JPanel(new BorderLayout());
        messagePanel.setBackground(DARK_BG);

        JLabel msgLabel = new JLabel("Message:");
        msgLabel.setForeground(TEXT_COLOR);
        messagePanel.add(msgLabel, BorderLayout.NORTH);

        messageArea = new JTextArea(3, 30);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setBackground(FIELD_BG);
        messageArea.setForeground(TEXT_COLOR);
        messagePanel.add(new JScrollPane(messageArea), BorderLayout.CENTER);

        sendButton = new JButton("Send Message");
        styleButton(sendButton);
        sendButton.addActionListener(new SendActionListener());

        messagingPanel.add(receiverPanel, BorderLayout.NORTH);
        messagingPanel.add(messagePanel, BorderLayout.CENTER);
        messagingPanel.add(sendButton, BorderLayout.SOUTH);

        add(messagingPanel, BorderLayout.WEST);
    }

    private void createChatPanel() {
        JPanel chatPanel = new JPanel(new BorderLayout());
        chatPanel.setBorder(new TitledBorder("Messages"));
        chatPanel.setBackground(DARK_BG);

        chatArea = new JTextArea(20, 40);
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        chatArea.setBackground(FIELD_BG);
        chatArea.setForeground(TEXT_COLOR);

        refreshButton = new JButton("Refresh Messages");
        styleButton(refreshButton);
        refreshButton.addActionListener(e -> refreshMessages());

        chatPanel.add(new JScrollPane(chatArea), BorderLayout.CENTER);
        chatPanel.add(refreshButton, BorderLayout.SOUTH);

        add(chatPanel, BorderLayout.CENTER);
    }

    private void createStatusPanel() {
        statusLabel = new JLabel("Please login to start messaging");
        statusLabel.setOpaque(true);
        statusLabel.setBackground(DARK_BG);
        statusLabel.setForeground(ACCENT_ORANGE);
        statusLabel.setBorder(BorderFactory.createLoweredBevelBorder());

        add(statusLabel, BorderLayout.SOUTH);
    }

    private void enableMessagingComponents(boolean enabled) {
        receiverField.setEnabled(enabled);
        messageArea.setEnabled(enabled);
        sendButton.setEnabled(enabled);
        refreshButton.setEnabled(enabled);
    }

    private void refreshMessages() {
        if (currentUser != null) {
            List<Message> messages = messageService.receiveMessages(currentUser);
            if (!messages.isEmpty()) {
                for (Message msg : messages) {
                    chatArea.append(msg.toString() + "\n");
                }
                chatArea.setCaretPosition(chatArea.getDocument().getLength());
            }

            List<Message> allMessages = messageService.getAllMessages();
            if (allMessages.size() > chatArea.getLineCount() - 1) {
                chatArea.setText("=== All Messages in System ===\n");
                for (Message msg : allMessages) {
                    chatArea.append(msg.toString() + "\n");
                }
            }
        }
    }

    private void startMessageRefreshTimer() {
        Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> refreshMessages());
            }
        }, 2000, 3000);
    }

    private class LoginActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText().trim();
            if (!username.isEmpty()) {
                currentUser = username;
                messageService.registerUser(username);

                usernameField.setEnabled(false);
                loginButton.setText("Logged in as: " + username);
                loginButton.setEnabled(false);

                enableMessagingComponents(true);
                statusLabel.setText("Connected as: " + username + " | Ready to send/receive messages");

                chatArea.append("=== Welcome to Custom Messaging Application where you can bembang successfully ===\n");
                chatArea.append("User '" + username + "' logged in successfully\n");
                chatArea.append("JMS-like message service initialized\n");
                chatArea.append("XML serialization enabled\n\n");
            } else {
                JOptionPane.showMessageDialog(MessagingGUI.this,
                        "Please enter a username!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class SendActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String receiver = receiverField.getText().trim();
            String content = messageArea.getText().trim();

            if (receiver.isEmpty() || content.isEmpty()) {
                JOptionPane.showMessageDialog(MessagingGUI.this,
                        "Please enter both receiver and message!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = messageService.sendMessage(currentUser, receiver, content);
            if (success) {
                messageArea.setText("");
                statusLabel.setText("Message sent to " + receiver + " | XML processed successfully");
                refreshMessages();
            } else {
                JOptionPane.showMessageDialog(MessagingGUI.this,
                        "Failed to send message!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void styleButton(JButton button) {
        button.setBackground(ACCENT_ORANGE);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
    }
}
