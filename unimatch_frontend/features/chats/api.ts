import api from "@/lib/api";
import { ChatMessageType } from "./types";

export async function getMessages(matchId: number): Promise<ChatMessageType[]> {
  const res = await api.get(`/chats/${matchId}`);
  return Array.isArray(res.data) ? res.data : (res.data.items ?? []);
}

export async function markMessagesAsRead(matchId: number): Promise<void> {
  await api.post(`/chats/${matchId}/read`);
}