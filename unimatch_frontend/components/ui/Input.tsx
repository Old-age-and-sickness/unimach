import React from "react";

type InputProps = React.InputHTMLAttributes<HTMLInputElement>;

export default function Input({ className = "", ...props }: InputProps) {
  return (
    <input
      {...props}
      className={`w-full rounded-xl border border-gray-300 px-4 py-3 outline-none focus:border-pink-500 ${className}`}
    />
  );
}