package com.ai.springAiDemo.services;

import com.ai.springAiDemo.exceptions.IllegalArgumentException;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class PdfExtractionService {

    public String extractText(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File should not be empty");
        }
        String fileName = file.getOriginalFilename();
        if (fileName == null || !fileName.toLowerCase().endsWith(".pdf")) {
            throw new IllegalArgumentException("uploaded file should be pdf");
        }

        byte fileBytes[] = file.getBytes();
        if (fileBytes.length < 5 ||
                !new String(fileBytes, 0, 5, java.nio.charset.StandardCharsets.US_ASCII)
                        .equals("%PDF-")) {
            throw new IllegalArgumentException("Invalid PDF file");
        }

        try (PDDocument pdDocument = Loader.loadPDF(fileBytes)) {
            PDFTextStripper pdfTextStripper = new PDFTextStripper();
            String extractedText = pdfTextStripper.getText(pdDocument);
            if (extractedText == null || extractedText.isBlank()) {
                throw new IllegalArgumentException(
                        "No extractable text found. This may be a scanned PDF."
                );
            }
            return extractedText;
        }

    }
}
