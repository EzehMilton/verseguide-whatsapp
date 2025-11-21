package com.chikere.verseguide.util;

public class MessageSanitizer {

    public static String clean(String input) {
        if (input == null) return "";
        return input.trim().replaceAll("\\s+", " ");
    }
}
