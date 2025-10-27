import React, { useState, useEffect } from "react";

/**
 * FollowButton
 * Props:
 *  - ownerType: "ALUMNI" | "CLUB"
 *  - ownerId: application-level owner id (e.g. "ALUM_2019_0002" or "CLUB_foo_1")
 *  - initiallyFollowing: boolean (optional) initial state
 *  - className: optional CSS class string
 */
export default function FollowButton({
  ownerType,
  ownerId,
  initiallyFollowing = false,
  className = "",
}) {
  const [following, setFollowing] = useState(Boolean(initiallyFollowing));
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  // dev fallback: if you want to hardcode test id set REACT_APP_TEST_USER_ID in .env
 

  // get logged-in mongo id from localStorage (your frontend login should store user JSON)
  function getLocalUserId() {
    try {
      const raw = localStorage.getItem("user");
      if (!raw) return null;
      const parsed = JSON.parse(raw);
      return parsed?.id || parsed?._id || null;
    } catch (e) {
      return null;
    }
  }

  useEffect(() => {
    setFollowing(Boolean(initiallyFollowing));
  }, [initiallyFollowing]);

  async function toggleFollow() {
    setError(null);
    setLoading(true);

    const localId = getLocalUserId();
    const query = localId ? `?testUserId=${encodeURIComponent(localId)}` : (ENV_TEST_ID ? `?testUserId=${encodeURIComponent(ENV_TEST_ID)}` : "");

    try {
      const res = await fetch(`/api/follow${query}`, {
        method: "POST",
        credentials: "include",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ ownerType, ownerId }),
      });

      const text = await res.text();
      let data = null;
      try { data = text ? JSON.parse(text) : null; } catch (e) { data = null; }

      if (res.ok) {
        if (data && typeof data.following === "boolean") {
          setFollowing(data.following);
        } else {
          // fallback flip
          setFollowing((p) => !p);
        }
      } else if (res.status === 401) {
        setError("You must be signed in to follow.");
      } else {
        setError((data && (data.error || data.message)) || `Server returned ${res.status}`);
      }
    } catch (err) {
      console.error("Follow error", err);
      setError("Network error");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div style={{ display: "inline-block" }}>
      <button
        className={className}
        onClick={toggleFollow}
        disabled={loading}
        aria-pressed={following}
        style={{
          padding: "8px 12px",
          borderRadius: 6,
          border: "none",
          cursor: loading ? "progress" : "pointer",
          background: following ? "#f59e0b" : "#2563eb",
          color: "white",
          fontWeight: 600,
        }}
      >
        {loading ? "Processing..." : following ? "Following" : "Follow"}
      </button>

      {error && (
        <div style={{ color: "salmon", marginTop: 6, fontSize: 13 }}>
          {error}
        </div>
      )}
    </div>
  );
}