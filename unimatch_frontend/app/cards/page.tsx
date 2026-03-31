"use client";

import { useEffect, useState } from "react";
import { getCards, swipeCard } from "@/features/cards/api";
import { CardUser } from "@/features/cards/types";
import SwipeCard from "@/components/cards/SwipeCard";
import Modal from "@/components/ui/Modal";
import Button from "@/components/ui/Button";

export default function CardsPage() {
  const [cards, setCards] = useState<CardUser[]>([]);
  const [loading, setLoading] = useState(true);
  const [matchedUserName, setMatchedUserName] = useState("");
  const [matchOpen, setMatchOpen] = useState(false);

  useEffect(() => {
    loadCards();
  }, []);

  async function loadCards() {
    try {
      setLoading(true);
      const data = await getCards();
      setCards(data);
    } catch (e) {
      console.error(e);
      alert("카드 불러오기 실패");
    } finally {
      setLoading(false);
    }
  }

  async function handleAction(action: "LIKE" | "PASS", user: CardUser) {
    try {
      const res = await swipeCard(user.userId, action);
      setCards((prev) => prev.filter((c) => c.userId !== user.userId));

      if (res.matched) {
        setMatchedUserName(res.matchedUser?.name || user.name);
        setMatchOpen(true);
      }
    } catch (e) {
      console.error(e);
      alert("스와이프 실패");
    }
  }

  const current = cards[0];
  const next = cards[1];

  return (
    <div className="mx-auto max-w-md">
      <h1 className="mb-6 text-3xl font-bold">추천 카드</h1>

      {loading ? (
        <div className="rounded-3xl bg-white p-8 text-center shadow">불러오는 중...</div>
      ) : cards.length === 0 ? (
        <div className="rounded-3xl bg-white p-8 text-center shadow">
          더 이상 추천 카드가 없습니다.
          <div className="mt-4">
            <Button onClick={loadCards}>다시 불러오기</Button>
          </div>
        </div>
      ) : (
        <>
          <div className="relative h-[640px]">
            {next && (
              <div className="absolute top-4 w-full scale-95 opacity-70">
                <div className="overflow-hidden rounded-3xl bg-white shadow-xl">
                  <div className="aspect-[3/4] bg-gray-100">
                    <img
                      src={next.images?.[0] || "https://placehold.co/600x800?text=Next"}
                      alt={next.name}
                      className="h-full w-full object-cover"
                    />
                  </div>
                </div>
              </div>
            )}

            {current ? (
              <SwipeCard user={current} onAction={handleAction} />
            ) : null}
          </div>

          {current && (
            <div className="mt-6 flex justify-center gap-4">
              <Button variant="secondary" onClick={() => handleAction("PASS", current)}>
                PASS
              </Button>
              <Button onClick={() => handleAction("LIKE", current)}>LIKE</Button>
            </div>
          )}
        </>
      )}

      <Modal open={matchOpen} onClose={() => setMatchOpen(false)} title="매치 성공">
        <div className="text-center">
          <p className="text-lg font-semibold">{matchedUserName} 님과 매치되었습니다.</p>
          <p className="mt-2 text-sm text-gray-500">이제 채팅을 시작할 수 있어요.</p>
          <div className="mt-6">
            <Button onClick={() => setMatchOpen(false)}>확인</Button>
          </div>
        </div>
      </Modal>
    </div>
  );
}