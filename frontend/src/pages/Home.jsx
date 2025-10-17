import React from "react";
import PostCard from "../components/PostCard";

export default function Home() {
  // placeholder sample posts while backend not wired
  const posts = [
    { id: "1", title: "Welcome to CBIT Tribune", body: "This is a sample post.", createdAt: new Date().toISOString(), fromScraper: false },
    { id: "2", title: "Official Announcement", body: "Scraped announcement preview.", createdAt: new Date().toISOString(), fromScraper: true }
  ];

  return (
    <div className="max-w-4xl mx-auto py-6">
      <h2 className="text-2xl font-semibold mb-4">Feed</h2>
      <div className="grid gap-4">
        {posts.map(p => <PostCard key={p.id} post={p} />)}
      </div>
    </div>
  );
}
