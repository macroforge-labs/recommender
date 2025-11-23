package com.macroforge.recommender.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.recommender.client.AnalyticsengineClient;
@RestController
@RequestMapping("/recommender")
public class RecommenderController {
    private final AnalyticsengineClient analyticsengineClient;
    public RecommenderController(AnalyticsengineClient analyticsengineClient) {
        this.analyticsengineClient = analyticsengineClient;
    }

    @GetMapping("/{id}")
    public String getRecommender(@PathVariable String id) {
        String analyticsengineData = analyticsengineClient.fetchAnalyticsengine(id);        return "recommender data for ID: " + id;
    }
}
