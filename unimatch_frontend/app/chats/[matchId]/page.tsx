"use client";

import { useEffect, useMemo, useRef, useState } from "react";
import { useParams } from "next/navigation";
import { getMessages, markMessagesAsRead } from "@/features/chats/api";
import {
  connectStomp,
  sendChatMessageWs,
  sendTypingWs,
  subscribeToMatchChat,
  subscribeToTyping,
} from "@/features/chats/websocket";
import { ChatMessageType } from "@/features/chats/types";
import { getMyProfile } from "@/features/me/api";
import ChatMessage from "@/components/chats/ChatMessage";
import ChatInput from "@/components/chats/ChatInput";

export default function ChatRoomPage() {
  const params = useParams();
  const matchId = Number(params.matchId);

  const [myId, setMyId] = useState<number | null>(null);
  const [messages, setMessages] = useState<ChatMessageType[]>([]);
  const [typingText, setTypingText] = useState("");
  const [loading, setLoading] = useState(true);

  const bottomRef = useRef<HTMLDivElement | null>(null);
  const typingTimeoutRef = useRef<ReturnType<typeof setTimeout> | null>(null);

  useEffect(() => {
    (async () => {
      try {
        const me = await getMyProfile();
        setMyId(me.userId);

        const initial = await getMessages(matchId);
        setMessages(initial);

        await markMessagesAsRead(matchId);
      } catch (e) {
        console.error(e);
        alert("채팅 로딩 실패");
      } finally {
        setLoading(false);
      }
    })();
  }, [matchId]);

  useEffect(() => {
    if (!myId) return;

    connectStomp();

    const unsubChat = subscribeToMatchChat(matchId, (incoming) => {
      setMessages((prev) => {
        const sameTempIndex = prev.findIndex(
          (m) =>
            String(m.id).startsWith("temp-") &&
            m.senderId === incoming.senderId &&
            m.content === incoming.content
        );

        if (sameTempIndex >= 0) {
          const copied = [...prev];
          copied[sameTempIndex] = { ...incoming, status: "sent" };
          return copied;
        }

        if (prev.some((m) => String(m.id) === String(incoming.id))) {
          return prev;
        }

        return [...prev, { ...incoming, status: "sent" }];
      });

      markMessagesAsRead(matchId).catch(console.error);
    });

    const unsubTyping = subscribeToTyping(matchId, (payload) => {
      if (payload.userId === myId) return;
      setTypingText(payload.typing ? "상대방이 입력 중..." : "");
    });

    return () => {
      unsubChat?.();
      unsubTyping?.();
    };
  }, [matchId, myId]);

  useEffect(() => {
    bottomRef.current?.scrollIntoView({ behavior: "smooth" });
  }, [messages, typingText]);

  function handleSend(content: string) {
    if (!myId) return;

    const clientMessageId = `temp-${Date.now()}`;

    const optimisticMessage: ChatMessageType = {
      id: clientMessageId,
      clientMessageId,
      matchId,
      senderId: myId,
      content,
      createdAt: new Date().toISOString(),
      status: "sending",
    };

    setMessages((prev) => [...prev, optimisticMessage]);

    try {
      sendChatMessageWs({
        matchId,
        senderId: myId,
        content,
        clientMessageId,
      });
    } catch (e) {
      console.error(e);
      setMessages((prev) =>
        prev.map((m) =>
          m.id === clientMessageId ? { ...m, status: "failed" } : m
        )
      );
    }
  }

  function handleTyping(typing: boolean) {
    if (!myId) return;

    sendTypingWs({
      matchId,
      userId: myId,
      typing,
    });

    if (typingTimeoutRef.current) clearTimeout(typingTimeoutRef.current);

    if (typing) {
      typingTimeoutRef.current = setTimeout(() => {
        sendTypingWs({
          matchId,
          userId: myId,
          typing: false,
        });
      }, 1500);
    }
  }

  const sortedMessages = useMemo(
    () =>
      [...messages].sort(
        (a, b) =>
          new Date(a.createdAt).getTime() - new Date(b.createdAt).getTime()
      ),
    [messages]
  );

  return (
    <div className="mx-auto flex h-[calc(100vh-140px)] max-w-3xl flex-col overflow-hidden rounded-3xl border bg-white shadow">
      <div className="border-b p-4">
        <h1 className="text-xl font-bold">채팅방 #{matchId}</h1>
      </div>

      <div className="flex-1 space-y-3 overflow-y-auto bg-gray-50 p-4">
        {loading ? (
          <div>불러오는 중...</div>
        ) : sortedMessages.length === 0 ? (
          <div className="text-gray-500">첫 메시지를 보내보세요.</div>
        ) : (
          sortedMessages.map((message) => (
            <ChatMessage
              key={String(message.id)}
              message={message}
              mine={message.senderId === myId}
            />
          ))
        )}

        {typingText && <div className="text-sm text-gray-500">{typingText}</div>}
        <div ref={bottomRef} />
      </div>

      <ChatInput onSend={handleSend} onTyping={handleTyping} />
    </div>
  );
}