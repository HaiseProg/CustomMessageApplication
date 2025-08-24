package com.cspc.messaging;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class MessageService {
    // Message queues for each user (simulating JMS destinations)
    private Map<String, BlockingQueue<Message>> userQueues;
    
    // Message history storage
    private List<Message> messageHistory;
    
    // XML processor for message serialization
    private XMLMessageProcessor xmlProcessor;
    
    /**
     * Constructor initializes the message service
     */
    public MessageService() {
        userQueues = new ConcurrentHashMap<>();
        messageHistory = new ArrayList<>();
        xmlProcessor = new XMLMessageProcessor();
        System.out.println("Message Service initialized with JMS-like functionality");
    }
    
    /**
     * Registers a new user in the messaging system
     * @param username The username to register
     */
    public void registerUser(String username) {
        if (!userQueues.containsKey(username)) {
            userQueues.put(username, new LinkedBlockingQueue<>());
            System.out.println("User registered: " + username);
        }
    }
    
    /**
     * Sends a message from sender to receiver (simulating JMS message production)
     * @param sender The sender's username
     * @param receiver The receiver's username
     * @param content The message content
     * @return true if message sent successfully
     */
    public boolean sendMessage(String sender, String receiver, String content) {
        try {
            // Create message object
            Message message = new Message(sender, receiver, content);
            
            // Convert to XML (demonstrating XML integration)
            String xmlMessage = xmlProcessor.messageToXML(message);
            System.out.println("Message serialized to XML:");
            System.out.println(xmlMessage);
            
            // Convert back from XML (simulating message deserialization)
            Message deserializedMessage = xmlProcessor.xmlToMessage(xmlMessage);
            
            // Check if receiver is registered
            if (!userQueues.containsKey(receiver)) {
                registerUser(receiver);
            }
            
            // Add to receiver's queue (simulating JMS message delivery)
            userQueues.get(receiver).offer(deserializedMessage);
            
            // Add to message history
            messageHistory.add(deserializedMessage);
            
            System.out.println("Message sent successfully: " + message);
            return true;
            
        } catch (Exception e) {
            System.err.println("Error sending message: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Receives messages for a specific user (simulating JMS message consumption)
     * @param username The user to receive messages for
     * @return List of received messages
     */
    public List<Message> receiveMessages(String username) {
        List<Message> messages = new ArrayList<>();
        
        if (userQueues.containsKey(username)) {
            BlockingQueue<Message> userQueue = userQueues.get(username);
            
            // Drain all messages from the queue
            userQueue.drainTo(messages);
        }
        
        return messages;
    }
    
    /**
     * Gets all messages in the system
     * @return List of all messages
     */
    public List<Message> getAllMessages() {
        return new ArrayList<>(messageHistory);
    }
    
    /**
     * Gets conversation between two users
     * @param user1 First user
     * @param user2 Second user
     * @return List of messages between the users
     */
    public List<Message> getConversation(String user1, String user2) {
        List<Message> conversation = new ArrayList<>();
        
        for (Message msg : messageHistory) {
            if ((msg.getSender().equals(user1) && msg.getReceiver().equals(user2)) ||
                (msg.getSender().equals(user2) && msg.getReceiver().equals(user1))) {
                conversation.add(msg);
            }
        }
        
        return conversation;
    }
}