import React, { useState } from "react";
import { useNavigate, Link } from "react-router-dom";

export default function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [err, setErr] = useState(null);
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  async function submit(e) {
    e.preventDefault();
    setErr(null);
    setLoading(true);

    try {
      const res = await fetch("/api/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        credentials: "include",
        body: JSON.stringify({ email, password })
      });

      if (!res.ok) {
        const txt = await res.text();
        throw new Error(txt || `Login failed ${res.status}`);
      }

      const user = await res.json();
      // store user (for now) — replace with token logic later
      localStorage.setItem("user", JSON.stringify(user));

      navigate("/"); // go to home page after login
    } catch (e) {
      setErr(e.message || "Login failed");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-50 p-4">
      <div className="max-w-md w-full bg-white p-6 rounded shadow">
        <h2 className="text-2xl font-semibold mb-4">Sign in</h2>

        <form onSubmit={submit} className="space-y-4">
          <div>
            <label className="block text-sm">Email</label>
            <input required type="email" value={email} onChange={e=>setEmail(e.target.value)}
              className="mt-1 block w-full rounded border px-3 py-2" />
          </div>

          <div>
            <label className="block text-sm">Password</label>
            <input required type="password" value={password} onChange={e=>setPassword(e.target.value)}
              className="mt-1 block w-full rounded border px-3 py-2" />
          </div>

          <div>
            <button disabled={loading} className="w-full bg-blue-600 text-white py-2 rounded">
              {loading ? "Signing in…" : "Sign in"}
            </button>
          </div>

          {err && <div className="text-red-600 text-sm">{err}</div>}

          <div className="text-sm text-center">
            New here? <Link to="/register" className="text-blue-600">Create an account</Link>
          </div>
        </form>
      </div>
    </div>
  );
}