package com.example.proxy.controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
 
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import com.example.proxy.service.ProxyService;
import org.springframework.http.server.reactive.ServerHttpRequest;
@RestController
public class ProxyController {
    private final ProxyService proxyService;
    public ProxyController(ProxyService proxyService) {
        this.proxyService = proxyService;
    }
    @GetMapping("/**")
    public Mono<String> proxy(ServerHttpRequest request) {
        String incomingPath = request.getURI().getPath();
        return proxyService.forwardRequest(incomingPath);
    }
    @DeleteMapping("/clear")
    public void clearCache() {
        proxyService.cleanCache();
    }
}
