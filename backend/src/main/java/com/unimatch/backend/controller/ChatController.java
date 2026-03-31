package com.unimatch.backend.controller;

import com.unimatch.backend.dto.ChatRoomResponse;
import com.unimatch.backend.dto.MessageResponse;
import com.unimatch.backend.dto.MessageSendRequest;
import com.unimatch.backend.service.ChatService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import com.unimatch.backend.dto.MessageSendByTokenRequest;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/chats")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/messages")
    public MessageResponse sendMessage(@RequestBody MessageSendRequest request) {
        return chatService.sendMessage(request);
    }

    @GetMapping("/messages")
    public List<MessageResponse> getMessages(@RequestParam Long matchId) {
        return chatService.getMessages(matchId);
    }

    @GetMapping("/rooms")
    public List<ChatRoomResponse> getChatRooms(@RequestParam Long userId) {
        return chatService.getChatRooms(userId);
    }

    @GetMapping("/rooms/me")
    public List<ChatRoomResponse> getMyChatRooms(HttpServletRequest request) {
        Object userIdObj = request.getAttribute("userId");

        if (userIdObj == null) {
            throw new com.unimatch.backend.exception.UnauthorizedException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;
        return chatService.getChatRooms(userId);
    }
    @PostMapping("/messages/me")
    public MessageResponse sendMessageByToken(@RequestBody MessageSendByTokenRequest request,
                                              HttpServletRequest httpServletRequest) {
        Object userIdObj = httpServletRequest.getAttribute("userId");

        if (userIdObj == null) {
            throw new com.unimatch.backend.exception.UnauthorizedException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;

        return chatService.sendMessageByToken(
                userId,
                request.getMatchId(),
                request.getContent()
        );
    }
}