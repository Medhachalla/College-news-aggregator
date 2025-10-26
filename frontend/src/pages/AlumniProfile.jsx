// src/pages/AlumniProfile.jsx
import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import PostCard from "../components/PostCard";

export default function AlumniProfile(){
  const { ownerId } = useParams(); // route: /alumni/:ownerId
  const [alumni, setAlumni] = useState(null);
  const [posts, setPosts] = useState([]);
  const [loadingProfile, setLoadingProfile] = useState(true);
  const [loadingPosts, setLoadingPosts] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    if(!ownerId) return;
    setLoadingProfile(true);
    fetch(`/api/alumni/${encodeURIComponent(ownerId)}`)
      .then(res => {
        if (!res.ok) throw new Error(`Profile fetch failed: ${res.status}`);
        return res.json();
      })
      .then(data => setAlumni(data))
      .catch(err => {
        console.error("Error loading alumni profile:", err);
        setError(err.message);
      })
      .finally(() => setLoadingProfile(false));
  }, [ownerId]);

  useEffect(() => {
    if(!ownerId) return;
    setLoadingPosts(true);
    const url = `/api/posts?ownerType=ALUMNI&ownerId=${encodeURIComponent(ownerId)}`;
    fetch(url)
      .then(res => {
        if (!res.ok) {
          if (res.status === 404) return [];
          throw new Error(`Posts fetch failed: ${res.status}`);
        }
        return res.json();
      })
      .then(data => setPosts(Array.isArray(data) ? data : []))
      .catch(err => {
        console.error("Error loading alumni posts:", err);
        setError(err.message);
      })
      .finally(() => setLoadingPosts(false));
  }, [ownerId]);

  if (loadingProfile) return <div>Loading alumni profile...</div>;
  if (error) return <div style={{color:'red'}}>Error: {error}</div>;
  if (!alumni) return <div>Alumni not found.</div>;

  return (
    <div className="container mx-auto p-4">
      <div className="bg-white rounded shadow p-4 mb-4">
        <h1 className="text-2xl font-bold">{alumni.name}</h1>
        {alumni.bio && <p className="text-sm text-gray-700">{alumni.bio}</p>}
        <div className="mt-2 text-gray-500 text-sm">
          <div>Batch: {alumni.batch || "—"}</div>
          <div>Company: {alumni.company || "—"}</div>
         
        </div>
      </div>

      <div className="mb-4">
        <h2 className="text-xl font-semibold">Posts</h2>
        {loadingPosts ? (
          <div>Loading posts...</div>
        ) : posts.length === 0 ? (
          <div>No posts yet.</div>
        ) : (
          posts.map(p => <PostCard key={p.id || p._id} {...p} />)
        )}
      </div>
    </div>
  );
}