package com.hari.hiretrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "mock_questions")
public class MockQuestion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String category;
    @Column(length = 1000) @NotBlank private String question;
    @Column(length = 500) private String optionA;
    @Column(length = 500) private String optionB;
    @Column(length = 500) private String optionC;
    @Column(length = 500) private String optionD;
     private String correctOption;
    @Column(length = 1000) private String explanation;
    public MockQuestion() {}
    public MockQuestion(String category, String question, String optionA, String optionB, String optionC, String optionD, String correctOption, String explanation) { this.category=category; this.question=question; this.optionA=optionA; this.optionB=optionB; this.optionC=optionC; this.optionD=optionD; this.correctOption=correctOption; this.explanation=explanation; }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCategory() { return category; } public void setCategory(String v) { category = v; }
    public String getQuestion() { return question; } public void setQuestion(String v) { question = v; }
    public String getOptionA() { return optionA; } public void setOptionA(String v) { optionA = v; }
    public String getOptionB() { return optionB; } public void setOptionB(String v) { optionB = v; }
    public String getOptionC() { return optionC; } public void setOptionC(String v) { optionC = v; }
    public String getOptionD() { return optionD; } public void setOptionD(String v) { optionD = v; }
    public String getCorrectOption() { return correctOption; } public void setCorrectOption(String v) { correctOption = v; }
    public String getExplanation() { return explanation; } public void setExplanation(String v) { explanation = v; }
}

