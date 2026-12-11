package com.ai.springAiDemo.controllers;

import com.ai.springAiDemo.dtos.TopicSummary;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.ai.springAiDemo.dtos.ChatRequest;
import com.ai.springAiDemo.dtos.ChatResponse;
import com.ai.springAiDemo.services.ChatService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/chat")
@AllArgsConstructor
public class ChatController {
    private final ChatService chatService;

    @PostMapping
    public ResponseEntity<ChatResponse> chat(
            @RequestBody ChatRequest chatRequest
    ){
        String reply = chatService.ask(chatRequest.message());
        return ResponseEntity.ok(new ChatResponse(reply));
    }

    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public ResponseEntity<Flux<String>> stream(@RequestBody ChatRequest request) {
        if (request == null || request.message() == null || request.message().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(chatService.stream(request.message()));
    }

    @PostMapping("/summary")
    public ResponseEntity<TopicSummary> summary(@RequestBody ChatRequest request) {
        if (request == null || request.message() == null || request.message().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(chatService.analyze(request.message()));
    }
}
