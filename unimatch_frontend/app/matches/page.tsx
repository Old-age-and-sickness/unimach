"use client";

import { useEffect, useState } from "react";
import { getMatches } from "@/features/matches/api";
import { MatchItemType } from "@/features/matches/types";
import MatchItem from "@/components/matches/MatchItem";

export default function MatchesPage() {
  const [matches, setMatches] = useState<MatchItemType[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    (async () => {
      try {
        const data = await getMatches();
        setMatches(data);
      } catch (e) {
        console.error(e);
        alert("매치 목록 불러오기 실패");
      } finally {
        setLoading(false);
      }
    })();
  }, []);

  return (
    <div className="mx-auto max-w-2xl">
      <h1 className="mb-6 text-3xl font-bold">매치 목록</h1>

      {loading ? (
        <div className="rounded-2xl bg-white p-6 shadow">불러오는 중...</div>
      ) : matches.length === 0 ? (
        <div className="rounded-2xl bg-white p-6 shadow">매치가 없습니다.</div>
      ) : (
        <div className="space-y-4">
          {matches.map((match) => (
            <MatchItem key={match.matchId} match={match} />
          ))}
        </div>
      )}
    </div>
  );
}