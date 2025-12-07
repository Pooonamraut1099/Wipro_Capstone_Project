package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Question;
import com.example.demo.service.QuestionService;

@RestController
@RequestMapping("/questions")
public class QuestionController {

	@Autowired
	private QuestionService questionService;

	@GetMapping("/search")
	public List<Question> searchQuestions(@RequestParam("text") String text) {
		return questionService.searchApprovedQuestions(text);
	}

	@PostMapping("/ask")
	public Question askQuestion(@RequestBody Question question) {
		return questionService.askQuestion(question);
	}

	@GetMapping("/all")
	public List<Question> getAllQuestions() {
		return questionService.getAllQuestions();
	}

	@GetMapping("/pending")
	public List<Question> getPendingQuestions() {
		return questionService.getPendingQuestions();
	}

	@GetMapping("/approved")
	public List<Question> getApprovedQuestions() {
		return questionService.getApprovedQuestions();
	}

	@PutMapping("/approve/{id}")
	public Question approveQuestion(@PathVariable int id) {
		return questionService.approveQuestion(id);
	}

	@PutMapping("/reject/{id}")
	public Question rejectQuestion(@PathVariable int id) {
		return questionService.rejectQuestion(id);
	}

	@GetMapping("/{id}")
	public Question getQuestionById(@PathVariable int id) {
		return questionService.getQuestionById(id);
	}

	@GetMapping("/user/{userId}")
	public List<Question> getByUser(@PathVariable int userId) {
		return questionService.getQuestionsByUser(userId);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteQuestion(@PathVariable int id) {
		questionService.deleteQuestion(id);
		return "Question deleted successfully";
	}

}
