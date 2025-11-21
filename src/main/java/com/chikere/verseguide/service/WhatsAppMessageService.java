package com.chikere.verseguide.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WhatsAppMessageService {

    private static final int MAX_QUERY_LENGTH = 200;

    private final RateLimiterService rateLimiterService;
    private final VerseService verseService;

    public String handleIncomingMessage(String userId, String text) {

        if (text == null || text.isBlank()) {
            return "⚠️ Please enter a word or phrase to search for Bible verses.";
        }

        String query = text.trim();

        if (query.length() > MAX_QUERY_LENGTH) {
            return "⚠️ Your query is too long. Please keep it under 200 characters.";
        }

        // rate limit
        if (!rateLimiterService.canMakeRequest(userId)) {
            return "⚠️ You've reached your daily limit of " +
                    rateLimiterService.getDailyLimit() + " requests.\n" +
                    "Your plan resets at midnight. 🙏\n\n" +
                    "Reply *status* to see remaining requests.";
        }

        int remainingAfterUse = rateLimiterService.recordUsage(userId);

        // Call your AI Verse logic
        String verseResponse = verseService.generateResponse(userId, query);

        verseResponse += "\n\n📊 Requests left today: *" +
                remainingAfterUse + "/" + rateLimiterService.getDailyLimit() + "*";

        return verseResponse;
    }

    public String handleStatus(String userId) {
        int remaining = rateLimiterService.getRemainingRequests(userId);
        int used = rateLimiterService.getDailyLimit() - remaining;

        return """
                📊 *Daily Status (Free Plan)*

                ✅ Used: %d request(s)
                🔄 Remaining: %d request(s)
                📅 Limit: %d per day
                🕐 Resets at midnight
                """.formatted(used, remaining, rateLimiterService.getDailyLimit());
    }
}
