// src/pages/ClubProfile.jsx
import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import PostCard from "../components/PostCard";

export default function ClubProfile() {
  const { ownerId } = useParams(); // route: /clubs/:ownerId
  const [club, setClub] = useState(null);
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [err, setErr] = useState(null);

  useEffect(() => {
    if (!ownerId) return;
    setLoading(true);
    setErr(null);

    // fetch club profile (your backend likely exposes /api/clubs/{id})
    fetch(`/api/clubs/${ownerId}`)
      .then(r => {
        if (!r.ok) throw new Error(`Club not found (${r.status})`);
        return r.json();
      })
      .then(setClub)
      .catch(e => {
        console.error("Error fetching club:", e);
        setErr("Club not found");
      });

    // fetch posts for this club
    fetch(`/api/posts?ownerType=CLUB&ownerId=${encodeURIComponent(ownerId)}`)
      .then(r => {
        if (!r.ok) throw new Error(`Failed to fetch posts (${r.status})`);
        return r.json();
      })
      .then(setPosts)
      .catch(e => {
        console.error("Error fetching posts:", e);
      })
      .finally(() => setLoading(false));
  }, [ownerId]);

  return (
    <div className="w-full max-w-6xl mx-auto p-4 md:p-6">
      {err ? (
        <div className="text-red-500">{err}</div>
      ) : !club ? (
        <div className="text-gray-500">Loading profile...</div>
      ) : (
        <>
          <div className="bg-white dark:bg-slate-800 rounded-lg shadow p-6 mb-6">
            <div className="flex gap-6 items-center">
              <div className="w-20 h-20 rounded-full bg-slate-100 dark:bg-slate-700 flex items-center justify-center text-2xl font-bold text-slate-700 dark:text-slate-200">
                {(club.name || "C").slice(0,2).toUpperCase()}
              </div>
              <div>
                <h1 className="text-2xl font-bold text-slate-900 dark:text-white">{club.name}</h1>
                <div className="text-sm text-slate-500 dark:text-slate-300 mt-1">{club.category}</div>
                <p className="mt-3 text-slate-600 dark:text-slate-300">{club.description}</p>
              </div>
            </div>
          </div>

          <section>
            <h2 className="text-xl text-white font-semibold mb-4">Posts</h2>
            {loading && posts.length === 0 ? (
              <div className="text-white">Loading posts...</div>
            ) : posts.length === 0 ? (
              <div className="text-white">No posts yet.</div>
            ) : (
              posts.map(p => <PostCard key={p._id || p.id} post={{ ...p, ownerDisplay: club.name }} />)
            )}
          </section>
        </>
      )}
    </div>
  );
}