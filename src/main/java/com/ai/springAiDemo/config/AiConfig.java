package com.ai.springAiDemo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean("sessionChatClient")
    public ChatClient chatClient(ChatClient.Builder builder,
                                 SessionService sessionService){
        return builder.defaultAdvisors(
                SessionAdvisors.builder(sessionService)
                        .build()
        ).build();
    }

    @Bean("titleChatClient")
    public ChatClient titleChatClient(
            ChatClient.Builder builder) {
        return builder.build();
    }
}
