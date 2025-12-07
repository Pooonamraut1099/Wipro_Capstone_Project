package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.AnswerLike;
import com.example.demo.repository.AnswerLikeRepository;

@Service
public class LikeService {

	@Autowired
	private AnswerLikeRepository repo;

	public String likeAnswer(int userId, int answerId) {

		if (repo.existsByUserIdAndAnswerId(userId, answerId)) {
			return "ALREADY_LIKED";
		}

		AnswerLike like = new AnswerLike();
		like.setUserId(userId);
		like.setAnswerId(answerId);

		repo.save(like);

		return "LIKED";
	}

	public int getLikes(int answerId) {
		return repo.countByAnswerId(answerId);
	}

	public boolean hasUserLiked(int userId, int answerId) {
		return repo.existsByUserIdAndAnswerId(userId, answerId);
	}

	@Transactional
	public String unlikeAnswer(int userId, int answerId) {

		if (!repo.existsByUserIdAndAnswerId(userId, answerId)) {
			return "NOT_LIKED";
		}

		repo.deleteByUserIdAndAnswerId(userId, answerId);

		return "UNLIKED";
	}
}
