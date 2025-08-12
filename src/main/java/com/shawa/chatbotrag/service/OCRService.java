package com.shawa.chatbotrag.service;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;

@Service
public class OCRService {

    private static final Logger log = LoggerFactory.getLogger(OCRService.class);
    private final Tesseract tesseract;

    public OCRService() {
        tesseract = new Tesseract();
        tesseract.setDatapath("C://Program Files//Tesseract-OCR//tessdata"); 
        tesseract.setLanguage("ind");
        tesseract.setPageSegMode(6);
    }
    public String extractText(BufferedImage image) {
        try {
            String text = tesseract.doOCR(image);
            text = cleanExtractedText(text);
            text = preserveStructure(text);
            return text;
        } catch (TesseractException e) {
            log.error("Error during OCR processing for image: ", e);
            return "";
        }
    }

    private String cleanExtractedText(String extractedText) {
    extractedText = extractedText.replaceAll("\\d+\\.\\s*", "");      
    extractedText = extractedText.replaceAll("[a-zA-Z]+\\.", "");     
    extractedText = extractedText.replaceAll("\\n{2,}", "\n");       
    extractedText = extractedText.replaceAll("(?m)^[ \\t]+", "");    
    extractedText = extractedText.replaceAll("  +", " ");           
    extractedText = extractedText.replaceAll("([.,;!?:])", "$1 ");    
    return extractedText.trim();
    }

    private String preserveStructure(String text) {
        text = text.replaceAll("(?m)^\\s*(BAB\\s+[IVXLCDM]+)", "\n\n$1");
        text = text.replaceAll("(?m)^\\s*(Bagian\\s+[A-Za-z]+)", "\n\n$1");
        text = text.replaceAll("(?m)^\\s*(Pasal\\s+\\d+)", "\n\n$1");
        text = text.replaceAll("(?m)(?<=\\S)\\s*\\((\\d+)\\)", "\n($1)");
        text = text.replaceAll("(?m)(?<=\\n)([a-z])\\.", "\n$1.");
        return text;
    }
}

