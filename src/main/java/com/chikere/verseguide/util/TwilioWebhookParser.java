package com.chikere.verseguide.util;

import java.util.Map;

public class TwilioWebhookParser {

    public static String getFrom(Map<String, String> params) {
        return params.getOrDefault("From", "").trim();
    }

    public static String getBody(Map<String, String> params) {
        return params.getOrDefault("Body", "").trim();
    }
}
