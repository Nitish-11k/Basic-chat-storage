package com.example.chabot.repositories;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.chabot.entities.Chat;

public interface ChatRepositories extends JpaRepository<Chat, Long> {
  List<Chat> findAllByOrderByCreatedAtDesc(Pageable pageable);

}
