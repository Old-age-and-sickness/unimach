import { ChatMessageType } from "@/features/chats/types";

interface Props {
  message: ChatMessageType;
  mine: boolean;
}

export default function ChatMessage({ message, mine }: Props) {
  return (
    <div className={`flex ${mine ? "justify-end" : "justify-start"}`}>
      <div
        className={`max-w-[75%] rounded-2xl px-4 py-3 ${
          mine ? "bg-pink-500 text-white" : "bg-gray-100 text-gray-900"
        }`}
      >
        <div>{message.content}</div>
        <div
          className={`mt-1 text-right text-xs ${
            mine ? "text-pink-100" : "text-gray-500"
          }`}
        >
          {new Date(message.createdAt).toLocaleTimeString([], {
            hour: "2-digit",
            minute: "2-digit",
          })}
          {mine && message.status ? ` · ${message.status}` : ""}
        </div>
      </div>
    </div>
  );
}