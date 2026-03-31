"use client";

import { ChangeEvent, useEffect, useMemo, useState } from "react";
import { getMyProfile, updateMyProfile, uploadProfileImages } from "@/features/me/api";
import { MyProfile } from "@/features/me/types";
import Input from "@/components/ui/Input";
import Button from "@/components/ui/Button";

export default function EditMyProfilePage() {
  const [form, setForm] = useState<Partial<MyProfile>>({
    name: "",
    age: undefined,
    bio: "",
    department: "",
    mbti: "",
    interests: [],
    images: [],
  });

  const [files, setFiles] = useState<File[]>([]);
  const [saving, setSaving] = useState(false);

  useEffect(() => {
    (async () => {
      try {
        const me = await getMyProfile();
        setForm(me);
      } catch (e) {
        console.error(e);
        alert("내 정보 불러오기 실패");
      }
    })();
  }, []);

  function handleChange<K extends keyof MyProfile>(key: K, value: MyProfile[K]) {
    setForm((prev) => ({
      ...prev,
      [key]: value,
    }));
  }

  function handleFileChange(e: ChangeEvent<HTMLInputElement>) {
    const selected = Array.from(e.target.files || []);
    setFiles(selected);
  }

  const previews = useMemo(() => {
    return files.map((file) => URL.createObjectURL(file));
  }, [files]);

  async function handleSave() {
    try {
      setSaving(true);

      let uploadedImages: string[] = form.images || [];

      if (files.length > 0) {
        const uploadRes = await uploadProfileImages(files);
        uploadedImages = Array.isArray(uploadRes)
          ? uploadRes
          : (uploadRes.images ?? uploadedImages);
      }

      await updateMyProfile({
        ...form,
        images: uploadedImages,
        interests:
          typeof form.interests === "string"
            ? String(form.interests)
                .split(",")
                .map((v) => v.trim())
                .filter(Boolean)
            : form.interests,
      });

      alert("저장 완료");
    } catch (e) {
      console.error(e);
      alert("저장 실패");
    } finally {
      setSaving(false);
    }
  }

  return (
    <div className="mx-auto max-w-2xl rounded-3xl bg-white p-6 shadow">
      <h1 className="mb-6 text-3xl font-bold">내 프로필 수정</h1>

      <div className="space-y-4">
        <div>
          <label className="mb-2 block font-semibold">이름</label>
          <Input
            value={form.name || ""}
            onChange={(e) => handleChange("name", e.target.value)}
          />
        </div>

        <div>
          <label className="mb-2 block font-semibold">나이</label>
          <Input
            type="number"
            value={form.age ?? ""}
            onChange={(e) => handleChange("age", Number(e.target.value))}
          />
        </div>

        <div>
          <label className="mb-2 block font-semibold">학과</label>
          <Input
            value={form.department || ""}
            onChange={(e) => handleChange("department", e.target.value)}
          />
        </div>

        <div>
          <label className="mb-2 block font-semibold">MBTI</label>
          <Input
            value={form.mbti || ""}
            onChange={(e) => handleChange("mbti", e.target.value)}
          />
        </div>

        <div>
          <label className="mb-2 block font-semibold">소개</label>
          <textarea
            value={form.bio || ""}
            onChange={(e) => handleChange("bio", e.target.value)}
            className="min-h-32 w-full rounded-xl border border-gray-300 px-4 py-3 outline-none focus:border-pink-500"
          />
        </div>

        <div>
          <label className="mb-2 block font-semibold">
            관심사 (쉼표로 구분)
          </label>
          <Input
            value={Array.isArray(form.interests) ? form.interests.join(", ") : ""}
            onChange={(e) => handleChange("interests", e.target.value.split(",").map((v) => v.trim()))}
          />
        </div>

        <div>
          <label className="mb-2 block font-semibold">프로필 사진 업로드</label>
          <input type="file" accept="image/*" multiple onChange={handleFileChange} />
        </div>

        {(previews.length > 0 || (form.images?.length ?? 0) > 0) && (
          <div className="grid grid-cols-2 gap-3 md:grid-cols-3">
            {previews.length > 0
              ? previews.map((src, idx) => (
                  <img
                    key={idx}
                    src={src}
                    alt={`preview-${idx}`}
                    className="aspect-square rounded-2xl object-cover"
                  />
                ))
              : form.images?.map((src, idx) => (
                  <img
                    key={idx}
                    src={src}
                    alt={`profile-${idx}`}
                    className="aspect-square rounded-2xl object-cover"
                  />
                ))}
          </div>
        )}

        <div className="pt-4">
          <Button onClick={handleSave} disabled={saving}>
            {saving ? "저장 중..." : "저장하기"}
          </Button>
        </div>
      </div>
    </div>
  );
}