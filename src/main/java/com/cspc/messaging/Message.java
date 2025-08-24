package com.cspc.messaging;

import javax.xml.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@XmlRootElement(name = "message")
@XmlAccessorType(XmlAccessType.FIELD)
public class Message {
    @XmlElement
    private String sender;
    
    @XmlElement
    private String receiver;
    
    @XmlElement
    private String content;
    
    @XmlElement
    private String timestamp;
    
    @XmlElement
    private String messageId;
    
    // Default constructor for JAXB
    public Message() {}
    
    // Constructor for creating new messages
    public Message(String sender, String receiver, String content) {
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.messageId = "MSG_" + System.currentTimeMillis();
    }
    
    // Getters and setters
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    
    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    
    public String getMessageId() { return messageId; }
    public void setMessageId(String messageId) { this.messageId = messageId; }
    
    @Override
    public String toString() {
        return String.format("[%s] %s -> %s: %s", timestamp, sender, receiver, content);
    }
}