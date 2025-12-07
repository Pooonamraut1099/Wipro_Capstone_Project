package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Answer;
import com.example.demo.repository.AnswerLikeRepository;
import com.example.demo.repository.AnswerRepository;

import jakarta.transaction.Transactional;

@Service
public class AnswerService {

	@Autowired
	private AnswerRepository answerRepository;

	@Autowired
	private LikeService likeService;

	@Autowired
	private CommentService commentService;

	@Autowired
	private AnswerLikeRepository likeRepository;

	public Answer addAnswer(Answer answer) {
		answer.setStatus("PENDING");
		return answerRepository.save(answer);
	}

	public List<Answer> getAnswersByQuestionId(int questionId) {
		return answerRepository.findByQuestionId(questionId);
	}

	public List<Answer> getPendingAnswers() {
		return answerRepository.findByStatus("PENDING");
	}

	public Answer approveAnswer(int id) {
		Answer a = answerRepository.findById(id).orElseThrow(() -> new RuntimeException("Answer not found"));

		a.setStatus("APPROVED");
		return answerRepository.save(a);
	}

	public Answer rejectAnswer(int id) {
		Answer a = answerRepository.findById(id).orElseThrow(() -> new RuntimeException("Answer not found"));

		a.setStatus("REJECTED");
		return answerRepository.save(a);
	}

	public List<Answer> getApprovedAnswers(int questionId) {

		List<Answer> answers = answerRepository.findByQuestionIdAndStatus(questionId, "APPROVED");

		for (Answer a : answers) {
			int count = likeService.getLikes(a.getAnswerId());
			a.setLikes(count);
		}

		return answers;
	}

	public List<Answer> searchApprovedAnswers(String text) {
		return answerRepository.searchApprovedAnswers(text);
	}

	public int getQuestionIdForAnswer(int answerId) {
		Answer ans = answerRepository.findById(answerId).orElse(null);

		if (ans == null) {
			return -1;
		}

		return ans.getQuestionId();
	}

	@Transactional
	public void deleteAnswer(int answerId) {

		likeRepository.deleteByAnswerId(answerId);

		commentService.deleteCommentsByAnswerId(answerId);

		answerRepository.deleteById(answerId);
	}

	public void deleteCommentById(int id) {
		answerRepository.deleteById(id);
	}

	public List<Answer> getAnswersByUser(int userId) {
		return answerRepository.findByAnsweredBy(userId);
	}

}
