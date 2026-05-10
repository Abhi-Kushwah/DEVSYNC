package com.devsync.controller;

import com.devsync.model.ChatMessageEntity;

import com.devsync.service.ChatService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/chat")

@RequiredArgsConstructor
public class ChatRestController {

    private final ChatService chatService;

    @GetMapping("/messages")

    public List<ChatMessageEntity> getMessages() {

        return chatService
                .getAllMessages();
    }
}