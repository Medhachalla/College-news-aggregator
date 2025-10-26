import React, { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";

export default function ClubProfile() {
  // route should be /clubs/:id
  const { id } = useParams();
  const [profile, setProfile] = useState(null);
  const [posts, setPosts] = useState([]);
  const [loadingProfile, setLoadingProfile] = useState(true);
  const [loadingPosts, setLoadingPosts] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    if (!id) return;

    setError(null);
    setLoadingProfile(true);
    setLoadingPosts(true);

    // 1) load club profile
    fetch(`/api/clubs/${encodeURIComponent(id)}`)
      .then((r) => {
        if (!r.ok) {
          if (r.status === 404) return Promise.resolve(null);
          return Promise.reject(`Profile fetch failed: ${r.status}`);
        }
        return r.json();
      })
      .then((data) => setProfile(data))
      .catch((err) => {
        console.error("Club profile load error:", err);
        setError("Failed to load club profile");
      })
      .finally(() => setLoadingProfile(false));

    // 2) load posts - try controller endpoint first, fallback to generic posts query
    const tryController = fetch(`/api/clubs/${encodeURIComponent(id)}/posts`);
    tryController
      .then((r) => {
        // If controller endpoint exists and returns OK, parse JSON
        if (r.ok) return r.json();
        // otherwise fallback to generic endpoint
        console.warn(`/api/clubs/${id}/posts returned ${r.status}, falling back`);
        return fetch(
          `/api/posts?ownerType=CLUB&ownerId=${encodeURIComponent(id)}`
        ).then((r2) => {
          if (!r2.ok) {
            throw `Posts fetch failed: ${r2.status}`;
          }
          return r2.json();
        });
      })
      .then((data) => {
        // Some APIs return object { posts: [...] } while others return array
        if (!data) setPosts([]);
        else if (Array.isArray(data)) setPosts(data);
        else if (Array.isArray(data.posts)) setPosts(data.posts);
        else setPosts([]);
      })
      .catch((err) => {
        console.error("Club posts load error:", err);
        setError((e) => (e ? e + " / posts error" : "Failed to load posts"));
        setPosts([]);
      })
      .finally(() => setLoadingPosts(false));
  }, [id]);

  return (
    <div className="max-w-4xl mx-auto p-4">
      <nav className="mb-4">
        <Link to="/">Home</Link> · <Link to="/clubs">Clubs</Link> ·{" "}
        <Link to="/alumni">Alumni</Link>
      </nav>

      {loadingProfile ? (
        <p>Loading profile…</p>
      ) : profile ? (
        <header className="mb-4">
          <h1 className="text-2xl font-bold">{profile.name}</h1>
          {profile.domain && <p className="text-sm text-gray-600">{profile.domain}</p>}
          {profile.description && <p className="mt-2">{profile.description}</p>}
        </header>
      ) : (
        <p>No club found.</p>
      )}

      <section>
        <h2 className="text-xl font-semibold mb-2">Posts</h2>

        {loadingPosts ? (
          <p>Loading posts…</p>
        ) : posts.length === 0 ? (
          <p>No posts found.</p>
        ) : (
          <div className="grid gap-4">
            {posts.map((p) => (
              <article
                key={p._id ?? p.id ?? p.title}
                className="p-4 border rounded shadow-sm"
              >
                <h3 className="font-semibold">{p.title}</h3>
                <p className="mt-2">{p.body}</p>
                {p.createdAt && (
                  <div className="text-xs text-gray-500 mt-2">{p.createdAt}</div>
                )}
              </article>
            ))}
          </div>
        )}
      </section>

      {error && <div className="mt-4 text-red-600">Error: {error}</div>}
    </div>
  );
}