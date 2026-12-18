package com.hari.hiretrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "mock_attempts")
public class MockAttempt {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String candidateEmail;
     private String category;
     private Integer totalQuestions;
     private Integer correctAnswers;
     private Integer scorePercent;
     private Integer timeTakenSeconds;
     private LocalDateTime attemptedAt;
    public MockAttempt() {}
    public MockAttempt(String candidateEmail, String category, Integer totalQuestions, Integer correctAnswers, Integer scorePercent, Integer timeTakenSeconds) { this.candidateEmail=candidateEmail; this.category=category; this.totalQuestions=totalQuestions; this.correctAnswers=correctAnswers; this.scorePercent=scorePercent; this.timeTakenSeconds=timeTakenSeconds; this.attemptedAt=LocalDateTime.now(); }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCandidateEmail() { return candidateEmail; } public void setCandidateEmail(String v) { candidateEmail = v; }
    public String getCategory() { return category; } public void setCategory(String v) { category = v; }
    public Integer getTotalQuestions() { return totalQuestions; } public void setTotalQuestions(Integer v) { totalQuestions = v; }
    public Integer getCorrectAnswers() { return correctAnswers; } public void setCorrectAnswers(Integer v) { correctAnswers = v; }
    public Integer getScorePercent() { return scorePercent; } public void setScorePercent(Integer v) { scorePercent = v; }
    public Integer getTimeTakenSeconds() { return timeTakenSeconds; } public void setTimeTakenSeconds(Integer v) { timeTakenSeconds = v; }
    public LocalDateTime getAttemptedAt() { return attemptedAt; } public void setAttemptedAt(LocalDateTime v) { attemptedAt = v; }
}

