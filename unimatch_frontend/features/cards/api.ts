import api from "@/lib/api";
import { CardUser, SwipeAction, SwipeResponse } from "./types";

export async function getCards(): Promise<CardUser[]> {
  const res = await api.get("/cards");
  return Array.isArray(res.data) ? res.data : (res.data.items ?? []);
}

export async function swipeCard(
  targetUserId: number,
  action: SwipeAction
): Promise<SwipeResponse> {
  const res = await api.post("/swipes", {
    targetUserId,
    action,
  });
  return res.data;
}