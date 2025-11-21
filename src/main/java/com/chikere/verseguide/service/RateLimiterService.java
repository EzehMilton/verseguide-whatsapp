package com.chikere.verseguide.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@Slf4j
public class RateLimiterService {

    private final int dailyLimit;

    // userId → usage object
    private final Map<String, UsageRecord> usageMap = new ConcurrentHashMap<>();

    public RateLimiterService(@Value("${rate.limit.daily:5}") int dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

    public boolean canMakeRequest(String userId) {
        return getRemainingRequests(userId) > 0;
    }

    public int recordUsage(String userId) {
        LocalDate today = LocalDate.now();
        UsageRecord record = usageMap.get(userId);

        if (record == null || !record.date.equals(today)) {
            usageMap.put(userId, new UsageRecord(today));
        } else {
            record.count.incrementAndGet();
        }

        return getRemainingRequests(userId);
    }

    public int getRemainingRequests(String userId) {
        UsageRecord record = usageMap.get(userId);
        if (record == null || !record.date.equals(LocalDate.now())) {
            return dailyLimit;
        }
        return Math.max(0, dailyLimit - record.count.get());
    }

    public int getDailyLimit() {
        return dailyLimit;
    }

    private static class UsageRecord {
        final LocalDate date;
        final AtomicInteger count;

        UsageRecord(LocalDate date) {
            this.date = date;
            this.count = new AtomicInteger(1);
        }
    }
}
