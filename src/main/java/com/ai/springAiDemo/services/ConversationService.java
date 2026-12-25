package com.ai.springAiDemo.services;

import com.ai.springAiDemo.entities.Conversation;
import com.ai.springAiDemo.enums.AiRole;
import com.ai.springAiDemo.repos.ConversationRepos;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.session.SessionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ConversationService {

    private final ConversationRepos conversationRepository;
    private final SessionService sessionService;


    public Conversation createConversation(String userId, AiRole aiRole) {

        Conversation conversation = new Conversation();

        conversation.setSessionId(UUID.randomUUID().toString());
        conversation.setUserId(userId);
        conversation.setAiRole(aiRole);
        conversation.setTitle("New Conversation");

        return conversationRepository.save(conversation);
    }

    public List<Conversation> getUserConversations(String userId) {

        return conversationRepository
                .findAllByUserIdOrderByUpdatedAtDesc(userId);
    }


    public Optional<Conversation> getConversation(
            String sessionId, String userId) {

        return conversationRepository
                .findBySessionIdAndUserId(sessionId, userId);
    }

    public Optional<Conversation> renameConversation(
            String sessionId, String userId, String newTitle) {

        return conversationRepository
                .findBySessionIdAndUserId(sessionId, userId)
                .map(conversation -> {
                    conversation.setTitle(newTitle);
                    return conversationRepository.save(conversation);
                });
    }

    public boolean deleteConversation(String sessionId, String userId) {

        Optional<Conversation> conversation =
                conversationRepository
                        .findBySessionIdAndUserId(sessionId, userId);

        if (conversation.isEmpty()) {
            return false;
        }
        if (sessionService.findById(sessionId) != null){
            sessionService.delete(sessionId);
        }
        conversationRepository.delete(conversation.get());
        return true;
    }
}