import React, { useEffect, useState, useMemo } from "react";
import Filters from "../components/Filters";
import PostCard from "../components/PostCard";

function buildQuery(params) {
  const esc = (s) => encodeURIComponent(s);
  const pairs = [];
  for (const [k, v] of Object.entries(params)) {
    if (v == null || v === "") continue;
    pairs.push(`${k}=${esc(v)}`);
  }
  return pairs.length ? `?${pairs.join("&")}` : "";
}

export default function Home() {
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(false);

  // tags you want to show in UI (could fetch from /api/tags endpoint later)
  const allTags = useMemo(() => ["event","announcement","recuritment","ai","general","cyber security"], []);

  const [selectedTags, setSelectedTags] = useState([]);
  const [q, setQ] = useState("");
  const [page, setPage] = useState(0);
  const size = 20;

  // toggle tag
  function toggleTag(tag) {
    setSelectedTags(prev => prev.includes(tag) ? prev.filter(t => t !== tag) : [...prev, tag]);
  }
  function clearTags() { setSelectedTags([]); }

  // fetch posts when filters change
  useEffect(() => {
    setLoading(true);
    const tagsParam = selectedTags.join(",");
    const params = { tags: tagsParam || undefined, q: q || undefined, page, size };
    const query = buildQuery(params);
    fetch(`/api/posts${query}`)
      .then(r => r.json())
      .then(data => setPosts(data))
      .catch(e => { console.error("failed fetch posts", e); setPosts([]); })
      .finally(() => setLoading(false));
  }, [selectedTags, q, page]);

  return (
    <div className="w-full p-4">
      <h1 className="text-3xl font-bold mb-4 text-white">Feed</h1>

      <div className="mb-4">
        <input
          value={q}
          onChange={(e) => setQ(e.target.value)}
          placeholder="Search posts..."
          className="w-full px-3 py-2 rounded bg-slate-700 text-white"
        />
      </div>

      <Filters allTags={allTags} selectedTags={selectedTags} onToggleTag={toggleTag} onClear={clearTags} />

      {loading ? (
        <div className="text-slate-300">Loading...</div>
      ) : (
        <div className="grid grid-cols-1 gap-4">
          {posts.map(p => <PostCard key={p.id || p._id} post={p} />)}
        </div>
      )}
    </div>
  );
}