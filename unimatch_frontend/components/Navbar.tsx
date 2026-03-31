"use client";

import Link from "next/link";
import { useEffect, useState } from "react";
import { usePathname, useRouter } from "next/navigation";
import { getMyProfile, logout } from "@/features/me/api";
import { getNotifications, getUnreadNotificationCount, readNotification } from "@/features/notifications/api";
import { NotificationItem } from "@/features/notifications/types";
import { connectStomp, subscribeToNotifications } from "@/features/chats/websocket";

export default function Navbar() {
  const pathname = usePathname();
  const router = useRouter();

  const [myId, setMyId] = useState<number | null>(null);
  const [open, setOpen] = useState(false);
  const [notifications, setNotifications] = useState<NotificationItem[]>([]);
  const [unreadCount, setUnreadCount] = useState(0);

    useEffect(() => {
    const token =
      typeof window !== "undefined"
        ? localStorage.getItem("accessToken") || localStorage.getItem("token")
        : null;

    if (!token) return;

    (async () => {
      try {
        const me = await getMyProfile();
        setMyId(me.userId);
        const count = await getUnreadNotificationCount();
        setUnreadCount(count);
      } catch (e) {
        console.error(e);
      }
    })();
  }, []);

  useEffect(() => {
    if (!myId) return;

    connectStomp();

    const unsubscribe = subscribeToNotifications(myId, (payload) => {
      setUnreadCount((prev) => prev + 1);
      setNotifications((prev) => [payload, ...prev]);
    });

    return () => {
      unsubscribe?.();
    };
  }, [myId]);

  async function handleOpenNotifications() {
    setOpen((prev) => !prev);

    if (!open) {
      try {
        const items = await getNotifications();
        setNotifications(items);
      } catch (e) {
        console.error(e);
      }
    }
  }

  async function handleClickNotification(item: NotificationItem) {
    try {
      if (!item.isRead) {
        await readNotification(item.id);
        setNotifications((prev) =>
          prev.map((n) => (n.id === item.id ? { ...n, isRead: true } : n))
        );
        setUnreadCount((prev) => Math.max(prev - 1, 0));
      }

      if (item.targetUrl) {
        router.push(item.targetUrl);
      }
    } catch (e) {
      console.error(e);
    }
  }

  async function handleLogout() {
    try {
      await logout();
      router.push("/login");
    } catch (e) {
      console.error(e);
    }
  }

  const navClass = (href: string) =>
    pathname === href
      ? "rounded-xl bg-pink-500 px-3 py-2 text-white"
      : "rounded-xl px-3 py-2 text-gray-700 hover:bg-gray-100";

  return (
    <header className="sticky top-0 z-40 border-b bg-white/90 backdrop-blur">
      <div className="mx-auto flex max-w-6xl items-center justify-between px-4 py-3">
        <Link href="/" className="text-2xl font-bold text-pink-500">
          Unimatch
        </Link>

        <nav className="flex items-center gap-2">
          <Link href="/cards" className={navClass("/cards")}>
            Cards
          </Link>
          <Link href="/matches" className={navClass("/matches")}>
            Matches
          </Link>
          <Link href="/me" className={navClass("/me")}>
            My
          </Link>

          <div className="relative">
            <button
              onClick={handleOpenNotifications}
              className="relative rounded-xl px-3 py-2 hover:bg-gray-100"
            >
              알림
              {unreadCount > 0 && (
                <span className="absolute -right-1 -top-1 rounded-full bg-red-500 px-2 py-0.5 text-xs text-white">
                  {unreadCount}
                </span>
              )}
            </button>

            {open && (
              <div className="absolute right-0 mt-2 max-h-96 w-80 overflow-y-auto rounded-2xl border bg-white p-2 shadow-xl">
                {notifications.length === 0 ? (
                  <div className="p-4 text-sm text-gray-500">알림이 없습니다.</div>
                ) : (
                  notifications.map((item) => (
                    <button
                      key={item.id}
                      onClick={() => handleClickNotification(item)}
                      className={`mb-2 w-full rounded-xl p-3 text-left ${
                        item.isRead ? "bg-gray-50" : "bg-pink-50"
                      }`}
                    >
                      <div className="font-semibold">{item.title}</div>
                      <div className="mt-1 text-sm text-gray-600">{item.body}</div>
                    </button>
                  ))
                )}
              </div>
            )}
          </div>

          <button
            onClick={handleLogout}
            className="rounded-xl bg-gray-900 px-3 py-2 text-white"
          >
            로그아웃
          </button>
        </nav>
      </div>
    </header>
  );
}