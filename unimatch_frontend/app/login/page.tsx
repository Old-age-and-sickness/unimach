"use client";

import { useState } from "react";
import { useRouter } from "next/navigation";
import { login } from "@/features/auth/api";

export default function LoginPage() {
  const router = useRouter();

  const [nickname, setNickname] = useState("");
  const [birthYear, setBirthYear] = useState("");
  const [loading, setLoading] = useState(false);

  async function handleLogin() {
    try {
      setLoading(true);

      const year = Number(birthYear);

      if (!nickname.trim()) {
        alert("닉네임을 입력하세요.");
        return;
      }

      if (!year || Number.isNaN(year)) {
        alert("출생연도를 숫자로 입력하세요.");
        return;
      }

      const res = await login(nickname.trim(), year);

      console.log("로그인 성공 응답:", res);
      console.log("저장된 토큰:", localStorage.getItem("accessToken"));

      alert("로그인 성공");
      router.push("/cards");
    } catch (e: any) {
      console.error("로그인 에러 전체:", e);
      console.error("응답 status:", e?.response?.status);
      console.error("응답 data:", e?.response?.data);
      console.error("message:", e?.message);

      alert(
        e?.response?.data?.error ||
          e?.response?.data?.message ||
          e?.message ||
          "unknown"
      );
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="mx-auto mt-10 max-w-md rounded-3xl bg-white p-8 shadow">
      <h1 className="mb-6 text-3xl font-bold text-pink-500">로그인</h1>

      <div className="space-y-4">
        <input
          type="text"
          placeholder="닉네임"
          value={nickname}
          onChange={(e) => setNickname(e.target.value)}
          className="w-full rounded-xl border border-gray-300 px-4 py-3"
        />

        <input
          type="number"
          placeholder="출생연도 (예: 2001)"
          value={birthYear}
          onChange={(e) => setBirthYear(e.target.value)}
          className="w-full rounded-xl border border-gray-300 px-4 py-3"
        />

        <button
          onClick={handleLogin}
          disabled={loading}
          className="w-full rounded-xl bg-pink-500 px-4 py-3 font-semibold text-white"
        >
          {loading ? "로그인 중..." : "로그인"}
        </button>
      </div>
    </div>
  );
}