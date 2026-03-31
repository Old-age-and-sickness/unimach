export interface MyProfile {
  userId: number;
  name: string;
  age?: number;
  bio?: string;
  department?: string;
  mbti?: string;
  images: string[];
  interests?: string[];
  gender?: string;
}