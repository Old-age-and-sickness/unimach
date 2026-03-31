import api from "@/lib/api";
import { UserProfile } from "./types";

export async function getUserProfile(userId: number): Promise<UserProfile> {
  const res = await api.get(`/users/${userId}`);
  return res.data;
}