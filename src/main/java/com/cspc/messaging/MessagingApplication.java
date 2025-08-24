package com.cspc.messaging;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.util.List;

public class MessagingApplication {
    
    /**
     * Main method - Entry point of the application
     * Demonstrates both console and GUI functionality
     */
    public static void main(String[] args) {
        System.out.println("===============================================");
        System.out.println("CUSTOM MESSAGING APPLICATION");
        System.out.println("BSIT 2 - Integrative Programming & Technologies 1");
        System.out.println("Demonstrating JMS API and XML Integration");
        System.out.println("===============================================\n");
        
        // Demonstrate console functionality first
        demonstrateConsoleMode();
        
        // Launch GUI application
        SwingUtilities.invokeLater(() -> {
            System.out.println("Launching GUI Application...");
            MessagingGUI gui = new MessagingGUI();
            gui.setVisible(true);
        });
    }
    
    /**
     * Demonstrates console-based functionality for testing
     */
    private static void demonstrateConsoleMode() {
        System.out.println("=== CONSOLE DEMONSTRATION ===");
        
        // Create message service
        MessageService service = new MessageService();
        
        // Register users
        service.registerUser("Alice");
        service.registerUser("Bob");
        service.registerUser("Charlie");
        
        // Send some test messages
        System.out.println("\n--- Sending Test Messages ---");
        service.sendMessage("Alice", "Bob", "Hello Bob! How are you?");
        service.sendMessage("Bob", "Alice", "Hi Alice! I'm doing great, thanks!");
        service.sendMessage("Charlie", "Alice", "Hey Alice, want to grab coffee later?");
        service.sendMessage("Alice", "Charlie", "Sure Charlie! What time works for you?");
        
        // Demonstrate message retrieval
        System.out.println("\n--- Message Retrieval Demo ---");
        System.out.println("Messages for Bob:");
        List<Message> bobMessages = service.receiveMessages("Bob");
        bobMessages.forEach(System.out::println);
        
        System.out.println("\nMessages for Alice:");
        List<Message> aliceMessages = service.receiveMessages("Alice");
        aliceMessages.forEach(System.out::println);
        
        System.out.println("\nMessages for Charlie:");
        List<Message> charlieMessages = service.receiveMessages("Charlie");
        charlieMessages.forEach(System.out::println);
        
        // Show conversation between Alice and Charlie
        System.out.println("\n--- Conversation Between Alice and Charlie ---");
        List<Message> conversation = service.getConversation("Alice", "Charlie");
        conversation.forEach(System.out::println);
        
        System.out.println("\n=== GUI APPLICATION STARTING ===\n");
    }
}