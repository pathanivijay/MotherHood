package com.motherhood.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    // Weekly pregnancy guidance
    public String getWeeklyUpdate(LocalDate dueDate) {
        long weeksRemaining = ChronoUnit.WEEKS.between(LocalDate.now(), dueDate);
        int currentWeek = (int) (40 - weeksRemaining);

        String prompt = """
                You are a compassionate pregnancy support assistant.
                Provide a gentle, supportive weekly pregnancy update for week %d.
                Include emotional reassurance and self-care tips.
                Avoid medical diagnosis.
                """.formatted(currentWeek);

        return chatClient.prompt(prompt).call().content();
    }

    // Emotional / journal support
    public String getSupportiveResponse(String userInput) {
        String prompt = """
                You are a kind, emotionally supportive pregnancy companion.
                Respond gently and empathetically to the following message:

                "%s"

                Avoid medical advice. Encourage self-care.
                """.formatted(userInput);

        return chatClient.prompt(prompt).call().content();
    }
}
