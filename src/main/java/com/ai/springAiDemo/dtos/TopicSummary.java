package com.ai.springAiDemo.dtos;

import java.util.List;

public record TopicSummary(
        String topic,
        String takeAway,
        List<String> nextSteps
) {
}
