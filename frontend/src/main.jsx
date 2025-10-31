// src/main.jsx
import React from "react";
import { createRoot } from "react-dom/client";
import { BrowserRouter } from "react-router-dom";
import App from "./App";
import "./index.css";

// ✅ import CSRF init + API
import API, { initCsrf } from "./services/api";

const container = document.getElementById("root");
const root = createRoot(container);

// ✅ Start App only after CSRF token is fetched
async function startApp() {
  try {
    await initCsrf();
    console.log("✅ CSRF token initialized");
  } catch (e) {
    console.error("❌ CSRF initialization failed:", e);
  }

  root.render(
    <React.StrictMode>
      <BrowserRouter>
        <App />
      </BrowserRouter>
    </React.StrictMode>
  );
}

startApp();
