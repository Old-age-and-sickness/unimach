"use client";

import { useEffect, useState } from "react";
import { useParams } from "next/navigation";
import { getUserProfile } from "@/features/users/api";
import { UserProfile } from "@/features/users/types";

export default function UserProfilePage() {
  const params = useParams();
  const userId = Number(params.userId);

  const [profile, setProfile] = useState<UserProfile | null>(null);

  useEffect(() => {
    (async () => {
      try {
        const data = await getUserProfile(userId);
        setProfile(data);
      } catch (e) {
        console.error(e);
        alert("프로필 조회 실패");
      }
    })();
  }, [userId]);

  if (!profile) {
    return <div>불러오는 중...</div>;
  }

  return (
    <div className="mx-auto max-w-2xl rounded-3xl bg-white p-6 shadow">
      <img
        src={profile.images?.[0] || "https://placehold.co/600x600?text=User"}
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

        {profile.interests && profile.interests.length > 0 && (
          <div className="mt-4 flex flex-wrap gap-2">
            {profile.interests.map((interest) => (
              <span
                key={interest}
                className="rounded-full bg-pink-100 px-3 py-1 text-sm text-pink-700"
              >
                {interest}
              </span>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}