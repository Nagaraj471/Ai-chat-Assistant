package com.ai.springAiDemo.controllers;

import com.ai.springAiDemo.services.ChatServices;
import com.ai.springAiDemo.services.EmbeddingService;
import com.ai.springAiDemo.services.PdfExtractionService;
import com.ai.springAiDemo.services.TextChunkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {
    private final PdfExtractionService pdfExtractionService;
    private final TextChunkingService textChunkingService;
    private final EmbeddingService embeddingService;
    private final ChatServices chatServices;

    @PostMapping("/extract")
    public ResponseEntity<String> extractPdf(
            @RequestParam("file") MultipartFile file
    ) throws IOException {
        String extractedText = pdfExtractionService.extractText(file);
        return ResponseEntity.ok(extractedText);
    }

    @PostMapping("/chunks")
    public ResponseEntity<List<Document>> extractAndChunk(
            @RequestParam("file") MultipartFile file
    ) throws IOException {
        String extractedText = pdfExtractionService.extractText(file);
        List<Document> chunks = textChunkingService.splitIntoChunks(extractedText, file.getOriginalFilename());
        return ResponseEntity.ok(chunks);
    }

    @PostMapping("/store")
    public ResponseEntity<Map<String, Object>> storePdf(
            @RequestParam("file") MultipartFile file) throws IOException {

        String text = pdfExtractionService.extractText(file);

        List<Document> chunks = textChunkingService.splitIntoChunks(
                text,
                file.getOriginalFilename()
        );

        int storedChunks =
                embeddingService.generateAndStoreEmbeddings(chunks);

        return ResponseEntity.ok(Map.of(
                "message", "PDF chunks stored successfully",
                "storedChunks", storedChunks
        ));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Document>> search(
            @RequestParam String question) {

        return ResponseEntity.ok(
                embeddingService.searchSimilarChunks(question)
        );
    }

    @PostMapping("/ask")
    public ResponseEntity<String> askQuestion(
            @RequestParam String question) {

        List<Document> chunks =
                embeddingService.searchSimilarChunks(question);

        String answer =
                chatServices.answerFromDocuments(question, chunks);

        return ResponseEntity.ok(answer);
    }

    }

