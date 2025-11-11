package com.ussd.redis;

import com.ussd.entity.UssdSession;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Optional;

@Service
public class UssdSessionStore {
    private final RedisTemplate<String,Object> redis;
    private final Duration ttl = Duration.ofMinutes(3);

    public UssdSessionStore(RedisTemplate<String,Object> redis) {
        this.redis = redis;
    }

    public void save(String sessionId, UssdSession session) {
        String key = key(sessionId);
        redis.opsForValue().set(key, session, ttl);
    }

    public Optional<UssdSession> get(String sessionId) {
        String key = key(sessionId);
        Object obj = redis.opsForValue().get(key);
        return Optional.ofNullable((UssdSession) obj);
    }

    public void delete(String sessionId) {
        redis.delete(key(sessionId));
    }

    private String key(String sessionId) {
        return "ussd:session:" + sessionId;
    }
}
