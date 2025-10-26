// src/pages/PostDetail.jsx
import React, { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";

export default function PostDetail() {
  const { postId } = useParams();
  const navigate = useNavigate();
  const [post, setPost] = useState(null);
  const [loading, setLoading] = useState(true);
  const [err, setErr] = useState(null);

  useEffect(() => {
    if (!postId) return;

    // preferred REST style: GET /api/posts/{id}
    // if your backend expects query param, switch the URL to `/api/posts?id=${postId}`
    fetch(`/api/posts/${postId}`)
      .then(async (res) => {
        if (!res.ok) {
          // try fallback query pattern
          if (res.status === 404) {
            const fallback = await fetch(`/api/posts?id=${postId}`);
            if (fallback.ok) return fallback.json();
          }
          throw new Error(`Failed to load post (${res.status})`);
        }
        return res.json();
      })
      .then(data => {
        // If response is array (some APIs return [post]) handle it:
        if (Array.isArray(data) && data.length > 0) setPost(data[0]);
        else setPost(data);
      })
      .catch(e => {
        console.error(e);
        setErr(e.message || "Failed to load post");
      })
      .finally(() => setLoading(false));
  }, [postId]);

  if (loading) return <div className="text-slate-300">Loading post...</div>;
  if (err) return <div className="text-red-400">Error: {err}</div>;
  if (!post) return <div className="text-slate-400">Post not found</div>;

  return (
    <div className="w-full bg-white dark:bg-slate-900 rounded-lg p-6 shadow-sm">
      <button onClick={() => navigate(-1)} className="text-sm text-slate-500 hover:underline mb-4">
        ← Back
      </button>

      <header>
        <h1 className="text-2xl font-bold text-slate-900 dark:text-white">{post.title}</h1>
        <div className="text-sm text-white">
          <span className="font-mono">{post.ownerId || post.ownerAppId || (post.owner && post.owner.id)}</span>
          <span className="mx-2">·</span>
          <span>{post.createdAt ? new Date(post.createdAt).toLocaleString() : ""}</span>
        </div>
      </header>

      <article className="prose prose-slate dark:prose-invert mt-6">
        {/* If post.body contains HTML you trust, render dangerouslySetInnerHTML
            but ensure server sanitizes before saving. Otherwise render plain text. */}
        {post.html ? (
          <div dangerouslySetInnerHTML={{ __html: post.html }} />
        ) : (
        <div className="text-white text-sm">
          <p>{post.body}</p>
        </div>
        )}
      </article>

      {/* optional: tags, like, share */}
      {post.tags && post.tags.length > 0 && (
        <div className="mt-4 flex flex-wrap gap-2">
          {post.tags.map(t => (
            <span key={t} className="text-xs px-2 py-1 rounded-md bg-slate-100 dark:bg-slate-700 text-slate-700 dark:text-slate-200">
              #{t}
            </span>
          ))}
        </div>
      )}
    </div>
  );
}