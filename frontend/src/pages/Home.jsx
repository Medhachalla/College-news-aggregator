import React, { useEffect, useState } from "react";
import PostCard from "../components/PostCard";

export default function Home() {
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetch("/api/posts")
      .then(r => r.json())
      .then(data => {
        setPosts(data);
      })
      .catch(err => {
        console.error("Failed fetching posts", err);
      })
      .finally(() => setLoading(false));
  }, []);

  return (
    <div className="max-w-4xl mx-auto p-4">
      <h1 className="text-3xl font-bold text-white mb-6">Feed</h1>
      {loading ? <p className="text-gray-400">Loading...</p> : null}
      {posts.length === 0 && !loading ? <p className="text-gray-400">No posts yet.</p> : null}
      {posts.map(p => <PostCard key={p.id || p._id} post={p} />)}
    </div>
  );
}
