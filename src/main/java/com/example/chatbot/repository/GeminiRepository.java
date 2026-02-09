package com.example.chatbot.repository;

import com.example.chatbot.model.GeminiModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GeminiRepository extends MongoRepository<GeminiModel, String> {
}
