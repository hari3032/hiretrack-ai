package com.hari.hiretrack.service;

import com.hari.hiretrack.dto.ChatDto;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * AI Career Assistant. With OPENAI_API_KEY set, Spring AI ChatClient answers;
 * otherwise the built-in rule-based assistant answers and the response mode
 * says "built-in-assistant" honestly.
 */
@Service
public class AiCareerService {
    private static final String SYSTEM_PROMPT = """
            You are HireTrack AI, a career coach for Indian fresher candidates targeting
            Java Full Stack and QA/automation testing roles. Help with interview preparation
            (Core Java, Spring Boot, Hibernate, MySQL, React.js, Selenium, TestNG, manual
            testing, REST Assured, Postman), cover letters, resume improvement, skill gaps
            and study plans. Be practical, structured and encouraging. Never advise paying
            a fee for a job. Never invent experience the candidate does not have.
            """;

    private final ObjectProvider<ChatClient.Builder> chatClientBuilder;
    private final String apiKey;

    public AiCareerService(ObjectProvider<ChatClient.Builder> chatClientBuilder,
                           @Value("${spring.ai.openai.api-key:}") String apiKey) {
        this.chatClientBuilder = chatClientBuilder;
        this.apiKey = apiKey;
    }

    public ChatDto.ChatResponse chat(ChatDto.ChatRequest request) {
        if (apiKey != null && !apiKey.isBlank() && !"demo-mode-no-key".equals(apiKey)) {
            try {
                String userText = request.context() == null || request.context().isBlank()
                        ? request.message()
                        : request.message() + "\nContext: " + request.context();
                String reply = chatClientBuilder.getObject().build().prompt()
                        .system(SYSTEM_PROMPT).user(userText).call().content();
                if (reply != null && !reply.isBlank()) {
                    return new ChatDto.ChatResponse(reply, "spring-ai");
                }
            } catch (Exception ex) {
                System.out.println("Spring AI call failed, using fallback: " + ex.getMessage());
            }
        }
        return new ChatDto.ChatResponse(
                BuiltInCareerAssistant.answer(request.message(), request.context()),
                "built-in-assistant");
    }
}

