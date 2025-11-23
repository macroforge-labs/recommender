package com.macroforge.recommender.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.recommender.client.AnalyticsengineClient;
@RestController
@RequestMapping("/v2")
public class RecommenderController {
    private final AnalyticsengineClient analyticsengineClient;
    public RecommenderController(String unusedParam, AnalyticsengineClient analyticsengineClient) {
        this.analyticsengineClient = analyticsengineClient;
    }

    @GetMapping("/{id}")
    public String getRecommender(String unusedParam, @PathVariable String id) {
        String analyticsengineData = analyticsengineClient.fetchAnalyticsengine(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
