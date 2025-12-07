package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Comment;
import com.example.demo.repository.CommentRepository;

@Service
public class CommentService {

	@Autowired
	private CommentRepository repo;

	public Comment addComment(Comment c) {
		c.setTimestamp(LocalDateTime.now());
		return repo.save(c);
	}

	public List<Comment> getComments(int answerId) {
		return repo.findByAnswerId(answerId);
	}

	public void deleteCommentsByAnswerId(int answerId) {
		repo.deleteByAnswerId(answerId);
	}

	public void deleteCommentById(int id) {
		repo.deleteById(id);
	}
}
