package com.macroforge.recommender.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class AnalyticsengineClient {

    private final WebClient client = WebClient.create("http://analytics-engine:8080");

    public String fetchAnalyticsengine(String id) {
        return client.get()
                .uri("/v2/analyticsengine/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
