package com.hari.hiretrack.service;

import com.hari.hiretrack.dto.MockTestDto;
import com.hari.hiretrack.entity.MockAttempt;
import com.hari.hiretrack.entity.MockQuestion;
import com.hari.hiretrack.repository.MockAttemptRepository;
import com.hari.hiretrack.repository.MockQuestionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class MockTestService {
    private final MockQuestionRepository questions;
    private final MockAttemptRepository attempts;
    private final AuditService audit;

    public MockTestService(MockQuestionRepository questions, MockAttemptRepository attempts, AuditService audit) {
        this.questions = questions; this.attempts = attempts; this.audit = audit;
    }

    public List<String> categories() {
        return questions.findAll().stream().map(MockQuestion::getCategory).distinct().sorted().toList();
    }

    public List<MockTestDto.QuestionResponse> questions(String category, int limit) {
        List<MockQuestion> list = new ArrayList<>(
                category == null || category.isBlank() || "All".equalsIgnoreCase(category)
                        ? questions.findAll() : questions.findByCategory(category));
        Collections.shuffle(list);
        return list.stream().limit(limit <= 0 ? 10 : limit)
                .map(q -> new MockTestDto.QuestionResponse(q.getId(), q.getCategory(), q.getQuestion(),
                        q.getOptionA(), q.getOptionB(), q.getOptionC(), q.getOptionD()))
                .toList();
    }

    public MockTestDto.SubmitResponse submit(MockTestDto.SubmitRequest request, String email) {
        List<MockTestDto.ResultItem> results = new ArrayList<>();
        int correct = 0;
        for (var entry : request.answers().entrySet()) {
            MockQuestion q = questions.findById(entry.getKey()).orElse(null);
            if (q == null) continue;
            boolean ok = q.getCorrectOption().equalsIgnoreCase(entry.getValue());
            if (ok) correct++;
            results.add(new MockTestDto.ResultItem(q.getId(), q.getQuestion(), entry.getValue(),
                    q.getCorrectOption(), ok, q.getExplanation()));
        }
        int total = results.size();
        int percent = total == 0 ? 0 : (int) Math.round(correct * 100.0 / total);
        attempts.save(new MockAttempt(email, request.category(), total, correct, percent,
                request.timeTakenSeconds()));
        audit.log(email, "MOCK_TEST", "MockAttempt", null,
                request.category() + " score " + percent + "%");
        return new MockTestDto.SubmitResponse(total, correct, percent, results);
    }

    public List<MockTestDto.AttemptResponse> history(String email) {
        return attempts.findByCandidateEmailOrderByAttemptedAtDesc(email).stream()
                .map(a -> new MockTestDto.AttemptResponse(a.getId(), a.getCategory(),
                        a.getTotalQuestions(), a.getCorrectAnswers(), a.getScorePercent(),
                        String.valueOf(a.getAttemptedAt())))
                .toList();
    }
}

