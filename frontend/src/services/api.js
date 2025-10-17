import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080/api",
  withCredentials: true
});

export async function initCsrf() {
  const r = await API.get("/auth/csrf");
  const token = r.data._csrf;
  API.defaults.headers.common["X-CSRF-TOKEN"] = token;
  return token;
}

export default API;
