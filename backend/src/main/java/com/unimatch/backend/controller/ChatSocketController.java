package com.unimatch.backend.controller;

import com.unimatch.backend.dto.ChatMessageSocketRequest;
import com.unimatch.backend.dto.ChatMessageSocketResponse;
import com.unimatch.backend.service.ChatService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatSocketController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatSocketController(ChatService chatService, SimpMessagingTemplate messagingTemplate) {
        this.chatService = chatService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.send")
    public void sendMessage(ChatMessageSocketRequest request) {
        System.out.println("=== WebSocket message received ===");
        System.out.println("matchId: " + request.getMatchId());
        System.out.println("senderId: " + request.getSenderId());
        System.out.println("content: " + request.getContent());

        ChatMessageSocketResponse savedMessage =
                chatService.sendSocketMessage(
                        request.getSenderId(),
                        request.getMatchId(),
                        request.getContent()
                );

        System.out.println("=== WebSocket message saved ===");
        System.out.println("messageId: " + savedMessage.getMessageId());

        messagingTemplate.convertAndSend(
                "/topic/chat/" + request.getMatchId(),
                savedMessage
        );

        System.out.println("=== WebSocket message broadcasted ===");
    }
}