package com.chatapp.dto;

import com.chatapp.model.Message;
import java.time.LocalDateTime;

public class ChatMessageDto {
    private Long id;
    private Long senderId;
    private String senderName;
    private Long receiverId;
    private Long groupId;
    private String content;
    private Message.MessageType type;
    private Message.MessageStatus status;
    private LocalDateTime timestamp;

    public Long getId() { return id; }
    public Long getSenderId() { return senderId; }
    public String getSenderName() { return senderName; }
    public Long getReceiverId() { return receiverId; }
    public Long getGroupId() { return groupId; }
    public String getContent() { return content; }
    public Message.MessageType getType() { return type; }
    public Message.MessageStatus getStatus() { return status; }
    public LocalDateTime getTimestamp() { return timestamp; }

    public void setId(Long id) { this.id = id; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    public void setReceiverId(Long receiverId) { this.receiverId = receiverId; }
    public void setGroupId(Long groupId) { this.groupId = groupId; }
    public void setContent(String content) { this.content = content; }
    public void setType(Message.MessageType type) { this.type = type; }
    public void setStatus(Message.MessageStatus status) { this.status = status; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
