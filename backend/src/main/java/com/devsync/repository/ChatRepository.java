package com.devsync.repository;

import com.devsync.model.ChatMessageEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatRepository
        extends JpaRepository<ChatMessageEntity, Long> {
}