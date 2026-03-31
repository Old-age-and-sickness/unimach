"use client";

import { Client, IMessage, StompSubscription } from "@stomp/stompjs";
import SockJS from "sockjs-client";
import { ChatMessageType, TypingEvent } from "./types";

let stompClient: Client | null = null;
let connected = false;

const WS_ENDPOINT =
  process.env.NEXT_PUBLIC_WS_URL || "http://localhost:8080/ws";

function ensureClient() {
  if (stompClient) return stompClient;

  stompClient = new Client({
    reconnectDelay: 3000,
    webSocketFactory: () => new SockJS(WS_ENDPOINT),
    debug: () => {},
  });

  return stompClient;
}

export function connectStomp(onConnected?: () => void) {
  const client = ensureClient();

  if (connected) {
    onConnected?.();
    return;
  }

  client.onConnect = () => {
    connected = true;
    onConnected?.();
  };

  client.onStompError = (frame) => {
    console.error("STOMP ERROR", frame.headers["message"], frame.body);
  };

  client.onWebSocketClose = () => {
    connected = false;
  };

  if (!client.active) {
    client.activate();
  }
}

export function disconnectStomp() {
  if (stompClient?.active) {
    stompClient.deactivate();
  }
  stompClient = null;
  connected = false;
}

export function subscribeToMatchChat(
  matchId: number,
  callback: (message: ChatMessageType) => void
) {
  const client = ensureClient();

  if (!connected) {
    connectStomp(() => {
      subscribeToMatchChat(matchId, callback);
    });
    return () => {};
  }

  const sub: StompSubscription = client.subscribe(
    `/topic/chats/${matchId}`,
    (msg: IMessage) => {
      callback(JSON.parse(msg.body));
    }
  );

  return () => sub.unsubscribe();
}

export function subscribeToTyping(
  matchId: number,
  callback: (event: TypingEvent) => void
) {
  const client = ensureClient();

  if (!connected) {
    connectStomp(() => {
      subscribeToTyping(matchId, callback);
    });
    return () => {};
  }

  const sub: StompSubscription = client.subscribe(
    `/topic/chats/${matchId}/typing`,
    (msg: IMessage) => {
      callback(JSON.parse(msg.body));
    }
  );

  return () => sub.unsubscribe();
}

export function subscribeToNotifications(
  userId: number,
  callback: (payload: any) => void
) {
  const client = ensureClient();

  if (!connected) {
    connectStomp(() => {
      subscribeToNotifications(userId, callback);
    });
    return () => {};
  }

  const sub: StompSubscription = client.subscribe(
    `/topic/users/${userId}/notifications`,
    (msg: IMessage) => {
      callback(JSON.parse(msg.body));
    }
  );

  return () => sub.unsubscribe();
}

export function sendChatMessageWs(payload: {
  matchId: number;
  senderId: number;
  content: string;
  clientMessageId: string;
}) {
  const client = ensureClient();
  client.publish({
    destination: "/app/chat.send",
    body: JSON.stringify(payload),
  });
}

export function sendTypingWs(payload: {
  matchId: number;
  userId: number;
  typing: boolean;
}) {
  const client = ensureClient();
  client.publish({
    destination: "/app/chat.typing",
    body: JSON.stringify(payload),
  });
}