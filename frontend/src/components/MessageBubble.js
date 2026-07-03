import React from 'react';

export default function MessageBubble({ message, isSent, showSender }) {
  const time = message.timestamp
    ? new Date(message.timestamp).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
    : '';

  return (
    <div className={`message-bubble ${isSent ? 'sent' : 'received'}`}>
      {showSender && !isSent && (
        <div className="message-sender-name">{message.senderName}</div>
      )}
      <div>{message.content}</div>
      <div className="message-time">{time}</div>
    </div>
  );
}
