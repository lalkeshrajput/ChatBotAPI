package com.example.chatbot.service;

import com.example.chatbot.model.GeminiModel;
import com.example.chatbot.repository.GeminiRepository;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final GeminiRepository repo;

    public GeminiService(GeminiRepository repo) {
        this.repo = repo;
    }

    public void addRequest(String request, String response) {

        GeminiModel model = new GeminiModel();
        model.setRequest(request);
        model.setResponse(response);

        repo.save(model);
    }
}
