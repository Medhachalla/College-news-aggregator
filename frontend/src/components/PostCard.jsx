import React from "react";

export default function PostCard({ post }) {
  const created = post.createdAt ? new Date(post.createdAt).toLocaleString() : "";
  return (
    <article className="bg-white/5 p-4 rounded-md shadow-md mb-4">
      <div className="flex items-center justify-between mb-2">
        <div className="text-sm text-gray-300">
          <strong>{post.title}</strong>
        </div>
        <div className="text-xs text-gray-400">{created}</div>
      </div>
      <p className="text-gray-200">{post.body}</p>
      <div className="mt-3 text-xs text-gray-400">
        {post.ownerType} • {post.ownerId}
      </div>
    </article>
  );
}
