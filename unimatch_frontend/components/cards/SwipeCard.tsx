"use client";

import { motion, PanInfo } from "framer-motion";
import { CardUser } from "@/features/cards/types";

interface Props {
  user: CardUser;
  onAction: (action: "LIKE" | "PASS", user: CardUser) => void | Promise<void>;
}

export default function SwipeCard({ user, onAction }: Props) {
  function handleDragEnd(
    _: MouseEvent | TouchEvent | PointerEvent,
    info: PanInfo
  ) {
    if (info.offset.x > 120) onAction("LIKE", user);
    if (info.offset.x < -120) onAction("PASS", user);
  }

  return (
    <motion.div
      drag="x"
      dragConstraints={{ left: 0, right: 0 }}
      onDragEnd={handleDragEnd}
      className="absolute w-full"
      whileTap={{ scale: 0.98 }}
    >
      <div className="overflow-hidden rounded-3xl bg-white shadow-2xl">
        <div className="aspect-[3/4] bg-gray-100">
          <img
            src={user.images?.[0] || "https://placehold.co/600x800?text=No+Image"}
            alt={user.name}
            className="h-full w-full object-cover"
          />
        </div>

        <div className="p-5">
          <div className="flex items-center gap-2">
            <h2 className="text-2xl font-bold">{user.name}</h2>
            {user.age ? <span className="text-lg text-gray-500">{user.age}</span> : null}
          </div>

          {user.department && (
            <p className="mt-1 text-sm text-gray-500">{user.department}</p>
          )}

          {user.bio && <p className="mt-3 text-gray-700">{user.bio}</p>}

          {user.commonInterests && user.commonInterests.length > 0 && (
            <div className="mt-4 flex flex-wrap gap-2">
              {user.commonInterests.map((interest) => (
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
    </motion.div>
  );
}