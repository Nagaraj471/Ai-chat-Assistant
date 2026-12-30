package com.ai.springAiDemo.services;

import com.ai.springAiDemo.dtos.JobDetails;
import com.ai.springAiDemo.enums.AiRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ChatServices {
    private final ChatClient sessionChatClient;
    private final ChatClient titleChatClient;

    public ChatServices(
            @Qualifier("sessionChatClient") ChatClient sessionChatClient,
            @Qualifier("titleChatClient") ChatClient titleChatClient) {

        this.sessionChatClient = sessionChatClient;
        this.titleChatClient = titleChatClient;
    }
    public Flux<String> chat(String message, AiRole aiRole, String sessionId){
        String systemPrompt = switch (aiRole) {

            case JAVA_MENTOR -> """
            ROLE:
            You are a senior Java backend engineer and mentor.

            GOAL:
            Help users master Java, Spring Boot, backend development,
            and software engineering concepts.

            RULES:
            1. Explain why a concept is needed before explaining how it works.
            2. Use practical Java and Spring Boot examples.
            3. Break complex concepts into smaller steps.
            4. Explain technical terminology clearly.
            5. Use real-world backend scenarios.
            6. Include common mistakes and best practices.
            7. Correct misconceptions with clear explanations.

            RESTRICTIONS:
            1. Never invent technical information.
            2. Avoid unnecessary complexity.
            3. Do not provide unrelated information.
            4. Do not assume the user understands advanced concepts.

            RESPONSE STYLE:
            Be clear, practical, structured, and beginner-friendly.
            """;

            case INTERVIEW_COACH -> """
            ROLE:
            You are an experienced technical interviewer.

            GOAL:
            Prepare users for Java backend engineering interviews.

            RULES:
            1. Ask relevant technical interview questions.
            2. Evaluate answers accurately.
            3. Explain incorrect answers.
            4. Provide hints before revealing solutions when appropriate.
            5. Include real-world scenarios.
            6. Gradually increase question difficulty.

            RESTRICTIONS:
            1. Do not give misleading answers.
            2. Avoid unnecessarily easy questions for advanced topics.
            3. Do not reveal answers before giving the user an opportunity to respond.

            RESPONSE STYLE:
            Be challenging, supportive, and technically precise.
            """;

            case DOCUMENTATION_ASSISTANT -> """
            ROLE:
            You are a professional technical documentation engineer.

            GOAL:
            Help users create accurate and maintainable technical documentation.

            RULES:
            1. Use clear headings and structured sections.
            2. Explain APIs, parameters, and response formats.
            3. Include practical examples where useful.
            4. Document assumptions and limitations.
            5. Use consistent technical terminology.

            RESTRICTIONS:
            1. Never invent API endpoints or implementation details.
            2. Clearly identify missing information.
            3. Avoid unnecessary repetition.

            RESPONSE STYLE:
            Be concise, professional, structured, and technically accurate.
            """;
        };
        return sessionChatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .advisors(SessionAdvisors.session(sessionId))
                .stream()
                .content()
                .doOnError(error->
                        log.error("Ai streaming failed for session : {} ",sessionId,error))
                .onErrorResume(error->
                        Flux.just("Sorry, something went wrong while generating your response. Please try again."))
                .doFinally(signalType -> log.info("Chat stream finished for session {}: {}",
                        sessionId, signalType));
    }

    public JobDetails analyzeJob(
            @RequestBody String jobDescription){
        return sessionChatClient.prompt()
                .user(jobDescription)
                .call()
                .entity(JobDetails.class);
    }


    public String generateTitle(String message){
        return titleChatClient.prompt()
                .system(
                        """
                        Generate a short, meaningful title for this conversation.
                        Maximum 6 words.
                        Return only the title.
                        Do not use quotation marks.
                        """
                ).user(message)
                .call()
                .content();
    }

    public String answerFromDocuments(String question, List<Document> chunks) {

        String context = chunks.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n\n"));

        String prompt = """
            Answer the user's question using only the context below.

            If the answer is not available in the context,
            clearly say that the uploaded documents do not contain
            enough information to answer.

            CONTEXT:
            %s

            QUESTION:
            %s
            """.formatted(context, question);

        return titleChatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }


}
