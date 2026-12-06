
package com.example.campuslostfound.config;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenBlacklist {

    // 保存 Token 及其过期时间
    private final Map<String, Long> blacklist =
            new ConcurrentHashMap<>();

    // 将 Token 加入黑名单
    public void add(String token, long expirationTime) {

        // 先清理已经过期的 Token
        cleanExpiredTokens();

        // 只保存尚未过期的 Token
        if (expirationTime > System.currentTimeMillis()) {
            blacklist.put(token, expirationTime);
        }
    }

    // 判断 Token 是否在黑名单中
    public boolean contains(String token) {

        Long expirationTime = blacklist.get(token);

        if (expirationTime == null) {
            return false;
        }

        // 如果 Token 已经过期，就从黑名单移除
        if (expirationTime <= System.currentTimeMillis()) {
            blacklist.remove(token, expirationTime);
            return false;
        }

        return true;
    }

    // 每隔一分钟清理一次过期 Token
    @Scheduled(fixedRate = 60000)
    public void cleanExpiredTokens() {

        long now = System.currentTimeMillis();

        blacklist.entrySet().removeIf(
                entry -> entry.getValue() <= now
        );
    }
}
