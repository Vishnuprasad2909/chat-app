import React, { useState, useEffect, useRef } from 'react';
import { useAuth } from '../context/AuthContext';
import { connectWebSocket, disconnectWebSocket } from '../services/websocket';
import Sidebar from '../components/Sidebar';
import ChatWindow from '../components/ChatWindow';

export default function Chat() {
  const { user } = useAuth();
  const [selectedUser, setSelectedUser] = useState(null);
  const [selectedGroup, setSelectedGroup] = useState(null);
  const [selectedId, setSelectedId] = useState(null);
  const stompRef = useRef(null);

  useEffect(() => {
    stompRef.current = connectWebSocket(user.id, (msg) => {
      // Private messages are handled inside ChatWindow via subscription
      // This callback handles any global notifications if needed
    });

    return () => disconnectWebSocket();
  }, [user.id]);

  const handleSelectUser = (u) => {
    setSelectedUser(u);
    setSelectedGroup(null);
    setSelectedId(u.id);
  };

  const handleSelectGroup = (g) => {
    setSelectedGroup(g);
    setSelectedUser(null);
    setSelectedId(`g-${g.id}`);
  };

  return (
    <div className="chat-layout">
      <Sidebar
        onSelectUser={handleSelectUser}
        onSelectGroup={handleSelectGroup}
        selectedId={selectedId}
      />
      <ChatWindow
        selectedUser={selectedUser}
        selectedGroup={selectedGroup}
        stompClient={stompRef.current}
      />
    </div>
  );
}
