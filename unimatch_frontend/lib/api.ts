import axios from "axios";

const api = axios.create({
  baseURL: process.env.NEXT_PUBLIC_API_BASE_URL || "http://localhost:8080",
  withCredentials: true,
});

api.interceptors.request.use((config) => {
  if (typeof window !== "undefined") {
    const token = localStorage.getItem("accessToken");
    const url = config.url || "";

    const isAuthRequest =
      url.includes("/auth/login") || url.includes("/auth/signup");

    if (!isAuthRequest && token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
  }

  return config;
});

api.interceptors.response.use(
  (res) => res,
  (error) => {
    console.error("API ERROR FULL:", error);
    console.error("API ERROR RESPONSE:", error?.response);
    console.error("API ERROR DATA:", error?.response?.data);
    return Promise.reject(error);
  }
);

export default api;