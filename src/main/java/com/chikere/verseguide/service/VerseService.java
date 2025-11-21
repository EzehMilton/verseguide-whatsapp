package com.chikere.verseguide.service;

import com.chikere.verseguide.util.PromptLoader;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class VerseService {

    private final ChatClient chatClient;
    private final PromptLoader promptLoader;

    /**
     * Generate verse + reflection using Spring AI + your prompt template.
     *
     * @param userId WhatsApp user number
     * @param query User's question or topic
     * @return AI-generated verse + reflection text
     */
    public String generateResponse(String userId, String query) {
        try {
            String promptTemplate = promptLoader.loadPrompt("verse_prompt.txt");

            // Build full prompt text by injecting the user's query
            String promptText = String.format(promptTemplate, query);

            Prompt prompt = new Prompt(new UserMessage(promptText));

            return chatClient.prompt(prompt)
                    .call()
                    .content();

        } catch (Exception e) {
            log.error("Failed to generate verse for user {} with query '{}'", userId, query, e);
            return """
                   ❌ Sorry, I couldn't find a verse for that right now.
                   Please try again in a moment. 🙏
                   """;
        }
    }
}
