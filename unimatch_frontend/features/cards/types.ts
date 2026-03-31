export type SwipeAction = "LIKE" | "PASS";

export interface CardUser {
  userId: number;
  name: string;
  age?: number;
  bio?: string;
  department?: string;
  mbti?: string;
  images: string[];
  commonInterests?: string[];
  scoreLabel?: string;
}

export interface SwipeResponse {
  matched: boolean;
  matchId?: number;
  matchedUser?: {
    userId: number;
    name: string;
    imageUrl?: string;
  };
}