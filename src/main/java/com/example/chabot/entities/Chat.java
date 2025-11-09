package com.example.chabot.entities;

import java.time.OffsetDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "chats")
public class Chat {
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private String message;
  private OffsetDateTime createdAt = OffsetDateTime.now();

    public Chat(Long id, String message) {
        this.id = id;
        this.message = message;
    }
  
    public Chat() {
      //TODO Auto-generated constructor stub
    }

    public Long getId() {
      return id;
    }
    public void setId(Long id) {
      this.id = id;
    }
    public void setMessage(String message) {
      this.message = message;
    }
    public void setCreatedAt(OffsetDateTime createdAt) {
      this.createdAt = createdAt;
    }
    public String getMessage() {
      return message;
    }
    public OffsetDateTime getCreatedAt() {
      return createdAt;
    }
  


}
