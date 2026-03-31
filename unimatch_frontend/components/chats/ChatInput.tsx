"use client";

import { useState } from "react";

interface Props {
  onSend: (content: string) => void;
  onTyping: (typing: boolean) => void;
}

export default function ChatInput({ onSend, onTyping }: Props) {
  const [value, setValue] = useState("");

  function handleSend() {
    const trimmed = value.trim();
    if (!trimmed) return;
    onSend(trimmed);
    setValue("");
    onTyping(false);
  }

  return (
    <div className="flex gap-2 border-t bg-white p-4">
      <input
        value={value}
        onChange={(e) => {
          setValue(e.target.value);
          onTyping(e.target.value.trim().length > 0);
        }}
        onKeyDown={(e) => {
          if (e.key === "Enter") {
            e.preventDefault();
            handleSend();
          }
        }}
        className="flex-1 rounded-xl border border-gray-300 px-4 py-3 outline-none focus:border-pink-500"
        placeholder="메시지를 입력하세요"
      />
      <button
        onClick={handleSend}
        className="rounded-xl bg-pink-500 px-4 py-3 font-semibold text-white"
      >
        전송
      </button>
    </div>
  );
}