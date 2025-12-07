package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.ChatMessage;
import com.example.demo.service.ChatMessageService;

@RestController
public class ChatWebSocketController {

	@Autowired
	ChatMessageService chatService;

	@Autowired
	SimpMessagingTemplate messagingTemplate;

	@MessageMapping("/sendMessage")
	public void sendMessage(ChatMessage msg) {
		chatService.save(msg);

		messagingTemplate.convertAndSend("/topic/messages/" + msg.getReceiverId(), msg);
	}

	@GetMapping("/chat/history")
	public List<ChatMessage> getHistory(@RequestParam int user1, @RequestParam int user2) {
		return chatService.getChat(user1, user2);
	}
}
