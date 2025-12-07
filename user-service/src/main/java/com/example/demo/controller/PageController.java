package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.User;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

	@Autowired
	private UserService userService;

	@Autowired
	private JwtUtil jwtUtil;

	@GetMapping("/register")
	public String registerPage() {
		return "register";
	}

	@PostMapping("/users/register")
	public String registerUser(User user, Model model) {

		if (userService.existsByUsername(user.getUsername())) {
			model.addAttribute("error", "Username already exists!");
			return "register";
		}

		userService.register(user);
		model.addAttribute("msg", "Registration successful! Please login.");

		return "login";
	}

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	@PostMapping("/users/login")
	public String loginUser(@RequestParam String username, @RequestParam String password, HttpSession session,
			Model model) {

		String result = userService.validateLogin(username, password);

		switch (result) {

		case "USERNAME_NOT_FOUND":
			model.addAttribute("error", "Username does not exist");
			return "login";

		case "WRONG_PASSWORD":
			model.addAttribute("error", "Incorrect password");
			return "login";

		case "ACCOUNT_INACTIVE":
			model.addAttribute("error", "Your account is deactivated. Contact admin.");
			return "login";

		case "SUCCESS":
			User user = userService.findByUsername(username);

			String token = jwtUtil.generateToken(user.getUsername(), user.getUserId());

			session.setAttribute("jwtToken", token);
			session.setAttribute("loggedInUserId", user.getUserId());

			return "redirect:/questions/all";
		}

		model.addAttribute("error", "Invalid credentials");
		return "login";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}

}
