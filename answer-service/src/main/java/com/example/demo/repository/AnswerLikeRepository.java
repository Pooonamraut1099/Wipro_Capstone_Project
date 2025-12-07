package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.AnswerLike;

public interface AnswerLikeRepository extends JpaRepository<AnswerLike, Integer> {

	boolean existsByUserIdAndAnswerId(int userId, int answerId);

	int countByAnswerId(int answerId);

	void deleteByAnswerId(int answerId);

	void deleteByUserIdAndAnswerId(int userId, int answerId);

}