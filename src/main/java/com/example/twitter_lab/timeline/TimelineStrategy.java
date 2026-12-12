package com.example.twitter_lab.timeline;

import java.util.List;

import com.example.twitter_lab.tweet.Tweet;

public interface TimelineStrategy {
    String name();
    void onTweetPosted(Tweet tweet);
    List<Tweet> getTimeline(long userId, int limit);
}