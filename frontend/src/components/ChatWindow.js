import React, { useState, useEffect, useRef } from 'react';
import { chatAPI } from '../services/api';
import { sendPrivateMessage, sendGroupMessage, subscribeToGroup } from '../services/websocket';
import { useAuth } from '../context/AuthContext';
import Avatar from './Avatar';
import MessageBubble from './MessageBubble';

export default function ChatWindow({ selectedUser, selectedGroup, stompClient }) {
  const { user } = useAuth();
  const [messages, setMessages] = useState([]);
  const [input, setInput] = useState('');
  const [typing, setTyping] = useState(false);
  const messagesEndRef = useRef(null);
  const typingTimer = useRef(null);
  const groupSubRef = useRef(null);

  const isGroup = !!selectedGroup;
  const target = isGroup ? selectedGroup : selectedUser;

  useEffect(() => {
    if (!target) return;
    setMessages([]);

    if (isGroup) {
      chatAPI.getGroupHistory(selectedGroup.id).then(({ data }) => setMessages(data));
      groupSubRef.current = subscribeToGroup(selectedGroup.id, (msg) => {
        setMessages(prev => [...prev, msg]);
      });
    } else {
      chatAPI.getHistory(user.id, selectedUser.id).then(({ data }) => setMessages(data));
    }

    return () => {
      groupSubRef.current?.unsubscribe?.();
    };
  }, [selectedUser?.id, selectedGroup?.id]);

  useEffect(() => {
    messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' });
  }, [messages]);

  const handleSend = () => {
    if (!input.trim()) return;

    const dto = {
      senderId: user.id,
      content: input.trim(),
      type: 'TEXT',
    };

    if (isGroup) {
      dto.groupId = selectedGroup.id;
      sendGroupMessage(dto);
    } else {
      dto.receiverId = selectedUser.id;
      sendPrivateMessage(dto);
    }
    setInput('');
  };

  const handleKeyDown = (e) => {
    if (e.key === 'Enter' && !e.shiftKey) {
      e.preventDefault();
      handleSend();
    }
    setTyping(true);
    clearTimeout(typingTimer.current);
    typingTimer.current = setTimeout(() => setTyping(false), 1500);
  };

  if (!target) {
    return (
      <div className="chat-window">
        <div className="empty-chat">
          <i className="bi bi-chat-dots"></i>
          <h5>Select a chat to start messaging</h5>
          <p style={{ fontSize: 14 }}>Choose from your contacts or groups on the left</p>
        </div>
      </div>
    );
  }

  return (
    <div className="chat-window">
      {/* Header */}
      <div className="chat-header">
        {isGroup ? (
          <div className="avatar" style={{ background: '#10b981' }}>
            <i className="bi bi-people-fill" style={{ fontSize: 18, color: 'white' }}></i>
          </div>
        ) : (
          <Avatar name={selectedUser.name} status={selectedUser.status} />
        )}
        <div className="info">
          <div className="name">{isGroup ? selectedGroup.name : selectedUser.name}</div>
          <div className={`status ${!isGroup && selectedUser.status !== 'ONLINE' ? 'offline' : ''}`}>
            {isGroup
              ? `${selectedGroup.members?.length || 0} members`
              : selectedUser.status === 'ONLINE' ? 'Online' : 'Offline'}
          </div>
        </div>
      </div>

      {/* Messages */}
      <div className="messages-area">
        {messages.map((msg, i) => (
          <MessageBubble
            key={msg.id || i}
            message={msg}
            isSent={msg.senderId === user.id}
            showSender={isGroup}
          />
        ))}
        <div ref={messagesEndRef} />
      </div>

      {typing && <div className="typing-indicator">typing...</div>}

      {/* Input */}
      <div className="message-input-area">
        <input
          value={input}
          onChange={(e) => setInput(e.target.value)}
          onKeyDown={handleKeyDown}
          placeholder={`Message ${isGroup ? selectedGroup.name : selectedUser.name}...`}
        />
        <button className="send-btn" onClick={handleSend}>
          <i className="bi bi-send-fill"></i>
        </button>
      </div>
    </div>
  );
}
