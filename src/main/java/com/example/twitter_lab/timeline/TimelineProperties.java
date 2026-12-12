package com.example.twitter_lab.timeline;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "timeline")
public class TimelineProperties {
    private String strategy = "default";

    public String strategy() { return strategy; }
    public void setStrategy(String strategy) { this.strategy = strategy; }
}
