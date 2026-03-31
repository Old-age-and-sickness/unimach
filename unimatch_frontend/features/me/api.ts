import api from "@/lib/api";
import { MyProfile } from "./types";

export async function getMyProfile(): Promise<MyProfile> {
  const res = await api.get("/users/me");
  return res.data;
}

export async function updateMyProfile(payload: Partial<MyProfile>) {
  const res = await api.post("/users/me", payload);
  return res.data;
}

export async function uploadProfileImages(files: File[]) {
  const formData = new FormData();

  if (files[0]) {
    formData.append("file", files[0]);
  }

  const res = await api.post("/users/me/profile-image", formData, {
    headers: {
      "Content-Type": "multipart/form-data",
    },
  });

  return res.data;
}

export async function logout() {
  try {
    await api.post("/auth/logout");
  } catch (e) {
    console.error(e);
  } finally {
    localStorage.removeItem("accessToken");
    localStorage.removeItem("token");
  }
}