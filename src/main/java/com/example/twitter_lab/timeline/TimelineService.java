package com.example.twitter_lab.timeline;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class TimelineService {
    private final Map<String, TimelineStrategy> strategies;
    private final TimelineProperties props;

    public TimelineService(List<TimelineStrategy> all, TimelineProperties props) {
        this.strategies = all.stream().collect(Collectors.toMap(TimelineStrategy::name, Function.identity()));
        this.props = props;
    }
    TimelineStrategy active() { return strategies.get(props.strategy()); }
}