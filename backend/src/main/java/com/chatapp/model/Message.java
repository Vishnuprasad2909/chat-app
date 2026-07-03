package com.chatapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sender_id", nullable = false)
    private User sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private User receiver;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    private MessageType type = MessageType.TEXT;

    @Enumerated(EnumType.STRING)
    private MessageStatus status = MessageStatus.SENT;

    private LocalDateTime timestamp = LocalDateTime.now();

    public enum MessageType { TEXT, IMAGE, FILE }
    public enum MessageStatus { SENT, DELIVERED, READ }

    public Message() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id; private User sender; private User receiver; private Group group;
        private String content; private MessageType type = MessageType.TEXT;
        private MessageStatus status = MessageStatus.SENT; private LocalDateTime timestamp = LocalDateTime.now();

        public Builder sender(User sender) { this.sender = sender; return this; }
        public Builder receiver(User receiver) { this.receiver = receiver; return this; }
        public Builder group(Group group) { this.group = group; return this; }
        public Builder content(String content) { this.content = content; return this; }
        public Builder type(MessageType type) { this.type = type; return this; }
        public Builder status(MessageStatus status) { this.status = status; return this; }
        public Message build() {
            Message m = new Message();
            m.id = id; m.sender = sender; m.receiver = receiver; m.group = group;
            m.content = content; m.type = type; m.status = status; m.timestamp = timestamp;
            return m;
        }
    }

    public Long getId() { return id; }
    public User getSender() { return sender; }
    public User getReceiver() { return receiver; }
    public Group getGroup() { return group; }
    public String getContent() { return content; }
    public MessageType getType() { return type; }
    public MessageStatus getStatus() { return status; }
    public LocalDateTime getTimestamp() { return timestamp; }

    public void setId(Long id) { this.id = id; }
    public void setSender(User sender) { this.sender = sender; }
    public void setReceiver(User receiver) { this.receiver = receiver; }
    public void setGroup(Group group) { this.group = group; }
    public void setContent(String content) { this.content = content; }
    public void setType(MessageType type) { this.type = type; }
    public void setStatus(MessageStatus status) { this.status = status; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
