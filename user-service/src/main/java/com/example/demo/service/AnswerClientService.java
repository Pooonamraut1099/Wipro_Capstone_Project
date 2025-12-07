package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.model.Answer;
import com.example.demo.model.Comment;

import jakarta.servlet.http.HttpSession;

@Service
public class AnswerClientService {

	private final RestTemplate restTemplate = new RestTemplate();
	private final String BASE_URL = "http://localhost:8084/answers";

	@Autowired
	private HttpSession session;

	private HttpHeaders getJwtHeaders() {
		HttpHeaders headers = new HttpHeaders();
		String token = (String) session.getAttribute("jwtToken");

		if (token != null) {
			headers.set("Authorization", "Bearer " + token);
		}

		return headers;
	}

	private HttpEntity<?> jwtEntity() {
		return new HttpEntity<>(getJwtHeaders());
	}

	public Answer addAnswer(Answer answer) {
		HttpEntity<Answer> entity = new HttpEntity<>(answer, getJwtHeaders());

		return restTemplate.exchange(BASE_URL + "/add", HttpMethod.POST, entity, Answer.class).getBody();
	}

	public List<Answer> getAnswersByQuestion(int questionId, int userId) {

		ResponseEntity<List<Answer>> response = restTemplate.exchange(BASE_URL + "/approved/" + questionId,
				HttpMethod.GET, jwtEntity(), new ParameterizedTypeReference<List<Answer>>() {
				});

		List<Answer> answers = response.getBody();
		if (answers == null)
			return null;

		for (Answer ans : answers) {

			List<Comment> comments = restTemplate.exchange(BASE_URL + "/comments/" + ans.getAnswerId(), HttpMethod.GET,
					jwtEntity(), new ParameterizedTypeReference<List<Comment>>() {
					}).getBody();
			ans.setComments(comments);

			Integer likes = restTemplate
					.exchange(BASE_URL + "/likes/" + ans.getAnswerId(), HttpMethod.GET, jwtEntity(), Integer.class)
					.getBody();
			ans.setLikes(likes);

			Boolean liked = restTemplate
					.exchange(BASE_URL + "/liked?userId=" + userId + "&answerId=" + ans.getAnswerId(), HttpMethod.GET,
							jwtEntity(), Boolean.class)
					.getBody();

			ans.setLikedByUser(liked != null && liked);
		}

		return answers;
	}

	public List<Answer> searchAnswers(String text) {

		ResponseEntity<List<Answer>> response = restTemplate.exchange(BASE_URL + "/search?text=" + text, HttpMethod.GET,
				jwtEntity(), new ParameterizedTypeReference<List<Answer>>() {
				});

		return response.getBody();
	}

	public void addComment(Comment c) {

		HttpEntity<Comment> entity = new HttpEntity<>(c, getJwtHeaders());

		restTemplate.exchange(BASE_URL + "/comment", HttpMethod.POST, entity, Void.class);
	}

	public void likeAnswer(int userId, int answerId) {

		restTemplate.exchange(BASE_URL + "/like?userId=" + userId + "&answerId=" + answerId, HttpMethod.POST,
				jwtEntity(), Void.class);
	}

	public void unlikeAnswer(int userId, int answerId) {

		restTemplate.exchange(BASE_URL + "/unlike?userId=" + userId + "&answerId=" + answerId, HttpMethod.POST,
				jwtEntity(), Void.class);
	}

	public void deleteAnswer(int answerId) {

		restTemplate.exchange(BASE_URL + "/delete/" + answerId, HttpMethod.DELETE, jwtEntity(), Void.class);
	}

	public boolean userLiked(int userId, int answerId) {

		Boolean liked = restTemplate.exchange(BASE_URL + "/liked?userId=" + userId + "&answerId=" + answerId,
				HttpMethod.GET, jwtEntity(), Boolean.class).getBody();

		return liked != null && liked;
	}

	public int getQuestionId(int answerId) {

		return restTemplate.exchange(BASE_URL + "/question-id/" + answerId, HttpMethod.GET, jwtEntity(), Integer.class)
				.getBody();
	}

	public List<Answer> getAnswersByUser(int userId) {

		ResponseEntity<List<Answer>> response = restTemplate.exchange(BASE_URL + "/user/" + userId, HttpMethod.GET,
				jwtEntity(), new ParameterizedTypeReference<List<Answer>>() {
				});

		return response.getBody();
	}
}
