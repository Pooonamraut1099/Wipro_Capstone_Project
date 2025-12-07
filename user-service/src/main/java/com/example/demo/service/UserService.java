package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public User register(User user) {

		String encryptedPassword = passwordEncoder.encode(user.getPassword());
		user.setPassword(encryptedPassword);

		user.setStatus(User.Status.ACTIVE);

		return userRepository.save(user);
	}

	public boolean existsByUsername(String username) {
		return userRepository.existsByUsername(username);
	}

	public String validateLogin(String username, String password) {

		User user = userRepository.findByUsername(username);

		if (user == null) {
			return "USERNAME_NOT_FOUND";
		}

		if (!passwordEncoder.matches(password, user.getPassword())) {
			return "WRONG_PASSWORD";
		}

		if (user.getStatus().equals(User.Status.INACTIVE)) {
			return "ACCOUNT_INACTIVE";
		}

		return "SUCCESS";
	}

	public User findByUsername(String username) {
		List<User> users = userRepository.findAllByUsername(username);
		return users.isEmpty() ? null : users.get(0);
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public User deactivateUser(int id) {
		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

		user.setStatus(User.Status.INACTIVE);
		return userRepository.save(user);
	}

	public User activateUser(int id) {
		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

		user.setStatus(User.Status.ACTIVE);
		return userRepository.save(user);
	}

	public User login(String username, String password) {

		List<User> users = userRepository.findAllByUsername(username);
		if (users.isEmpty())
			return null;

		User user = users.get(0);

		if (!user.getPassword().equals(password))
			return null;

		if (user.getStatus() == User.Status.INACTIVE)
			return null;

		return user;
	}
}
