package com.hari.hiretrack.dto;

import java.util.List;
import java.util.Map;

public class MockTestDto {
    public record QuestionResponse(Long id, String category, String question,
                                   String optionA, String optionB, String optionC, String optionD) {}
    public record SubmitRequest(String category, Map<Long, String> answers, Integer timeTakenSeconds) {}
    public record ResultItem(Long questionId, String question, String yourAnswer,
                             String correctOption, boolean correct, String explanation) {}
    public record SubmitResponse(int totalQuestions, int correctAnswers, int scorePercent,
                                 List<ResultItem> results) {}
    public record AttemptResponse(Long id, String category, Integer totalQuestions,
                                  Integer correctAnswers, Integer scorePercent, String attemptedAt) {}
}

