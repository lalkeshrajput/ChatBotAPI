package com.example.chatbot.controller;

import com.example.chatbot.DTO.GeminiRequestDTO;
import com.example.chatbot.service.GeminiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gemini")
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/ask")
    public String ask(@RequestBody GeminiRequestDTO dto) {

        geminiService.addRequest(dto.getRequest(), dto.getResponse());

        return "Saved Successfully";
    }
}
