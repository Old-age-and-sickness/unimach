export interface MatchItemType {
  matchId: number;
  otherUserId: number;
  otherUserName: string;
  otherUserImage?: string;
  lastMessage?: string;
  lastMessageAt?: string;
  unreadCount: number;
}