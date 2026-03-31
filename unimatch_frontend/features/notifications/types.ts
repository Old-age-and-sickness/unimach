export interface NotificationItem {
  id: number;
  type: "MATCH" | "MESSAGE" | "SYSTEM";
  title: string;
  body: string;
  isRead: boolean;
  targetUrl?: string;
  createdAt: string;
}