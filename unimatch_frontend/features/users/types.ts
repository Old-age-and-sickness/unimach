export interface UserProfile {
  userId: number;
  name: string;
  age?: number;
  bio?: string;
  department?: string;
  mbti?: string;
  images: string[];
  interests?: string[];
}