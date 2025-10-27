import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";

/**
 * Following page - shows clubs and alumni the current user follows.
 * Uses /api/follow/list?testUserId=... for local testing (backend accepts testUserId).
 */
export default function Following() {
  const [loading, setLoading] = useState(true);
  const [clubs, setClubs] = useState([]);
  const [alumni, setAlumni] = useState([]);
  const [error, setError] = useState(null);

  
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
    async function load() {
      setLoading(true);
      setError(null);
      const localId = getLocalUserId();
      const query = localId ? `?testUserId=${encodeURIComponent(localId)}` : (TEST_USER_ID ? `?testUserId=${encodeURIComponent(TEST_USER_ID)}` : "");
      const url = `/api/follow/list${query}`;

      try {
        const res = await fetch(url);
        if (!res.ok) {
          const txt = await res.text();
          let parsed = null;
          try { parsed = txt ? JSON.parse(txt) : null; } catch (e) { parsed = null; }
          throw new Error((parsed && (parsed.error || parsed.message)) || `Server returned ${res.status}`);
        }
        const data = await res.json();

        // Accept both { clubs: [...], alumni: [...] } and combined array fallbacks
        if (Array.isArray(data)) {
          // data is array of mixed objects with ownerType
          const c = [];
          const a = [];
          data.forEach((it) => {
            const t = (it.ownerType || it.type || "").toUpperCase();
            if (t === "CLUB") c.push(it); else if (t === "ALUMNI" || t === "ALUM") a.push(it);
            else {
              // fallback heuristics
              if (it.company || it.batch) a.push(it); else c.push(it);
            }
          });
          setClubs(c);
          setAlumni(a);
        } else {
          setClubs(Array.isArray(data.clubs) ? data.clubs : []);
          setAlumni(Array.isArray(data.alumni) ? data.alumni : []);
        }
      } catch (err) {
        console.error("load followed error", err);
        setError(err.message || "Failed to load followed list");
      } finally {
        setLoading(false);
      }
    }

    load();
    // run only once
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  return (
    <div style={{ padding: 20, maxWidth: 1000, margin: "0 auto" }}>
      <h1 style={{ marginBottom: 12, fontSize: "24px", color: "white" }}>Following</h1>

      {loading && <div style={{ color: "#9aa4b2" }}>Loading your followed profiles...</div>}
      {error && <div style={{ color: "salmon" }}>{error}</div>}

      {!loading && !error && (
        <>
          <section style={{ marginTop: 16 }}>
            <h2 style={{ color: "white", fontSize: 18, marginBottom: 10 }}>Clubs</h2>
            {clubs.length === 0 ? (
              <div style={{ color: "#98a0ad" }}>No followed clubs.</div>
            ) : (
              <div style={{ display: "grid", gap: 12 }}>
                {clubs.map((c) => {
                  const appId = c.id || c._id || "";
                  return (
                    <div key={appId} style={{ background: "#172033", color: "#e6eef6", padding: 12, borderRadius: 10, display: "flex", gap: 12, alignItems: "center" }}>
                      <div style={{ width: 48, height: 48, borderRadius: "50%", background: "#273547", display: "flex", alignItems: "center", justifyContent: "center", color: "#cfe1ff", fontWeight: 700 }}>
                        {(c.name && c.name[0]) || "C"}
                      </div>
                      <div style={{ flex: 1 }}>
                        <div style={{ fontWeight: 700 }}>{c.name}</div>
                        <div style={{ color: "#9aa4b2", marginTop: 6 }}>{c.description && c.description.substring(0, 120)}</div>
                        <div style={{ marginTop: 6, fontSize: 12, color: "#7f8b9a" }}>{appId}</div>
                      </div>
                      <div>
                        <Link to={`/clubs/${encodeURIComponent(appId)}`} style={{ padding: "8px 10px", background: "#2b6cb0", color: "#fff", borderRadius: 6, textDecoration: "none" }}>View</Link>
                      </div>
                    </div>
                  );
                })}
              </div>
            )}
          </section>

          <section style={{ marginTop: 24 }}>
            <h2 style={{ fontSize: 18, marginBottom: 10 }}>Alumni</h2>
            {alumni.length === 0 ? (
              <div style={{ color: "#98a0ad" }}>No followed alumni.</div>
            ) : (
              <div style={{ display: "grid", gap: 12 }}>
                {alumni.map((a) => {
                  const appId = a.id || a._id || "";
                  return (
                    <div key={appId} style={{ background: "#172033", color: "#e6eef6", padding: 12, borderRadius: 10, display: "flex", gap: 12, alignItems: "center" }}>
                      <div style={{ width: 48, height: 48, borderRadius: "50%", background: "#273547", display: "flex", alignItems: "center", justifyContent: "center", color: "#cfe1ff", fontWeight: 700 }}>
                        {(a.name && a.name[0]) || "A"}
                      </div>
                      <div style={{ flex: 1 }}>
                        <div style={{ fontWeight: 700 }}>{a.name}</div>
                        <div style={{ color: "#9aa4b2", marginTop: 6 }}>{a.company ? `${a.batch ? `${a.batch} · ` : ""}${a.company}` : (a.bio && a.bio.substring(0, 120))}</div>
                        <div style={{ marginTop: 6, fontSize: 12, color: "#7f8b9a" }}>{appId}</div>
                      </div>
                      <div>
                        <Link to={`/alumni/${encodeURIComponent(appId)}`} style={{ padding: "8px 10px", background: "#2b6cb0", color: "#fff", borderRadius: 6, textDecoration: "none" }}>View</Link>
                      </div>
                    </div>
                  );
                })}
              </div>
            )}
          </section>
        </>
      )}
    </div>
  );
}