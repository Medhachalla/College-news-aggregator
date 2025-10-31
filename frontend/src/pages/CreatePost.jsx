// src/pages/CreatePost.jsx
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function CreatePost() {
  const [title, setTitle] = useState("");
  const [body, setBody] = useState("");
  const [tags, setTags] = useState("");
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);

  const navigate = useNavigate();

  const stored = localStorage.getItem("user");
  const user = stored ? JSON.parse(stored) : null;

  function parseTags(s) {
    return s
      .split(",")
      .map((t) => t.trim())
      .filter(Boolean)
      .map((t) => t.toLowerCase());
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setError(null);

    if (!user) {
      setError("You must be logged in to post.");
      return;
    }

    if (!title || !body) {
      setError("Title and body are required.");
      return;
    }

    // ✅ Assign post owner info
    const payload = {
      title,
      body,
      tags: parseTags(tags),
      ownerId: user.email,
      ownerType: user.roles.includes("ADMIN")
        ? "ADMIN"
        : user.roles.includes("CONTRIBUTOR")
        ? "CONTRIBUTOR"
        : "USER",
    };

    setLoading(true);

    try {
      const res = await fetch("/api/posts", {
        method: "POST",
        credentials: "include",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });

      const txt = await res.text();

      if (res.ok) {
        navigate("/");
      } else {
        setError(txt || `Request failed: ${res.status}`);
      }
    } catch (err) {
      console.error("Create post error", err);
      setError("Network or server error");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="p-8 max-w-3xl mx-auto">
      <h2 className="text-2xl mb-4">Create New Post</h2>

      <form onSubmit={handleSubmit}>
        <label className="block mb-2">Title</label>
        <input
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          className="w-full p-2 mb-4"
        />

        <label className="block mb-2">Body</label>
        <textarea
          value={body}
          onChange={(e) => setBody(e.target.value)}
          rows={8}
          className="w-full p-2 mb-4"
        />

        <label className="block mb-2">Tags (comma separated)</label>
        <input
          value={tags}
          onChange={(e) => setTags(e.target.value)}
          className="w-full p-2 mb-4"
        />

        <button type="submit" className="btn-primary" disabled={loading}>
          {loading ? "Creating..." : "Create Post"}
        </button>

        {error && <div style={{ color: "salmon", marginTop: 12 }}>{error}</div>}

        <div style={{ marginTop: 12, color: "#999", fontSize: 13 }}>
          <strong>Debug:</strong> user =
          <pre style={{ display: "inline" }}> {JSON.stringify(user)} </pre>
        </div>
      </form>
    </div>
  );
}
