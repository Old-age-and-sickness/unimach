"use client";

import Link from "next/link";
import { useEffect, useState } from "react";
import { getMyProfile } from "@/features/me/api";
import { MyProfile } from "@/features/me/types";

export default function MyPage() {
  const [profile, setProfile] = useState<MyProfile | null>(null);

  useEffect(() => {
    (async () => {
      try {
        const data = await getMyProfile();
        setProfile(data);
      } catch (e) {
        console.error(e);
        alert("내 프로필 조회 실패");
      }
    })();
  }, []);

  if (!profile) return <div>불러오는 중...</div>;

  return (
    <div className="mx-auto max-w-2xl rounded-3xl bg-white p-6 shadow">
      <img
        src={profile.images?.[0] || "https://placehold.co/600x600?text=Me"}
        alt={profile.name}
        className="h-80 w-full rounded-2xl object-cover"
      />

      <div className="mt-6">
        <h1 className="text-3xl font-bold">
          {profile.name} {profile.age ? profile.age : ""}
        </h1>

        {profile.department && (
          <p className="mt-2 text-gray-500">{profile.department}</p>
        )}

        {profile.bio && <p className="mt-4 text-gray-700">{profile.bio}</p>}

        <div className="mt-6">
          <Link
            href="/me/edit"
            className="rounded-xl bg-pink-500 px-4 py-3 font-semibold text-white"
          >
            프로필 수정
          </Link>
        </div>
      </div>
    </div>
  );
}