import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

let stompClient = null;

export const connectWebSocket = (userId, onMessageReceived) => {
  stompClient = new Client({
    webSocketFactory: () => new SockJS('http://localhost:8081/ws'),
    reconnectDelay: 5000,
    onConnect: () => {
      // Subscribe to private messages
      stompClient.subscribe(`/user/${userId}/queue/messages`, (msg) => {
        onMessageReceived(JSON.parse(msg.body));
      });
    },
  });
  stompClient.activate();
  return stompClient;
};

export const subscribeToGroup = (groupId, onMessageReceived) => {
  if (!stompClient?.connected) return;
  return stompClient.subscribe(`/topic/group/${groupId}`, (msg) => {
    onMessageReceived(JSON.parse(msg.body));
  });
};

export const sendPrivateMessage = (dto) => {
  if (!stompClient?.connected) return;
  stompClient.publish({ destination: '/app/chat.private', body: JSON.stringify(dto) });
};

export const sendGroupMessage = (dto) => {
  if (!stompClient?.connected) return;
  stompClient.publish({ destination: '/app/chat.group', body: JSON.stringify(dto) });
};

export const disconnectWebSocket = () => {
  stompClient?.deactivate();
};
