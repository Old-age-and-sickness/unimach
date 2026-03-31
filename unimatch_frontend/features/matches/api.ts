import api from "@/lib/api";
import { MatchItemType } from "./types";

export async function getMatches(): Promise<MatchItemType[]> {
  const res = await api.get("/matches/me");
  return Array.isArray(res.data) ? res.data : (res.data.items ?? []);
}