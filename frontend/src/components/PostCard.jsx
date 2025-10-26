// src/components/PostCard.jsx
import React from "react";
import { useNavigate } from "react-router-dom";

function shortText(text = "", length = 140) {
  if (!text) return "";
  return text.length > length ? text.slice(0, length).trim() + "…" : text;
}

export default function PostCard({ post }) {
  const navigate = useNavigate();
  const postId = post._id || post.id;

  const onOpen = (e) => {
    // don't accidentally trigger on button clicks inside card later
    if (e.target.tagName.toLowerCase() === "a" || e.target.closest("button")) return;
    navigate(`/post/${postId}`);
  };

  return (
    <article
      onClick={onOpen}
      className="w-full cursor-pointer bg-white dark:bg-slate-800 rounded-lg shadow-sm border border-slate-100 hover:shadow-md transition p-4 flex gap-4 items-start"
      aria-labelledby={`post-title-${postId}`}
    >
      {/* Avatar / logo circle */}
      <div className="flex-shrink-0">
        <div className="w-12 h-12 rounded-full bg-slate-100 dark:bg-slate-700 flex items-center justify-center text-lg font-semibold text-slate-700 dark:text-slate-200">
          {(post.ownerType && post.ownerType[0]) || (post.title && post.title[0]) || "P"}
        </div>
      </div>

      <div className="flex-1 min-w-0">
        <h3 id={`post-title-${postId}`} className="text-base font-semibold text-slate-900 dark:text-white">
          {post.title}
        </h3>

        <p className="text-sm text-white leading-relaxed">
          {shortText(post.body || post.summary || "", 140)}
        </p>

        <div className="flex items-center justify-between mt-3 text-xs text-slate-400">
          <div className="flex items-center gap-4">
            <span className="font-mono text-xs text-slate-500">{post.ownerId || post.ownerAppId || (post.owner && post.owner.id)}</span>
            <span className="hidden sm:inline">·</span>
            <span className="text-xs text-slate-400">
              {post.createdAt ? new Date(post.createdAt).toLocaleString() : ""}
            </span>
          </div>

          <div className="flex items-center gap-2">
            <button
              onClick={(e) => { e.stopPropagation(); navigate(`/post/${postId}`); }}
              className="px-3 py-1 rounded-md bg-slate-100 dark:bg-slate-700 text-slate-700 dark:text-slate-200 text-xs"
            >
              Read
            </button>
          </div>
        </div>
      </div>
    </article>
  );
}