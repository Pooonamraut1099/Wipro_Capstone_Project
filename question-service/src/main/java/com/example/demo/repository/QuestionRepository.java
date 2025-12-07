package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.Question;

public interface QuestionRepository extends JpaRepository<Question, Integer> {

	List<Question> findByStatus(Question.Status status);

	List<Question> findByAskedBy(int askedBy);

	@Query("SELECT q FROM Question q " + "WHERE q.status = 'APPROVED' AND "
			+ "(LOWER(q.title) LIKE LOWER(CONCAT('%', :text, '%')) "
			+ "OR LOWER(q.description) LIKE LOWER(CONCAT('%', :text, '%'))) ")
	List<Question> searchApprovedQuestions(@Param("text") String text);
}