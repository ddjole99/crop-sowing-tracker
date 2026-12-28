import axios from "axios";

const http = axios.create({
  baseURL: process.env.REACT_APP_API_URL || "http://localhost:8080/api",
  headers: { "Content-Type": "application/json" },
});

// Svakom zahtevu dodaje JWT token ako je korisnik prijavljen
http.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Istekao ili neispravan token: odjavi korisnika i vrati ga na prijavu
http.interceptors.response.use(
  (response) => response,
  (error) => {
    const isLogin = error.config?.url?.startsWith("/auth/");
    if (error.response?.status === 401 && !isLogin && localStorage.getItem("token")) {
      localStorage.removeItem("token");
      localStorage.removeItem("me");
      window.location.href = "/login";
    }
    return Promise.reject(error);
  }
);

export default http;
