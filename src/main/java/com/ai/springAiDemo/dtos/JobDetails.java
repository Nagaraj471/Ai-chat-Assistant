package com.ai.springAiDemo.dtos;

import java.util.List;

public record JobDetails(
        String jobTitle,
        List<String> requiredSkills,
        List<String> preferredSkills,
        String experience
) {
}
