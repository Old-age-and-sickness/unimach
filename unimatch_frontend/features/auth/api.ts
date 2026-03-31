import api from "@/lib/api";

export async function login(nickname: string, birthYear: number) {
  const res = await api.post("/auth/login", {
    nickname,
    birthYear,
  });

  const token = res.data?.accessToken ?? null;

  if (token) {
    localStorage.setItem("accessToken", token);
  }

  return res.data;
}