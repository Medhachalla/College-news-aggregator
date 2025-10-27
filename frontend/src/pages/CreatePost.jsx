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

  // read logged-in user from localStorage (dev / simple auth)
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

    // basic validation
    if (!title || !body) {
      setError("Title and body are required.");
      return;
    }

    // Build post payload
    const payload = {
      title,
      body,
      tags: parseTags(tags),
    };

    // If user exists and has contributor role, attach ownerType/ownerId
    // NOTE: your user object shape might differ; adapt below fields
    // Common shapes we've used earlier:
    //  user.roles = ["USER","CONTRIBUTOR"]
    //  user.ownerType = "ALUMNI" | "CLUB"
    //  user.ownerId = "ALUM_2020_0003" | "CLUB_xxx"
    if (user && Array.isArray(user.roles) && user.roles.includes("CONTRIBUTOR")) {
      // try to use explicit owner fields
      if (user.ownerType && user.ownerId) {
        payload.ownerType = user.ownerType;
        payload.ownerId = user.ownerId;
      } else if (user.appOwnerType && user.appOwnerId) {
        // some variants use different keys
        payload.ownerType = user.appOwnerType;
        payload.ownerId = user.appOwnerId;
      } else {
        // As last resort use "id" if your frontend earlier stored the alumni/club id there
        if (user.id && user.ownerType) {
          payload.ownerId = user.id;
          payload.ownerType = user.ownerType;
        }
      }
    }

    setLoading(true);

    try {
      const res = await fetch("/api/posts", {
        method: "POST",
        credentials: "include",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });

      const text = await res.text();
      let data;
      try {
        data = text ? JSON.parse(text) : null;
      } catch (err) {
        data = null;
      }

      if (res.ok) {
        // created
        navigate("/"); // or wherever you want to go after posting
      } else {
        // server returned error: show message if available
        const msg = (data && data.error) || data || `Request failed with status ${res.status}`;
        setError(msg);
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
        <input value={title} onChange={(e) => setTitle(e.target.value)} className="w-full p-2 mb-4" />

        <label className="block mb-2">Body</label>
        <textarea value={body} onChange={(e) => setBody(e.target.value)} rows={8} className="w-full p-2 mb-4" />

        <label className="block mb-2">Tags (comma separated)</label>
        <input value={tags} onChange={(e) => setTags(e.target.value)} className="w-full p-2 mb-4" />

        <div>
          <button type="submit" className="btn-primary" disabled={loading}>
            {loading ? "Creating..." : "Create Post"}
          </button>
        </div>

        {error && <div style={{ color: "salmon", marginTop: 12 }}>{error}</div>}

        <div style={{ marginTop: 12, color: "#999", fontSize: 13 }}>
          <strong>Debug:</strong> your user: <pre style={{display:"inline"}}>{JSON.stringify(user)}</pre>
        </div>
      </form>
    </div>
  );
}