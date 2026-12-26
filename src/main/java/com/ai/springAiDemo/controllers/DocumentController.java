package com.ai.springAiDemo.controllers;

import com.ai.springAiDemo.services.PdfExtractionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {
        private final PdfExtractionService pdfExtractionService;

        @PostMapping("/extract")
        public ResponseEntity<String> extractPdf(
                @RequestParam("file")MultipartFile file
                ) throws IOException {
            String extractedText= pdfExtractionService.extractText(file);
            return ResponseEntity.ok(extractedText);
        }
}
