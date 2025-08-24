package com.cspc.messaging;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import java.io.StringReader;
import java.io.StringWriter;

public class XMLMessageProcessor {
    private JAXBContext jaxbContext;
    
    /**
     * Constructor initializes JAXB context for Message class
     */
    public XMLMessageProcessor() {
        try {
            jaxbContext = JAXBContext.newInstance(Message.class);
        } catch (JAXBException e) {
            System.err.println("Error initializing XML processor: " + e.getMessage());
        }
    }
    
    /**
     * Converts Message object to XML string
     * @param message The message to serialize
     * @return XML representation of the message
     */
    public String messageToXML(Message message) {
        try {
            Marshaller marshaller = jaxbContext.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            
            StringWriter stringWriter = new StringWriter();
            marshaller.marshal(message, stringWriter);
            
            return stringWriter.toString();
        } catch (JAXBException e) {
            System.err.println("Error converting message to XML: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Converts XML string back to Message object
     * @param xmlString The XML representation of the message
     * @return Message object
     */
    public Message xmlToMessage(String xmlString) {
        try {
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            StringReader stringReader = new StringReader(xmlString);
            
            return (Message) unmarshaller.unmarshal(stringReader);
        } catch (JAXBException e) {
            System.err.println("Error converting XML to message: " + e.getMessage());
            return null;
        }
    }
}