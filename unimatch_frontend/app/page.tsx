import Link from "next/link";

export default function HomePage() {
  return (
    <div className="flex min-h-[70vh] flex-col items-center justify-center text-center">
      <h1 className="text-5xl font-bold text-pink-500">Unimatch</h1>
      <p className="mt-4 text-lg text-gray-600">
        대학생 매칭 앱 프론트 기본 구조 완성
      </p>

      <div className="mt-8 flex gap-3">
        <Link href="/cards" className="rounded-2xl bg-pink-500 px-6 py-3 text-white">
          카드 보기
        </Link>
        <Link href="/matches" className="rounded-2xl bg-gray-900 px-6 py-3 text-white">
          매치 보기
        </Link>
      </div>
    </div>
  );
}