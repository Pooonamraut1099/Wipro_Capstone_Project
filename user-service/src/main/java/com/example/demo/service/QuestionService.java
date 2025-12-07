package com.example.demo.service;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpMethod;
import com.example.demo.model.Question;

@Service
public class QuestionService {

	private final RestTemplate restTemplate = new RestTemplate();

	private final String BASE_URL = "http://localhost:8083/questions";

	public Question askQuestion(Question question) {
		return restTemplate.postForObject(BASE_URL + "/ask", question, Question.class);
	}

	public List<Question> getAllQuestions() {
		ResponseEntity<List<Question>> response = restTemplate.exchange(BASE_URL + "/approved", HttpMethod.GET, null,
				new ParameterizedTypeReference<List<Question>>() {
				});
		return response.getBody();
	}

	public Question getQuestionById(int id) {
		return restTemplate.getForObject(BASE_URL + "/" + id, Question.class);
	}

	public List<Question> getPendingQuestions() {
		ResponseEntity<List<Question>> response = restTemplate.exchange(BASE_URL + "/pending", HttpMethod.GET, null,
				new ParameterizedTypeReference<List<Question>>() {
				});
		return response.getBody();
	}

	public void approveQuestion(int id) {
		restTemplate.put(BASE_URL + "/approve/" + id, null);
	}

	public void rejectQuestion(int id) {
		restTemplate.put(BASE_URL + "/reject/" + id, null);
	}

	public List<Question> getQuestionsByUser(int userId) {
		ResponseEntity<List<Question>> response = restTemplate.exchange(BASE_URL + "/user/" + userId, HttpMethod.GET,
				null, new ParameterizedTypeReference<List<Question>>() {
				});

		return response.getBody();
	}

	public void deleteQuestion(int id) {
		restTemplate.delete(BASE_URL + "/delete/" + id);
	}

	public List<Question> getApprovedQuestions() {
		ResponseEntity<List<Question>> response = restTemplate.exchange(BASE_URL + "/approved", HttpMethod.GET, null,
				new ParameterizedTypeReference<List<Question>>() {
				});

		return response.getBody();
	}

	public List<Question> searchQuestions(String text) {
		ResponseEntity<List<Question>> response = restTemplate.exchange(
				"http://localhost:8083/questions/search?text=" + text, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<Question>>() {
				});
		return response.getBody();
	}

}
