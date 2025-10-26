// src/pages/ClubProfile.jsx
import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import PostCard from "../components/PostCard";

export default function ClubProfile(){
  const { ownerId } = useParams(); // route: /clubs/:ownerId
  const [club, setClub] = useState(null);
  const [posts, setPosts] = useState([]);
  const [loadingProfile, setLoadingProfile] = useState(true);
  const [loadingPosts, setLoadingPosts] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    if(!ownerId) return;
    setLoadingProfile(true);
    fetch(`/api/clubs/${encodeURIComponent(ownerId)}`)
      .then(res => {
        if (!res.ok) throw new Error(`Profile fetch failed: ${res.status}`);
        return res.json();
      })
      .then(data => setClub(data))
      .catch(err => {
        console.error("Error loading club profile:", err);
        setError(err.message);
      })
      .finally(() => setLoadingProfile(false));
  }, [ownerId]);

  useEffect(() => {
    if(!ownerId) return;
    setLoadingPosts(true);
    // IMPORTANT: backend expects ownerType "CLUB" (uppercase). Use exactly that.
    const url = `/api/posts?ownerType=CLUB&ownerId=${encodeURIComponent(ownerId)}`;
    fetch(url)
      .then(res => {
        if (!res.ok) {
          // if 404 or 403, don't break UI — show message
          if (res.status === 404) return [];
          throw new Error(`Posts fetch failed: ${res.status}`);
        }
        return res.json();
      })
      .then(data => setPosts(Array.isArray(data) ? data : []))
      .catch(err => {
        console.error("Error loading posts for club:", err);
        setError(err.message);
      })
      .finally(() => setLoadingPosts(false));
  }, [ownerId]);

  if (loadingProfile) return <div>Loading club profile...</div>;
  if (error) return <div style={{color:'red'}}>Error: {error}</div>;
  if (!club) return <div>Club not found.</div>;

  return (
    <div className="container mx-auto p-4">
      <div className="bg-white rounded shadow p-4 mb-4">
        <h1 className="text-2xl font-bold">{club.name || club.title || "Club"}</h1>
        {club.description && <p className="text-sm text-gray-700">{club.description}</p>}
        <div className="mt-2 text-gray-500 text-sm">
          <div>Category: {club.category || "—"}</div>
          <div>Recruitment: {club.recruitmentOpen ? "Open" : "Closed"}</div>
          <div>ID: {club.id || club._id}</div>
        </div>
      </div>

      <div className="mb-4">
        <h2 className="text-xl font-semibold">Posts</h2>
        {loadingPosts ? (
          <div>Loading posts...</div>
        ) : posts.length === 0 ? (
          <div>No posts yet.</div>
        ) : (
          posts.map(p => <PostCard key={p.id || p._id} post={p} />)
        )}
      </div>
    </div>
  );
}