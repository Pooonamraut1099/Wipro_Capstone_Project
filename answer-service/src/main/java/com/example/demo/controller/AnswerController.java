package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Answer;
import com.example.demo.model.Comment;
import com.example.demo.service.AnswerService;
import com.example.demo.service.CommentService;
import com.example.demo.service.LikeService;

@RestController
@RequestMapping("/answers")
public class AnswerController {

	@Autowired
	private AnswerService answerService;

	@Autowired
	private LikeService likeService;

	@Autowired
	private CommentService commentService;

	@PostMapping("/add")
	public Answer addAnswer(@RequestBody Answer answer) {
		return answerService.addAnswer(answer);
	}

	@GetMapping("/approved/{questionId}")
	public List<Answer> getApprovedAnswers(@PathVariable int questionId) {
		return answerService.getApprovedAnswers(questionId);
	}

	@PostMapping("/like")
	public String likeAnswer(@RequestParam int userId, @RequestParam int answerId) {
		return likeService.likeAnswer(userId, answerId);
	}

	@PostMapping("/unlike")
	public String unlikeAnswer(@RequestParam int userId, @RequestParam int answerId) {
		return likeService.unlikeAnswer(userId, answerId);
	}

	@GetMapping("/likes/{answerId}")
	public int getLikes(@PathVariable int answerId) {
		return likeService.getLikes(answerId);
	}

	@GetMapping("/liked")
	public boolean hasUserLiked(@RequestParam int userId, @RequestParam int answerId) {
		return likeService.hasUserLiked(userId, answerId);
	}

	@PostMapping("/comment")
	public Comment addComment(@RequestBody Comment comment) {
		return commentService.addComment(comment);
	}

	@GetMapping("/comments/{answerId}")
	public List<Comment> getComments(@PathVariable int answerId) {
		return commentService.getComments(answerId);
	}

	@DeleteMapping("/comment/delete/{commentId}")
	public void deleteComment(@PathVariable int commentId) {
		commentService.deleteCommentById(commentId);
	}

	@GetMapping("/question-id/{answerId}")
	public int getQuestionIdFromAnswer(@PathVariable int answerId) {
		return answerService.getQuestionIdForAnswer(answerId);
	}

	@DeleteMapping("/delete/{answerId}")
	public String deleteAnswer(@PathVariable int answerId) {
		answerService.deleteAnswer(answerId);
		return "DELETED";
	}

	@GetMapping("/search")
	public List<Answer> searchAnswers(@RequestParam("text") String text) {
		return answerService.searchApprovedAnswers(text);
	}

	@GetMapping("/pending")
	public List<Answer> getPendingAnswers() {
		return answerService.getPendingAnswers();
	}

	@PutMapping("/approve/{id}")
	public Answer approveAnswer(@PathVariable int id) {
		return answerService.approveAnswer(id);
	}

	@PutMapping("/reject/{id}")
	public Answer rejectAnswer(@PathVariable int id) {
		return answerService.rejectAnswer(id);
	}

	@GetMapping("/user/{userId}")
	public List<Answer> getAnswersByUser(@PathVariable int userId) {
		return answerService.getAnswersByUser(userId);
	}
}
