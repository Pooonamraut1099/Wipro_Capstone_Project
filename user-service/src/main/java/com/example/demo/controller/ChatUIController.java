package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import com.example.demo.model.ChatMessage;
import com.example.demo.model.User;

import jakarta.servlet.http.HttpSession;

@Controller
public class ChatUIController {

	@Autowired
	private RestTemplate restTemplate;

	private final String USER_SERVICE_URL = "http://localhost:8081/api/users";

	private final String CHAT_SERVICE_URL = "http://localhost:8086/chat";

	@GetMapping("/chat/users")
	public String chatUsers(Model model, HttpSession session) {

		Integer currentUserId = (Integer) session.getAttribute("loggedInUserId");
		if (currentUserId == null)
			return "redirect:/login";

		List<User> users = restTemplate.getForObject(USER_SERVICE_URL + "/all", List.class);

		model.addAttribute("users", users);
		model.addAttribute("currentUserId", currentUserId);

		return "chat-users";
	}

	@GetMapping("/chat/window")
	public String chatWindow(@RequestParam int receiverId, HttpSession session, Model model) {

		Integer senderId = (Integer) session.getAttribute("loggedInUserId");
		if (senderId == null)
			return "redirect:/login";

		ChatMessage[] history = restTemplate.getForObject(
				CHAT_SERVICE_URL + "/history?user1=" + senderId + "&user2=" + receiverId, ChatMessage[].class);

		model.addAttribute("senderId", senderId);
		model.addAttribute("receiverId", receiverId);
		model.addAttribute("history", history);

		return "chat-window";
	}
}
