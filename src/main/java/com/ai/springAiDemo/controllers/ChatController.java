package com.ai.springAiDemo.controllers;

import com.ai.springAiDemo.dtos.ChatRequest;
import com.ai.springAiDemo.dtos.JobDetails;
import com.ai.springAiDemo.entities.Conversation;
import com.ai.springAiDemo.services.ChatServices;
import com.ai.springAiDemo.services.ConversationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {
    private final ChatServices chatServices;
    private final ConversationService conversationService;

    @PostMapping("/{sessionId}")
    public ResponseEntity<String> chat(
            @PathVariable String sessionId,
            @RequestParam String userId,
            @RequestBody @Valid ChatRequest chatRequest
    ){
        Conversation conversation=conversationService.getConversation(sessionId, userId)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Conversation not found"
                ));
        String response=chatServices.chat(
                chatRequest.message(),
                conversation.getAiRole(),
                conversation.getSessionId()
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/analyzeJob")
    public JobDetails analyzeJob(@RequestBody String jobDescription){
        return chatServices.analyzeJob(jobDescription);
    }
}
