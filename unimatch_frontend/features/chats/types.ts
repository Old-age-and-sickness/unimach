export interface ChatMessageType {
  id: string | number;
  clientMessageId?: string;
  matchId: number;
  senderId: number;
  content: string;
  createdAt: string;
  status?: "sending" | "sent" | "failed" | "read";
}

export interface TypingEvent {
  matchId: number;
  userId: number;
  typing: boolean;
}