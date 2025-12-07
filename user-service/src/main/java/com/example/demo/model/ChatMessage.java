package com.example.demo.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChatMessage {
    private int id;
    private int senderId;
    private int receiverId;
    private String message;
    private String timestamp;
}
