import { NotificationItem } from "./types";

export async function getNotifications(): Promise<NotificationItem[]> {
  return [];
}

export async function getUnreadNotificationCount(): Promise<number> {
  return 0;
}

export async function readNotification(_notificationId: number) {
  return;
}