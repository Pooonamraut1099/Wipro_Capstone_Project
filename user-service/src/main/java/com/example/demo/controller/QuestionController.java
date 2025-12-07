package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import com.example.demo.model.Answer;
import com.example.demo.model.Comment;
import com.example.demo.model.EmailRequest;
import com.example.demo.model.Question;
import com.example.demo.service.AnswerClientService;
import com.example.demo.service.QuestionService;

import jakarta.servlet.http.HttpSession;

@Controller
public class QuestionController {

	@Autowired
	private QuestionService questionService;

	@Autowired
	private AnswerClientService answerClientService;

	@Autowired
	private RestTemplate restTemplate;

	@GetMapping("/questions/ask")
	public String askQuestionPage(Model model) {
		model.addAttribute("question", new Question());
		return "ask-question";
	}

	@PostMapping("/questions/ask")
	public String askQuestion(@ModelAttribute Question question, HttpSession session) {

		Integer userId = (Integer) session.getAttribute("loggedInUserId");
		question.setAskedBy(userId != null ? userId : 0);

		questionService.askQuestion(question);

		EmailRequest email = new EmailRequest();
		email.setTo("poonamraut1099@gmail.com");
		email.setSubject("New Question Posted");
		email.setBody("A new question has been posted.\n\n" + "Question: " + question.getTitle() + "\n"
				+ "Asked By User ID: " + question.getAskedBy());

		restTemplate.postForObject("http://localhost:8085/notify/send", email, String.class);

		return "redirect:/questions/all";
	}

	@GetMapping("/questions/all")
	public String viewQuestions(Model model) {
		model.addAttribute("questions", questionService.getApprovedQuestions());
		return "view-questions";
	}

	@GetMapping("/questions/view/{id}")
	public String viewQuestion(@PathVariable int id, Model model, HttpSession session) {

		Integer userId = (Integer) session.getAttribute("loggedInUserId");

		if (userId == null) {
			userId = 0;
		}

		Question question = questionService.getQuestionById(id);

		if (question == null) {
			return "redirect:/questions/all";
		}

		if (question.getStatus().equals("REJECTED") || question.getStatus().equals("PENDING")) {
			return "redirect:/questions/all";
		}

		List<Answer> answers = answerClientService.getAnswersByQuestion(id, userId);

		model.addAttribute("question", question);
		model.addAttribute("answers", answers);

		return "view-question";
	}

	@GetMapping("/questions/my")
	public String myQuestions(Model model, HttpSession session) {

		Integer userId = (Integer) session.getAttribute("loggedInUserId");

		if (userId == null) {
			return "redirect:/login";
		}

		model.addAttribute("questions", questionService.getQuestionsByUser(userId));
		return "my-questions";
	}

	@GetMapping("/answers/add")
	public String addAnswerPage(@RequestParam("questionId") int questionId, Model model) {
		model.addAttribute("questionId", questionId);
		return "add-answer";
	}

	@PostMapping("/answers/add")
	public String submitAnswer(@RequestParam int questionId, @RequestParam String answerText,
			@RequestParam(required = false) String imageUrl, HttpSession session) {

		Integer userId = (Integer) session.getAttribute("loggedInUserId");
		if (userId == null)
			return "redirect:/login";

		Answer answer = new Answer();
		answer.setQuestionId(questionId);
		answer.setAnswerText(answerText);
		answer.setAnsweredBy(userId);

		if (imageUrl != null && !imageUrl.isEmpty()) {
			answer.setImageUrl(imageUrl);
		}

		answerClientService.addAnswer(answer);

		// Email notification
		EmailRequest email = new EmailRequest();
		email.setTo("poonamraut1099@gmail.com");
		email.setSubject("New Answer Posted");
		email.setBody("A new answer has been posted.\n\n" + "Question ID: " + questionId + "\n"
				+ "Answered By User ID: " + userId + "\n" + "Answer: " + answerText);

		restTemplate.postForObject("http://localhost:8085/notify/send", email, String.class);

		return "redirect:/questions/view/" + questionId;
	}

	@GetMapping("/questions/delete/{id}")
	public String deleteMyQuestion(@PathVariable int id, HttpSession session) {

		Integer userId = (Integer) session.getAttribute("loggedInUserId");
		if (userId == null)
			return "redirect:/login";

		Question q = questionService.getQuestionById(id);

		if (q.getAskedBy() != userId)
			return "redirect:/questions/my";

		questionService.deleteQuestion(id);

		return "redirect:/questions/my";
	}

	@GetMapping("/search")
	public String search(@RequestParam("text") String text, Model model) {

		List<Question> questions = questionService.searchQuestions(text);
		List<Answer> answers = answerClientService.searchAnswers(text);

		model.addAttribute("searchText", text);
		model.addAttribute("questions", questions);
		model.addAttribute("answers", answers);

		return "search";
	}

	@PostMapping("/answers/comment")
	public String commentAnswer(@RequestParam int answerId, @RequestParam String commentText, HttpSession session) {

		Integer userId = (Integer) session.getAttribute("loggedInUserId");

		Comment c = new Comment(userId, answerId, commentText);
		answerClientService.addComment(c);

		int qid = answerClientService.getQuestionId(answerId);
		if (qid == -1)
			return "redirect:/questions/all";

		return "redirect:/questions/view/" + qid;
	}

	@PostMapping("/answers/delete")
	public String deleteAnswer(@RequestParam int answerId) {

		answerClientService.deleteAnswer(answerId);
		return "redirect:/questions/my";
	}

	@PostMapping("/comments/delete")
	public String deleteComment(@RequestParam int commentId, @RequestParam int answerId) {

		restTemplate.delete("http://localhost:8084/answers/comment/delete/" + commentId);

		int qid = answerClientService.getQuestionId(answerId);
		if (qid == -1)
			return "redirect:/questions/all";

		return "redirect:/questions/view/" + qid;
	}

	@PostMapping("/answers/like")
	public String toggleLike(@RequestParam int answerId, HttpSession session) {

		Integer userId = (Integer) session.getAttribute("loggedInUserId");

		boolean alreadyLiked = answerClientService.userLiked(userId, answerId);

		if (alreadyLiked) {
			answerClientService.unlikeAnswer(userId, answerId);
		} else {
			answerClientService.likeAnswer(userId, answerId);
		}

		int qid = answerClientService.getQuestionId(answerId);
		if (qid == -1)
			return "redirect:/questions/all";

		return "redirect:/questions/view/" + qid;
	}

	@GetMapping("/questions/browse")
	public String browseQuestions(Model model) {
		model.addAttribute("questions", questionService.getApprovedQuestions());
		return "browse-questions";
	}

	@GetMapping("/answers/my")
	public String myAnswers(HttpSession session, Model model) {

		Integer userId = (Integer) session.getAttribute("loggedInUserId");
		if (userId == null)
			return "redirect:/login";

		List<Answer> answers = answerClientService.getAnswersByUser(userId);
		model.addAttribute("answers", answers);

		return "my-answers";
	}

}
