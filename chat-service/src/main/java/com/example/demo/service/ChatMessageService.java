package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.ChatMessage;
import com.example.demo.repository.ChatMessageRepository;

@Service
public class ChatMessageService {

    @Autowired
    private ChatMessageRepository repo;

    public ChatMessage saveMessage(ChatMessage msg) {
        return repo.save(msg);
    }

    public List<ChatMessage> getChat(int user1, int user2) {
        return repo.findBySenderIdAndReceiverIdOrReceiverIdAndSenderId(
                user1, user2, user1, user2);
    }

    public ChatMessage save(ChatMessage msg) {
        return repo.save(msg);
    }
}