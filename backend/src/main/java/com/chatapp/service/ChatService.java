package com.chatapp.service;

import com.chatapp.dto.ChatMessageDto;
import com.chatapp.model.*;
import com.chatapp.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;

    public ChatService(MessageRepository messageRepository, UserRepository userRepository,
                       GroupRepository groupRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
    }

    public ChatMessageDto saveMessage(ChatMessageDto dto) {
        User sender = userRepository.findById(dto.getSenderId()).orElseThrow();

        Message message = Message.builder()
                .sender(sender)
                .content(dto.getContent())
                .type(dto.getType() != null ? dto.getType() : Message.MessageType.TEXT)
                .build();

        if (dto.getReceiverId() != null)
            message.setReceiver(userRepository.findById(dto.getReceiverId()).orElseThrow());
        if (dto.getGroupId() != null)
            message.setGroup(groupRepository.findById(dto.getGroupId()).orElseThrow());

        return toDto(messageRepository.save(message));
    }

    public List<ChatMessageDto> getConversation(Long userId, Long otherId) {
        return messageRepository.findConversation(userId, otherId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<ChatMessageDto> getGroupMessages(Long groupId) {
        return messageRepository.findByGroupIdOrderByTimestampAsc(groupId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    private ChatMessageDto toDto(Message m) {
        ChatMessageDto dto = new ChatMessageDto();
        dto.setId(m.getId());
        dto.setSenderId(m.getSender().getId());
        dto.setSenderName(m.getSender().getName());
        if (m.getReceiver() != null) dto.setReceiverId(m.getReceiver().getId());
        if (m.getGroup() != null) dto.setGroupId(m.getGroup().getId());
        dto.setContent(m.getContent());
        dto.setType(m.getType());
        dto.setStatus(m.getStatus());
        dto.setTimestamp(m.getTimestamp());
        return dto;
    }
}
