package com.chatapp.controller;

import com.chatapp.dto.ChatMessageDto;
import com.chatapp.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(ChatService chatService, SimpMessagingTemplate messagingTemplate) {
        this.chatService = chatService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.private")
    public void sendPrivateMessage(@Payload ChatMessageDto dto) {
        ChatMessageDto saved = chatService.saveMessage(dto);
        messagingTemplate.convertAndSendToUser(String.valueOf(dto.getReceiverId()), "/queue/messages", saved);
        messagingTemplate.convertAndSendToUser(String.valueOf(dto.getSenderId()), "/queue/messages", saved);
    }

    @MessageMapping("/chat.group")
    public void sendGroupMessage(@Payload ChatMessageDto dto) {
        ChatMessageDto saved = chatService.saveMessage(dto);
        messagingTemplate.convertAndSend("/topic/group/" + dto.getGroupId(), saved);
    }

    @GetMapping("/api/chat/history/{userId}/{otherId}")
    public ResponseEntity<List<ChatMessageDto>> getHistory(@PathVariable Long userId, @PathVariable Long otherId) {
        return ResponseEntity.ok(chatService.getConversation(userId, otherId));
    }

    @GetMapping("/api/chat/group/{groupId}")
    public ResponseEntity<List<ChatMessageDto>> getGroupHistory(@PathVariable Long groupId) {
        return ResponseEntity.ok(chatService.getGroupMessages(groupId));
    }
}
