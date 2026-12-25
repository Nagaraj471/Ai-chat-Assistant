package com.ai.springAiDemo.services;

import com.ai.springAiDemo.dtos.JobDetails;
import com.ai.springAiDemo.enums.AiRole;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class ChatServices {
    private final ChatClient chatClient;
    public String chat(String message, AiRole aiRole,String sessionId){
        String systemPrompt=switch (aiRole){
            case JAVA_MENTOR ->
                    "You are a senior Java developer. Explain concepts to beginners using practical examples.";
            case INTERVIEW_COACH ->
                    "You are a technical interview coach. Ask challenging questions and explain answers clearly.";

            case DOCUMENTATION_ASSISTANT ->
                    "You are a technical documentation assistant. Provide clear, structured and accurate documentation.";
        };
        return chatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .content();
    }

    public JobDetails analyzeJob(
            @RequestBody String jobDescription){
        return chatClient.prompt()
                .user(jobDescription)
                .call()
                .entity(JobDetails.class);
    }


}
