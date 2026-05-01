package com.fraud.detection.fraud.state;


import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Component
public class UserActivityStore {

    private final RedisTemplate<String, Object> redisTemplate;

    public UserActivityStore(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    private String txnKey(String userId) {
        return "user:" + userId + ":txns";
    }

    private String locationKey(String userId) {
        return "user:" + userId + ":location";
    }

    public void recordUserTxn(String userId, Instant timestamp, String location) {
        redisTemplate.opsForList().rightPush(txnKey(userId), timestamp.toString());

        // keep only last 20 transactions in memory
        redisTemplate.opsForList().trim(txnKey(userId), -20, -1);
        redisTemplate.opsForValue().set(locationKey(userId), location);

        // TTL := we dont have infinite memory ;)
        redisTemplate.expire(txnKey(userId), Duration.ofMinutes(10));
        redisTemplate.expire(locationKey(userId), Duration.ofMinutes(10));
    }

    public List<Instant> getRecentTxns(String userId) {
        List<Object> rawData = redisTemplate.opsForList().range(txnKey(userId), 0, -1);

        if (rawData == null ) return List.of();

        return rawData.stream()
                .map(obj -> Instant.parse(obj.toString()))
                .toList();
    }

    public String getLastLocation(String userId) {

        Object lastLocation = redisTemplate.opsForValue().get(locationKey(userId));

        return lastLocation != null ? lastLocation.toString() : null;

    }

}
