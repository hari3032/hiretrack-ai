package com.hari.hiretrack.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hari.hiretrack.dto.MockTestDto;
import com.hari.hiretrack.service.MockTestService;
import java.util.List;

@RestController
@RequestMapping("/api/mock-tests")
public class MockTestController {
    private final MockTestService mockTests;
    public MockTestController(MockTestService mockTests) { this.mockTests = mockTests; }

    @GetMapping("/categories")
    public List<String> categories() { return mockTests.categories(); }

    @GetMapping("/questions")
    public List<MockTestDto.QuestionResponse> questions(
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "10") int limit) {
        return mockTests.questions(category, limit);
    }

    @PostMapping("/submit")
    public MockTestDto.SubmitResponse submit(@RequestBody MockTestDto.SubmitRequest request,
                                             HttpServletRequest http) {
        return mockTests.submit(request, (String) http.getAttribute("userEmail"));
    }

    @GetMapping("/history")
    public List<MockTestDto.AttemptResponse> history(HttpServletRequest http) {
        return mockTests.history((String) http.getAttribute("userEmail"));
    }
}

