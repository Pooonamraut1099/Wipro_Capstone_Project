package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.LoginRequest;
import com.example.demo.model.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("api/users")
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private com.example.demo.security.JwtUtil jwtUtil;

	@PostMapping("/register")
	public User register(@RequestBody User user) {
		return userService.register(user);
	}

	@PostMapping("/login")
	public Map<String, Object> login(@RequestBody LoginRequest request) {

		User user = userService.login(request.getUsername(), request.getPassword());

		String token = jwtUtil.generateToken(user.getUsername(), user.getUserId());

		Map<String, Object> response = new HashMap<>();
		response.put("user", user);
		response.put("token", token);

		return response;
	}

	@PutMapping("/deactivate/{id}")
	public User deactivateUser(@PathVariable int id) {
		return userService.deactivateUser(id);
	}

	@PutMapping("/activate/{id}")
	public User activateUser(@PathVariable int id) {
		return userService.activateUser(id);
	}

	@GetMapping("/all")
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

}
