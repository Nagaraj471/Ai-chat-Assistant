package com.ai.springAiDemo.controllers;

import com.ai.springAiDemo.dtos.ChatRequest;
import com.ai.springAiDemo.dtos.JobDetails;
import com.ai.springAiDemo.services.ChatServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {
    private final ChatServices chatServices;

    @PostMapping
    public String chat(
            @Valid @RequestBody ChatRequest chatRequest){
        return chatServices.chat(chatRequest.message(),chatRequest.aiRole());
    }

    @PostMapping("/analyzeJob")
    public JobDetails analyzeJob(@RequestBody String jobDescription){
        return chatServices.analyzeJob(jobDescription);
    }
}
