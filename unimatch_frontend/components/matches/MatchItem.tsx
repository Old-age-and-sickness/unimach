import Link from "next/link";
import { MatchItemType } from "@/features/matches/types";

interface Props {
  match: MatchItemType;
}

export default function MatchItem({ match }: Props) {
  return (
    <div className="rounded-2xl border bg-white p-4 shadow-sm">
      <div className="flex items-center gap-4">
        <img
          src={match.otherUserImage || "https://placehold.co/120x120?text=User"}
          alt={match.otherUserName}
          className="h-16 w-16 rounded-full object-cover"
        />

        <div className="flex-1">
          <div className="font-bold">{match.otherUserName}</div>
          <div className="mt-1 text-sm text-gray-500">
            {match.lastMessage || "아직 메시지가 없습니다."}
          </div>
        </div>

        {match.unreadCount > 0 && (
          <div className="rounded-full bg-red-500 px-2 py-1 text-xs text-white">
            {match.unreadCount}
          </div>
        )}
      </div>

      <div className="mt-4 flex gap-2">
        <Link
          href={`/chats/${match.matchId}`}
          className="rounded-xl bg-pink-500 px-4 py-2 font-semibold text-white"
        >
          채팅
        </Link>
        <Link
          href={`/users/${match.otherUserId}`}
          className="rounded-xl bg-gray-100 px-4 py-2 font-semibold text-gray-900"
        >
          프로필
        </Link>
      </div>
    </div>
  );
}