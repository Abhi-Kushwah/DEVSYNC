package com.devsync.controller;

import com.devsync.model.ChatMessage;
import com.devsync.model.ChatMessageEntity;

import com.devsync.service.ChatService;

import lombok.RequiredArgsConstructor;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller

@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @MessageMapping("/sendMessage")

    @SendTo("/topic/messages")

    public ChatMessage sendMessage(
            ChatMessage message) {

        ChatMessageEntity entity = ChatMessageEntity.builder()

                .sender(message.getSender())

                .content(message.getContent())

                .timestamp(message.getTimestamp())

                .build();

        chatService.saveMessage(entity);

        return message;
    }

    @MessageMapping("/typing")

    @SendTo("/topic/typing")

    public String typing(String user) {

        return user;
    }
}