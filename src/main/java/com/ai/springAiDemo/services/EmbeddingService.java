package com.ai.springAiDemo.services;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.EmbeddedDocument;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

@Service
@RequiredArgsConstructor
public class EmbeddingService {
    private final EmbeddingModel embeddingModel;
    private final VectorStore vectorStore;

    public int generateAndStoreEmbeddings(List<Document> chunks){
        List<String> text=chunks.stream()
                .map(Document::getText)
                .toList();

        List<float[]> vectors=embeddingModel.embed(text);
        List<EmbeddedDocument> embeddedDocuments= IntStream.range(0,chunks.size())
                .mapToObj(i->
                        new EmbeddedDocument(
                                chunks.get(i),
                                vectors.get(i)
                        )).toList();
        vectorStore.upsert(embeddedDocuments);
        return embeddedDocuments.size();
    }

    public List<Document> searchSimilarChunks(String question){
        float[] queryVector=embeddingModel.embed(question);
        SearchRequest searchRequest=SearchRequest.builder()
                .topK(3)
                .similarityThreshold(0.0)
                .build();
        return vectorStore.similaritySearch(queryVector,searchRequest);
    }

}
