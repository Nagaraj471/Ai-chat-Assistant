package com.ai.springAiDemo.services;

import com.ai.springAiDemo.dtos.TopicSummary;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatService {
    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.defaultSystem(
                "You are a concise, accurate engineering assistant. State uncertainty clearly.")
                .build();
    }

    public String ask(String message){
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    public Flux<String> stream(String message){
            return chatClient.prompt()
                    .user(message)
                    .stream()
                    .content();
    }
    public TopicSummary analyze(String message){
        return chatClient.prompt()
                .user("Summarize the engineering topic and give actionable next steps: " + message)
                .call()
                .entity(TopicSummary.class);
    }
}
