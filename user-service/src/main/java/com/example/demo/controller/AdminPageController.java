package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Admin;
import com.example.demo.model.Answer;
import com.example.demo.model.Question;
import com.example.demo.model.User;
import com.example.demo.service.AdminClientService;
import com.example.demo.service.QuestionService;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminPageController {

	@Autowired
	private AdminClientService adminClientService;

	@Autowired
	private QuestionService questionService;

	@Autowired
	private UserService userService;

	@GetMapping("/admin")
	public String adminMenu() {
		return "admin-menu";
	}

	@GetMapping("/admin/register")
	public String registerPage() {
		return "admin-register";
	}

	@PostMapping("/admin/register")
	public String register(Admin admin, Model model) {
		adminClientService.register(admin);
		model.addAttribute("msg", "Admin Registered Successfully!");
		return "admin-login";
	}

	@GetMapping("/admin/login")
	public String loginPage() {
		return "admin-login";
	}

	@PostMapping("/admin/login")
	public String login(@RequestParam String username, @RequestParam String password, HttpSession session,
			Model model) {

		try {
			Admin admin = adminClientService.login(username, password, session);
			session.setAttribute("adminId", admin.getAdminId());
			return "redirect:/admin/dashboard";

		} catch (Exception e) {
			model.addAttribute("error", "Invalid Credentials");
			return "admin-login";
		}
	}

	@GetMapping("/admin/dashboard")
	public String dashboard(HttpSession session) {
		if (session.getAttribute("adminId") == null) {
			return "redirect:/admin/login";
		}
		return "admin-dashboard";
	}

	@GetMapping("/admin/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "admin-login";
	}

	@GetMapping("/admin/pending-questions")
	public String pendingQuestions(Model model, HttpSession session) {

		if (session.getAttribute("adminId") == null) {
			return "redirect:/admin/login";
		}

		List<Question> list = adminClientService.getPendingQuestions(session);
		model.addAttribute("questions", list);

		return "pending-questions";
	}

	@GetMapping("/admin/questions/approve/{id}")
	public String approve(@PathVariable int id, HttpSession session) {
		adminClientService.approveQuestion(id, session);
		return "redirect:/admin/pending-questions";
	}

	@GetMapping("/admin/questions/reject/{id}")
	public String reject(@PathVariable int id, HttpSession session) {
		adminClientService.rejectQuestion(id, session);
		return "redirect:/admin/pending-questions";
	}

	@GetMapping("/admin/pending-answers")
	public String pendingAnswers(Model model, HttpSession session) {

		if (session.getAttribute("adminId") == null) {
			return "redirect:/admin/login";
		}

		List<Answer> list = adminClientService.getPendingAnswers(session);
		model.addAttribute("answers", list);

		return "pending-answers";
	}

	@GetMapping("/admin/answers/approve/{id}")
	public String approveAnswer(@PathVariable int id, HttpSession session) {
		adminClientService.approveAnswer(id, session);
		return "redirect:/admin/pending-answers";
	}

	@GetMapping("/admin/answers/reject/{id}")
	public String rejectAnswer(@PathVariable int id, HttpSession session) {
		adminClientService.rejectAnswer(id, session);
		return "redirect:/admin/pending-answers";
	}

	@GetMapping("/admin/users")
	public String manageUsers(Model model, HttpSession session) {

		if (session.getAttribute("adminId") == null) {
			return "redirect:/admin/login";
		}

		List<User> list = userService.getAllUsers();
		model.addAttribute("users", list);

		return "admin-users";
	}

	@GetMapping("/admin/users/activate/{id}")
	public String activateUser(@PathVariable int id, HttpSession session) {
		adminClientService.activateUser(id, session);
		return "redirect:/admin/users";
	}

	@GetMapping("/admin/users/deactivate/{id}")
	public String deactivateUser(@PathVariable int id, HttpSession session) {
		adminClientService.deactivateUser(id, session);
		return "redirect:/admin/users";
	}

	@GetMapping("/admin/questions/delete/{id}")
	public String deleteQuestionAdmin(@PathVariable int id, HttpSession session) {
		adminClientService.deleteQuestion(id, session);
		return "redirect:/admin/pending-questions";
	}
}
