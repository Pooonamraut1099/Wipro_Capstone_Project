package com.example.demo.model;

import java.time.LocalDateTime;

public class Question {

    private int questionId;
    private String title;
    private String description;
    private String imageUrl;
    private int askedBy;
    private String status = "PENDING";
    private LocalDateTime createdAt = LocalDateTime.now();

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getAskedBy() {
        return askedBy;
    }

    public void setAskedBy(int askedBy) {
        this.askedBy = askedBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
