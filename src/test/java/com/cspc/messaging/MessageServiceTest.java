package com.cspc.messaging;

/**
 * Test class for MessageService functionality
 * Place this file in: Test Packages → com.cspc.messaging
 */
public class MessageServiceTest {
    
    public static void main(String[] args) {
        System.out.println("=== MESSAGE SERVICE TEST ===");
        
        // Create message service instance
        MessageService service = new MessageService();
        
        // Test user registration
        service.registerUser("TestUser1");
        service.registerUser("TestUser2");
        
        // Test message sending
        boolean success = service.sendMessage("TestUser1", "TestUser2", "Test message from Unit Test");
        
        if (success) {
            System.out.println("✓ Message sending test PASSED");
        } else {
            System.out.println("✗ Message sending test FAILED");
        }
        
        // Test message retrieval
        java.util.List<Message> messages = service.receiveMessages("TestUser2");
        if (!messages.isEmpty()) {
            System.out.println("✓ Message retrieval test PASSED");
            System.out.println("Retrieved: " + messages.get(0));
        } else {
            System.out.println("✗ Message retrieval test FAILED");
        }
        
        System.out.println("=== TEST COMPLETED ===");
    }
}