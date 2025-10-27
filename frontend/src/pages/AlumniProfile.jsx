// src/pages/AlumniProfile.jsx
import React, { useEffect, useState } from "react";

import { Link, useParams } from "react-router-dom";
import PostCard from "../components/PostCard";
import { canCreatePost } from "/src/lib/auth";
import FollowButton from "/src/components/FollowButton";

export default function AlumniProfile() {
  const { ownerId } = useParams(); // route: /alumni/:ownerId
  
  const [alumni, setAlumni] = useState(null);
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [err, setErr] = useState(null);

  const userMongoId = "68feadc4351c4a2da5ef56bf";

  useEffect(() => {
    async function fetchData() {
      try {
        const alumRes = await fetch(`/api/alumni/${ownerId}`);
        const alumData = await alumRes.json();
        setAlumni(alumData);

        const postRes = await fetch(`/api/posts?ownerType=ALUMNI&ownerId=${ownerId}`);
        const postData = await postRes.json();
        setPosts(postData);
      } catch (err) {
        console.error("Error fetching alumni profile:", err);
      } finally {
        setLoading(false);
      }
    }
    fetchData();
  }, [ownerId]);

  if (loading) return <p className="text-center mt-10">Loading...</p>;
  if (!alumni) return <p className="text-center mt-10">Profile not found</p>;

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
            {/* 🟢 Follow Button */}
            <div className="mt-4">
              <FollowButton ownerType="ALUMNI" ownerId={ownerId} />
            </div>
          </div>
          
            {/* 🟠 Create Post (visible only for Admin/Contributor) */}
            {canCreatePost() && (
              <div className="mb-4 text-right">
                <Link
                  to={`/create-post?ownerType=ALUMNI&ownerId=${encodeURIComponent(ownerId)}`}
                  className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
                >
                  + Create Post for {alumni.name || "this Alumni"}
                </Link>
              </div>
            )}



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