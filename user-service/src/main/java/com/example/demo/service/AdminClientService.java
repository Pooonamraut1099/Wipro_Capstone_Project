package com.example.demo.service;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.LoginRequest;
import com.example.demo.model.Admin;
import com.example.demo.model.Answer;
import com.example.demo.model.Question;

import jakarta.servlet.http.HttpSession;

@Service
public class AdminClientService {

	private final RestTemplate restTemplate = new RestTemplate();
	private final String BASE_URL = "http://localhost:8082/admins";

	private HttpEntity<?> jwtEntity(HttpSession session) {
		HttpHeaders headers = new HttpHeaders();
		String token = (String) session.getAttribute("jwtToken");

		if (token != null) {
			headers.set("Authorization", "Bearer " + token);
		}

		return new HttpEntity<>(headers);
	}

	public Admin register(Admin admin) {
		return restTemplate.postForObject(BASE_URL + "/register", admin, Admin.class);
	}

	public Admin login(String username, String password, HttpSession session) {

		LoginRequest req = new LoginRequest(username, password);

		Admin admin = restTemplate.postForObject(BASE_URL + "/login", req, Admin.class);

		if (admin != null && admin.getToken() != null) {
			session.setAttribute("jwtToken", admin.getToken());
		}

		return admin;
	}

	public List<Question> getPendingQuestions(HttpSession session) {

		ResponseEntity<List<Question>> response = restTemplate.exchange("http://localhost:8083/questions/pending",
				HttpMethod.GET, jwtEntity(session), new ParameterizedTypeReference<List<Question>>() {
				});

		return response.getBody();
	}

	public void approveQuestion(int id, HttpSession session) {
		restTemplate.exchange("http://localhost:8083/questions/approve/" + id, HttpMethod.PUT, jwtEntity(session),
				Void.class);
	}

	public void rejectQuestion(int id, HttpSession session) {
		restTemplate.exchange("http://localhost:8083/questions/reject/" + id, HttpMethod.PUT, jwtEntity(session),
				Void.class);
	}

	public List<Answer> getPendingAnswers(HttpSession session) {

		ResponseEntity<List<Answer>> response = restTemplate.exchange("http://localhost:8084/answers/pending",
				HttpMethod.GET, jwtEntity(session), new ParameterizedTypeReference<List<Answer>>() {
				});

		return response.getBody();
	}

	public void approveAnswer(int id, HttpSession session) {
		restTemplate.exchange("http://localhost:8084/answers/approve/" + id, HttpMethod.PUT, jwtEntity(session),
				Void.class);
	}

	public void rejectAnswer(int id, HttpSession session) {
		restTemplate.exchange("http://localhost:8084/answers/reject/" + id, HttpMethod.PUT, jwtEntity(session),
				Void.class);
	}

	public void deleteQuestion(int id, HttpSession session) {
		restTemplate.exchange("http://localhost:8083/questions/delete/" + id, HttpMethod.DELETE, jwtEntity(session),
				Void.class);
	}

	public void activateUser(int id, HttpSession session) {
		restTemplate.exchange("http://localhost:8081/api/users/activate/" + id, HttpMethod.PUT, jwtEntity(session),
				Void.class);
	}

	public void deactivateUser(int id, HttpSession session) {
		restTemplate.exchange("http://localhost:8081/api/users/deactivate/" + id, HttpMethod.PUT, jwtEntity(session),
				Void.class);
	}
}
