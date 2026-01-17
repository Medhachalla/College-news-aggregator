import axios from "axios";

const API_BASE_URL = import.meta.env.VITE_API_URL || "http://localhost:8080/api";

const API = axios.create({
  baseURL: API_BASE_URL,
  withCredentials: true
});

export async function initCsrf() {
  const r = await API.get("/auth/csrf");
  const token = r.data._csrf;
  API.defaults.headers.common["X-CSRF-TOKEN"] = token;
  return token;
}

export default API;
