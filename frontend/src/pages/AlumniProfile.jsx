// src/pages/AlumniProfile.jsx
import React, { useEffect, useState } from "react";
import { data,useParams } from "react-router-dom";
import PostCard from "../components/PostCard";

export default function AlumniProfile() {
  const { ownerId } = useParams(); // route: /alumni/:ownerId
  
  const [alumni, setAlumni] = useState(null);
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [err, setErr] = useState(null);

  useEffect(() => {
    if (!ownerId) return;
    setLoading(true);
    setErr(null);

    fetch(`/api/alumni/${ownerId}`)
      .then(r => {
       if (!r.ok) throw new Error(`Alumni not found (${r.status})`);
        return r.json();
      })
      .then(data => {
        console.log("Alumni data:", data); // Log the alumni data
        setAlumni(data);
        return data;
      })
      .catch(e => {
        console.error("Error fetching alumni:", e);
        setErr("Alumni not found");
      });

    fetch(`/api/posts?ownerType=ALUMNI&ownerId=${encodeURIComponent(ownerId)}`)
      .then(r => {
        if (!r.ok) throw new Error(`Failed to fetch posts (${r.status})`);
        return r.json();
      })
      .then(data => {
        console.log("Posts data:", data); // Log the posts data
        setPosts(data);
        return data;
      })
      .catch(e => {
        console.error("Error fetching posts:", e);
      })
      .finally(() => setLoading(false));
  }, [ownerId]);

  return (
    <div className="w-full max-w-6xl mx-auto p-4 md:p-6">
      {err ? (
        <div className="text-red-500">{err}</div>
      ) : !alumni ? (
        <div className="text-gray-500">Loading profile...</div>
      ) : (
        <>
          <div className="bg-white dark:bg-slate-800 rounded-lg shadow p-6 mb-6">
            <div className="flex gap-6 items-center">
              <div className="w-20 h-20 rounded-full bg-slate-100 dark:bg-slate-700 flex items-center justify-center text-2xl font-bold text-slate-700 dark:text-slate-200">
                {(alumni.name || "A").slice(0,2).toUpperCase()}
              </div>
              <div>
                <h1 className="text-2xl font-bold text-slate-900 dark:text-white">{alumni.name}</h1>
                <div className="text-sm text-slate-500 dark:text-slate-300 mt-1">{alumni.company || alumni.batch}</div>
                <p className="mt-3 text-slate-600 dark:text-slate-300">{alumni.bio || alumni.description}</p>
              </div>
            </div>
          </div>

          <section>
            <h2 className="text-xl text-white font-semibold mb-4">Posts</h2>
            {loading && posts.length === 0 ? (
              <div className="text-gray-500">Loading posts...</div>
            ) : posts.length === 0 ? (
              <div className="text-gray-500">No posts yet.</div>
            ) : ( posts.map(p => 
              { 
              return <PostCard key={p._id || p.id} post={{ ...p, ownerDisplay: alumni.name }} />
})
             )}
          </section>
        </>
      )}
    </div>
  );
}