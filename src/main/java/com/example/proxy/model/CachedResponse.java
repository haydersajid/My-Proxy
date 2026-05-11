package com.example.proxy.model;

import java.time.Instant;

public class CachedResponse {
    
    private final String body;
    private final Instant cachedAt;

    public CachedResponse(String body, Instant cachedAt) {
        this.body = body;
        this.cachedAt = cachedAt;
    }

    public String getBody() {
        return body;
    }

    public Instant getCachedAt() {
        return cachedAt;
    }
}
