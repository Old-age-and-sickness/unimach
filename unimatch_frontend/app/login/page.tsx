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

      const res = await login(nickname, Number(birthYear));
      console.log("login response:", res);

      alert("로그인 성공");
      router.push("/cards");
    } catch (e) {
      console.error(e);
      alert("로그인 실패");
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