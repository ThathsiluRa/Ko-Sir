package com.tutorconnect.ai;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * AI feature controller — placeholder for Javeen's implementation.
 * Author: Javeen
 *
 * Planned endpoints:
 *   POST /api/ai/recommend  — recommend tutors based on student profile
 *   POST /api/ai/chat       — AI tutoring chatbot
 *   GET  /api/ai/insights   — generate learning insights for a student
 */
@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    /** Tutor recommendation endpoint — to be implemented by Javeen. */
    @PostMapping("/recommend")
    public ResponseEntity<?> recommend(@RequestBody Map<String, Object> body) {
        // TODO (Javeen): implement AI-powered tutor recommendation
        return ResponseEntity.ok(Map.of("message", "AI recommendation coming soon."));
    }

    /** Chatbot endpoint — to be implemented by Javeen. */
    @PostMapping("/chat")
    public ResponseEntity<?> chat(@RequestBody Map<String, String> body) {
        // TODO (Javeen): integrate LLM API here
        return ResponseEntity.ok(Map.of("reply", "AI chatbot coming soon."));
    }
}
