import React, { useState } from "react";
import { useNavigate, useSearchParams } from "react-router-dom";
import API, { initCsrf } from "/src/services/api";
import { getUser, hasRole } from "/src/lib/auth";

export default function CreatePost() {
  const navigate = useNavigate();
  const [params] = useSearchParams();
  const ownerType = params.get("ownerType") || "";
  const ownerId = params.get("ownerId") || "";

  const [title, setTitle] = useState("");
  const [body, setBody] = useState("");
  const [tags, setTags] = useState("");
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);

  const user = getUser();

  // 🛡 RBAC Check: only ADMIN or CONTRIBUTOR can access this page
  if (!user || (!hasRole("ADMIN") && !hasRole("CONTRIBUTOR"))) {
    return (
      <div className="p-6 text-center text-red-600">
        Access denied — only Admins or Contributors can create posts.
      </div>
    );
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setError(null);
    setLoading(true);

    try {
      await initCsrf(); // ensure CSRF token before POST
      const payload = {
        title,
        body,
        tags: tags.split(",").map((t) => t.trim()).filter(Boolean),
        ownerType,
        ownerId,
        fromScraper: false,
      };

      const res = await API.post("/posts", payload);
      if (!res || !res.data) throw new Error("No response from server");

      alert("✅ Post created successfully!");

      // redirect back to the relevant profile page
      if (ownerType === "CLUB")
        navigate(`/clubs/${encodeURIComponent(ownerId)}`);
      else if (ownerType === "ALUMNI")
        navigate(`/alumni/${encodeURIComponent(ownerId)}`);
      else navigate("/");
    } catch (err) {
      console.error("Error creating post:", err);
      setError(err.response?.data?.message || err.message || "Failed to create post");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="container mx-auto p-4 max-w-lg">
      <h1 className="text-2xl font-bold mb-4">Create New Post</h1>

      {ownerType && ownerId && (
        <div className="mb-3 text-gray-600 text-sm">
          Posting under: <b>{ownerType}</b> → <code>{ownerId}</code>
        </div>
      )}

      <form onSubmit={handleSubmit} className="space-y-4">
        <div>
          <label className="block text-sm font-medium">Title</label>
          <input
            required
            value={title}
            onChange={(e) => setTitle(e.target.value)}
            className="border rounded w-full p-2"
            placeholder="Enter post title"
          />
        </div>

        <div>
          <label className="block text-sm font-medium">Body</label>
          <textarea
            required
            value={body}
            onChange={(e) => setBody(e.target.value)}
            className="border rounded w-full p-2 h-32"
            placeholder="Write your post content..."
          />
        </div>

        <div>
          <label className="block text-sm font-medium">Tags (comma separated)</label>
          <input
            value={tags}
            onChange={(e) => setTags(e.target.value)}
            className="border rounded w-full p-2"
            placeholder="e.g. tech, robotics, ai"
          />
        </div>

        {error && <div className="text-red-600 text-sm">{error}</div>}

        <button
          disabled={loading}
          type="submit"
          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700 disabled:opacity-50"
        >
          {loading ? "Posting..." : "Create Post"}
        </button>
      </form>
    </div>
  );
}