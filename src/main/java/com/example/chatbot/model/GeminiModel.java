package com.example.chatbot.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "chat")
public class GeminiModel {

    @Id
    private String id;

    private String request;
    private String response;
}
