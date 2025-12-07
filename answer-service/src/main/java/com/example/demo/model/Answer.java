package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "answers")
public class Answer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int answerId;

	private int likes;

	private String status;

	private int questionId;

	@Column(length = 1000)
	private String answerText;

	private int answeredBy;

	@Column(length = 1000)
	private String imageUrl;

	private LocalDateTime createdAt = LocalDateTime.now();

	public enum Status {
		PENDING, APPROVED, REJECTED
	}
}
