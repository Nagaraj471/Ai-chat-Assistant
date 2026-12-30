package com.ai.springAiDemo.services;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class TextChunkingService {

    public List<Document> splitIntoChunks(String text,String fileName){
        String documentId= UUID.randomUUID().toString();

        Document document=new Document(text,
                Map.of(
                        "documentId",documentId,
                        "fileName",fileName
                ));
        TokenTextSplitter splitter=TokenTextSplitter.builder()
                .withChunkSize(500)
                .withChunkOverlap(50)
                .build();

        return splitter.apply(List.of(document));

    }

}
