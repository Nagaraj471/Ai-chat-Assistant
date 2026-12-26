package com.ai.springAiDemo.controllers;

import com.ai.springAiDemo.dtos.ChatRequest;
import com.ai.springAiDemo.dtos.JobDetails;
import com.ai.springAiDemo.entities.Conversation;
import com.ai.springAiDemo.services.ChatServices;
import com.ai.springAiDemo.services.ConversationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {
    private final ChatServices chatServices;
    private final ConversationService conversationService;

    @PostMapping(value = "/{sessionId}",
    produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chat(
            @PathVariable String sessionId,
            @RequestParam String userId,
            @RequestBody @Valid ChatRequest chatRequest
    ){
        Conversation conversation=conversationService.getConversation(sessionId, userId)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Conversation not found"
                ));
        if ("New Conversation".equals(conversation.getTitle())){
            String title=chatServices.generateTitle(chatRequest.message());
            if (title != null && !title.isBlank()){
                conversationService.renameConversation(
                        sessionId,
                        userId,title.trim()
                );
            }
        }
        Flux<String> response=chatServices.chat(
                chatRequest.message(),
                conversation.getAiRole(),
                conversation.getSessionId()
        );
        return response;
    }

    @PostMapping("/analyzeJob")
    public JobDetails analyzeJob(@RequestBody String jobDescription){
        return chatServices.analyzeJob(jobDescription);
    }
}
