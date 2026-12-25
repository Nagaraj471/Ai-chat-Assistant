package com.ai.springAiDemo.controllers;

import com.ai.springAiDemo.entities.Conversation;
import com.ai.springAiDemo.enums.AiRole;
import com.ai.springAiDemo.services.ConversationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/conversations")
@RequiredArgsConstructor
public class ConversationController {

    private final ConversationService conversationService;


    @PostMapping
    public ResponseEntity<Conversation> createConversation(
            @RequestParam String userId,
            @RequestParam AiRole aiRole) {

        Conversation conversation =
                conversationService.createConversation(userId, aiRole);

        return ResponseEntity.status(HttpStatus.CREATED).body(conversation);
    }


    @GetMapping
    public ResponseEntity<List<Conversation>> getUserConversations(
            @RequestParam String userId) {

        return ResponseEntity.ok(
                conversationService.getUserConversations(userId)
        );
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<Conversation> getConversation(
            @PathVariable String sessionId,
            @RequestParam String userId) {

        return conversationService.getConversation(sessionId, userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PatchMapping("/{sessionId}")
    public ResponseEntity<Conversation> renameConversation(
            @PathVariable String sessionId,
            @RequestParam String userId,
            @RequestParam String newTitle) {

        return conversationService
                .renameConversation(sessionId, userId, newTitle)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Delete conversation
    @DeleteMapping("/{sessionId}")
    public ResponseEntity<Map<String, String>> deleteConversation(
            @PathVariable String sessionId,
            @RequestParam String userId) {

        boolean deleted =
                conversationService.deleteConversation(sessionId, userId);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                Map.of("message", "Conversation deleted successfully")
        );
    }
}