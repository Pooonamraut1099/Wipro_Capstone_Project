package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Question;
import com.example.demo.repository.QuestionRepository;

@Service
public class QuestionService {

	@Autowired
	private QuestionRepository questionRepository;

	public Question askQuestion(Question question) {
		question.setStatus(Question.Status.PENDING);
		return questionRepository.save(question);
	}

	public List<Question> getAllQuestions() {
		return questionRepository.findAll();
	}

	public Question approveQuestion(int id) {
		Question q = questionRepository.findById(id).orElseThrow(() -> new RuntimeException("Question not found"));

		q.setStatus(Question.Status.APPROVED);
		return questionRepository.save(q);
	}

	public Question rejectQuestion(int id) {
		Question q = questionRepository.findById(id).orElseThrow(() -> new RuntimeException("Question not found"));

		q.setStatus(Question.Status.REJECTED);
		return questionRepository.save(q);
	}

	public Question getQuestionById(int id) {
		return questionRepository.findById(id).orElse(null);
	}

	public List<Question> getPendingQuestions() {
		return questionRepository.findByStatus(Question.Status.PENDING);
	}

	public List<Question> getApprovedQuestions() {
		return questionRepository.findByStatus(Question.Status.APPROVED);
	}

	public List<Question> getQuestionsByUser(int userId) {
		return questionRepository.findByAskedBy(userId);
	}

	public void deleteQuestion(int id) {
		questionRepository.deleteById(id);
	}

	public List<Question> searchApprovedQuestions(String text) {
		return questionRepository.searchApprovedQuestions(text);
	}
}
