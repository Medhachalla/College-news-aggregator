// src/components/PostCard.jsx
import React from "react";

export default function PostCard({ post }){
  const created = post.createdAt ? new Date(post.createdAt).toLocaleString() : "";
  return (
    <div className="bg-white border rounded p-4 mb-3">
      <div className="flex justify-between items-start">
        <div>
          <h3 className="font-bold text-lg">{post.title || "Untitled"}</h3>
          <div className="text-sm text-gray-600">{created}</div>
        </div>
      </div>
      <p className="mt-2 text-gray-800">{post.body || post.text || ""}</p>

      <div className="mt-3 text-xs text-gray-500">
        Owner: {post.ownerType || post.owner} • OwnerId: {post.ownerId}
      </div>
    </div>
  );
}