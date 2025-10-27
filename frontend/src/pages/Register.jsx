// src/pages/Register.jsx
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Register() {
  const navigate = useNavigate();

  const [email, setEmail] = useState("");
  const [name, setName] = useState("");
  const [password, setPassword] = useState("");
  const [role, setRole] = useState("USER"); // "USER" | "CONTRIBUTOR" | "ADMIN" (admin usually set by admin)
  const [contribType, setContribType] = useState("ALUMNI"); // when role === CONTRIBUTOR
  const [ownerIdInput, setOwnerIdInput] = useState(""); // optional explicit ownerId if you allow it
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [successMsg, setSuccessMsg] = useState(null);

  function normalizeRoles(selectedRole) {
    // backend expects array of role strings: e.g. ["CONTRIBUTOR"]
    // If you want multi-roles selection, change this function accordingly
    if (!selectedRole) return ["USER"];
    return [selectedRole.toUpperCase()];
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setError(null);
    setSuccessMsg(null);

    if (!email || !password) {
      setError("Email and password are required.");
      return;
    }

    const roles = normalizeRoles(role);
    const payload = {
      email: email.trim().toLowerCase(),
      password,
      name,
      roles,
    };

    // only send ownerType/ownerId if user chose CONTRIBUTOR
    if (roles.includes("CONTRIBUTOR")) {
      // ownerType must be ALUMNI or CLUB; backend will auto-generate ownerId if omitted
      payload.ownerType = contribType?.toUpperCase() === "CLUB" ? "CLUB" : "ALUMNI";
      if (ownerIdInput && ownerIdInput.trim()) payload.ownerId = ownerIdInput.trim();
    }

    setLoading(true);
    try {
      const res = await fetch("/api/auth/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });

      const text = await res.text();
      let data = null;
      try { data = text ? JSON.parse(text) : null; } catch (err) { data = null; }

      if (!res.ok) {
        // server returned error message either as plain text or JSON
        const msg = (data && data.error) || data || text || `Server returned ${res.status}`;
        setError(msg);
        setLoading(false);
        return;
      }

      // success: backend should return created user (AuthResponse)
      // AuthResponse example: { id, email, name, roles, ownerType?, ownerId? }
      const created = data;
      setSuccessMsg("Registered successfully.");

      // store minimal user info in localStorage for frontend usage
      // (This is used by FollowButton etc in dev — later replace with JWT/session)
      localStorage.setItem("user", JSON.stringify(created));

      // navigate to home / login / or desired page
      setTimeout(() => navigate("/"), 700);
    } catch (err) {
      console.error("Register error:", err);
      setError("Network or server error. See console.");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="max-w-2xl mx-auto p-6">
      <h1 className="text-2xl font-bold mb-4">Create account</h1>

      <form onSubmit={handleSubmit} className="space-y-4">
        <div>
          <label className="block text-sm font-medium">Full name</label>
          <input
            className="w-full mt-1 p-2 border rounded"
            value={name}
            onChange={(e) => setName(e.target.value)}
            placeholder="Your name"
          />
        </div>

        <div>
          <label className="block text-sm font-medium">Email</label>
          <input
            className="w-full mt-1 p-2 border rounded"
            type="email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            placeholder="you@example.com"
          />
        </div>

        <div>
          <label className="block text-sm font-medium">Password</label>
          <input
            className="w-full mt-1 p-2 border rounded"
            type="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            placeholder="Choose a secure password"
          />
        </div>

        <div>
          <label className="block text-sm font-medium">Role</label>
          <select
            value={role}
            onChange={(e) => setRole(e.target.value)}
            className="mt-1 p-2 border rounded"
          >
            <option value="USER">User (default)</option>
            <option value="CONTRIBUTOR">Contributor (club/alumni)</option>
            <option value="ADMIN">Admin (usually set by other admin)</option>
          </select>
        </div>

        {role === "CONTRIBUTOR" && (
          <div className="p-3 bg-slate-800 rounded">
            <div className="mb-2 text-sm text-slate-200">Contributor details</div>

            <label className="block text-sm">Contributor type</label>
            <select
              value={contribType}
              onChange={(e) => setContribType(e.target.value)}
              className="mt-1 p-2 border rounded w-full"
            >
              <option value="ALUMNI">Alumni</option>
              <option value="CLUB">Club</option>
            </select>

            <div className="mt-3 text-sm text-slate-300">
              <div>
                <label>Optional ownerId</label>
              </div>
              <input
                className="w-full mt-1 p-2 border rounded bg-white"
                value={ownerIdInput}
                onChange={(e) => setOwnerIdInput(e.target.value)}
                placeholder="Leave blank to auto-generate (recommended)"
              />
              <p className="text-xs text-slate-400 mt-1">
                If you leave ownerId blank the server will create a unique ownerId for this contributor.
              </p>
            </div>
          </div>
        )}

        <div>
          <button
            type="submit"
            disabled={loading}
            className="px-4 py-2 bg-blue-600 text-white rounded"
          >
            {loading ? "Registering…" : "Register"}
          </button>
        </div>

        {error && (
          <div className="text-sm text-red-400 mt-2">
            {typeof error === "string" ? error : JSON.stringify(error)}
          </div>
        )}

        {successMsg && (
          <div className="text-sm text-green-400 mt-2">{successMsg}</div>
        )}
      </form>
    </div>
  );
}