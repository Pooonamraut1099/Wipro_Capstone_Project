package com.example.demo.model;

public class Comment {
	private Integer id;
	private Integer userId;
	private Integer answerId;
	private String commentText;

	public Comment() {
	}

	public Comment(int userId, int answerId, String commentText) {
		this.userId = userId;
		this.answerId = answerId;
		this.commentText = commentText;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Integer getAnswerId() {
		return answerId;
	}

	public void setAnswerId(Integer answerId) {
		this.answerId = answerId;
	}

	public String getCommentText() {
		return commentText;
	}

	public void setCommentText(String commentText) {
		this.commentText = commentText;
	}

}
