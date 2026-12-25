package com.ai.springAiDemo.repos;

import com.ai.springAiDemo.entities.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ConversationRepos extends JpaRepository<Conversation,Long> {
    List<Conversation> findAllByUserIdOrderByUpdatedAtDesc(String userId);
    Optional<Conversation> findBySessionIdAndUserId(String sessionId,String userId);
    void deleteBySessionIdAndUserId(String sessionId,String userId);

}
