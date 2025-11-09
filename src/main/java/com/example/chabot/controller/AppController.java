package com.example.chabot.controller;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.chabot.entities.Chat;
import com.example.chabot.repositories.ChatRepositories;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AppController {

    private final ChatRepositories repo;

    public AppController(ChatRepositories repo) {
        this.repo = repo;
    }

    // Save message and return only text
    @PostMapping("/messages")
    public ResponseEntity<String> saveMessage(@RequestBody MessageDto dto) {
        if (dto == null || dto.getContent() == null || dto.getContent().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Content cannot be empty");
        }

        Chat chat = new Chat();
        chat.setMessage(dto.getContent().trim());
        chat.setCreatedAt(OffsetDateTime.now());
        repo.save(chat);

        return ResponseEntity.ok(dto.getContent().trim()); // Return plain text
    }

    // Get recent messages as plain text list
    @GetMapping("/messages")
    public List<String> recent(@RequestParam(defaultValue = "20") int limit) {
        return repo.findAllByOrderByCreatedAtDesc(PageRequest.of(0, Math.max(1, Math.min(limit, 200))))
                   .stream()
                   .map(Chat::getMessage) // Only return message text
                   .collect(Collectors.toList());
    }

    // DTO
    public static class MessageDto {
        private String content;
        public String getContent(){ return content; }
        public void setContent(String content){ this.content = content; }
    }
}
