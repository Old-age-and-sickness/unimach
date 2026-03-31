import api from "@/lib/api";

function extractToken(data: any): string | null {
  if (!data) return null;

  return (
    data.accessToken ||
    data.token ||
    data.jwt ||
    data?.data?.accessToken ||
    data?.data?.token ||
    null
  );
}

export async function login(email: string, password: string) {
  const res = await api.post("/auth/login", {
    email,
    password,
  });

  const token = extractToken(res.data);

  if (token) {
    localStorage.setItem("accessToken", token);
  }

  return res.data;
}

export async function signup(payload: {
  email: string;
  password: string;
  nickname?: string;
  name?: string;
}) {
  const res = await api.post("/auth/signup", payload);

  const token = extractToken(res.data);

  if (token) {
    localStorage.setItem("accessToken", token);
  }

  return res.data;
}