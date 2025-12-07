package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.Answer;

public interface AnswerRepository extends JpaRepository<Answer, Integer> {

	List<Answer> findByQuestionId(int questionId);

	List<Answer> findByQuestionIdAndStatus(int questionId, String status);

	@Query("SELECT a FROM Answer a " + "WHERE a.status = 'APPROVED' AND "
			+ "LOWER(a.answerText) LIKE LOWER(CONCAT('%', :text, '%'))")
	List<Answer> searchApprovedAnswers(@Param("text") String text);

	List<Answer> findByStatus(String status);

	List<Answer> findByAnsweredBy(int userId);

}
