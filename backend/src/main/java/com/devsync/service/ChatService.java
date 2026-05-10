package com.devsync.service;

import com.devsync.model.ChatMessageEntity;

import com.devsync.repository.ChatRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

@RequiredArgsConstructor
public class ChatService {

    private final ChatRepository chatRepository;

    public ChatMessageEntity saveMessage(
            ChatMessageEntity message) {

        return chatRepository.save(message);
    }

    public List<ChatMessageEntity> getAllMessages() {

        return chatRepository.findAll();
    }
}