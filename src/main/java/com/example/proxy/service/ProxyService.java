package com.example.proxy.service;


import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.proxy.model.CachedResponse;
import java.time.Duration;
import reactor.core.publisher.Mono;

@Service
public class ProxyService {

    
    private final WebClient webClient;
    private final Map<String, CachedResponse> cache = new ConcurrentHashMap<>();

    public ProxyService(WebClient webClient) {
        this.webClient = webClient;
    }

    private static final Duration TTL = Duration.ofSeconds(60);
    private final String origin = "https://dummyjson.com";
    private boolean isExpired(CachedResponse response) {

    return response.getCachedAt()
            .plus(TTL)
            .isBefore(Instant.now());
}
    public Mono<String> forwardRequest(String path) {
       
        

        String targetUrl = origin + path;
        CachedResponse cached = cache.get(targetUrl);
        System.out.println("Forwarding to: " + targetUrl);

        if (cached != null) {

        if (!isExpired(cached)) {

            System.out.println("CACHE HIT");

            return Mono.just(cached.getBody());
        }

        System.out.println("CACHE EXPIRED");

        cache.remove(targetUrl);
    }
        
        System.out.println("CACHE MISS");
        
        return webClient.get()
                        .uri(targetUrl)
                        .retrieve()
                        .bodyToMono(String.class).doOnNext(response -> {

                cache.put(
                        targetUrl,
                        new CachedResponse(
                                response,
                                Instant.now()
                        )
                );

                System.out.println("Saved to cache");
            });
    }

    public void cleanCache() {

    cache.clear();

    System.out.println("cache cleaned");
}
        


}
