import React, { useState } from "react";
import { useNavigate, Link } from "react-router-dom";

/**
 * Register page
 * - posts to /api/auth/register
 * - sends: { email, password, name, roles }
 */
export default function Register() {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [roles, setRoles] = useState({
    USER: true, // default true can be changed if you want
    ADMIN: false,
    CONTRIBUTOR: false,
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const navigate = useNavigate();

  function toggleRole(role) {
    setRoles(prev => ({ ...prev, [role]: !prev[role] }));
  }

  async function submit(e) {
    e.preventDefault();
    setError(null);
    setLoading(true);

    const chosenRoles = Object.entries(roles)
      .filter(([, val]) => !!val)
      .map(([k]) => k);

    try {
      const res = await fetch("/api/auth/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          name,
          email,
          password,
          roles: chosenRoles.length ? chosenRoles : undefined
        })
      });

      if (!res.ok) {
        const text = await res.text();
        throw new Error(text || `Error ${res.status}`);
      }

      // registration success -> go to login
      navigate("/login");
    } catch (err) {
      setError(err.message || "Registration failed");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-50 p-4">
      <div className="max-w-md w-full bg-white p-6 rounded shadow">
        <h2 className="text-2xl font-semibold mb-4">Create account</h2>

        <form onSubmit={submit} className="space-y-4">
          <div>
            <label className="block text-sm">Name</label>
            <input required value={name} onChange={e=>setName(e.target.value)}
              className="mt-1 block w-full rounded border px-3 py-2" />
          </div>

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
            <label className="block text-sm mb-2">Roles (optional)</label>
            <div className="flex gap-3">
              {["USER","CONTRIBUTOR","ADMIN"].map(r => (
                <label key={r} className="inline-flex items-center gap-2 text-sm">
                  <input type="checkbox" checked={!!roles[r]} onChange={()=>toggleRole(r)} />
                  <span>{r}</span>
                </label>
              ))}
            </div>
            <p className="text-xs text-gray-500 mt-1">If you leave roles unchecked, server will default to USER.</p>
          </div>

          <div>
            <button disabled={loading} className="w-full bg-green-600 text-white py-2 rounded">
              {loading ? "Registering…" : "Register"}
            </button>
          </div>

          {error && <div className="text-red-600 text-sm">{error}</div>}

          <div className="text-sm text-center">
            Already have an account? <Link to="/login" className="text-blue-600">Log in</Link>
          </div>
        </form>
      </div>
    </div>
  );
}