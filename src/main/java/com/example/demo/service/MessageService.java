package com.example.demo.service;

import com.example.demo.model.Message;
import com.example.demo.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {
    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    public List<Message> getMessages() {
        return repository.getAllMessages();
    }

    public Message findMessageById(int id, String caps) {
        Message message = repository.findMessageById(id);
        if (message == null) {
            return null; // avoid NullPointerException
        }
        if ("yes".equalsIgnoreCase(caps)) {
            return new Message(message.getId(), message.getContent().toUpperCase());
        }
        return message;
    }
}