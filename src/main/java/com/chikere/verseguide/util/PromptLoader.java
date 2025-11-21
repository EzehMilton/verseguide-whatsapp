package com.chikere.verseguide.util;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Component
public class PromptLoader {

    public String loadPrompt(String filename) {
        String path = "prompts/" + filename;

        try (InputStream inputStream = new ClassPathResource(path).getInputStream()) {
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new PromptLoadException("Failed to load prompt file: " + path, e);
        }
    }

    public static class PromptLoadException extends RuntimeException {
        public PromptLoadException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
