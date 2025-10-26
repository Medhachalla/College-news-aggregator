// src/pages/Clubs.jsx
import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";

export default function Clubs() {
  const [clubs, setClubs] = useState([]);
  const [loading, setLoading] = useState(true);
  const [err, setErr] = useState(null);

  useEffect(() => {
    setLoading(true);
    fetch("/api/clubs")
      .then((r) => {
        if (!r.ok) throw new Error(`HTTP ${r.status}`);
        return r.json();
      })
      .then((data) => {
        setClubs(data || []);
        setErr(null);
      })
      .catch((e) => {
        console.error("failed to load clubs", e);
        setErr("Failed to load clubs.");
      })
      .finally(() => setLoading(false));
  }, []);

  return (
    <div className="max-w-6xl mx-auto p-4 md:p-6">
      <h1 className="text-3xl font-bold mb-6 text-gray-900 dark:text-white">Clubs</h1>

      {loading ? (
        <div className="text-gray-500">Loading clubs...</div>
      ) : err ? (
        <div className="text-red-500">{err}</div>
      ) : clubs.length === 0 ? (
        <div className="text-gray-500">No clubs found.</div>
      ) : (
        <div className="grid gap-4 grid-cols-1 sm:grid-cols-2 lg:grid-cols-3">
          {clubs.map((c) => (
            <article
              key={c.id || c._id}
              className="bg-white dark:bg-slate-800 rounded-lg shadow-sm overflow-hidden flex flex-col"
            >
              <div className="p-4 flex items-start gap-4">
                {/* logo / initials */}
                <div className="flex-shrink-0">
                  {c.logo ? (
                    <img
                      src={c.logo}
                      alt={c.name}
                      className="w-12 h-12 rounded-full object-cover border"
                    />
                  ) : (
                    <div className="w-12 h-12 rounded-full bg-slate-100 dark:bg-slate-700 flex items-center justify-center text-lg font-semibold text-slate-700 dark:text-slate-200 border">
                      {((c.name || "C").match(/\b\w/g) || ["C"]).slice(0,2).join("")}
                    </div>
                  )}
                </div>

                <div className="flex-1 min-w-0">
                  <h2 className="text-lg font-semibold text-slate-900 dark:text-white">
                    {c.name}
                  </h2>
                  <p className="text-sm text-slate-500 dark:text-slate-300 mt-1 line-clamp-3">
                    {c.description || c.about || "No description provided."}
                  </p>

                  <div className="mt-3 flex items-center justify-between">
                    <Link
                      to={`/clubs/${c.id || c._id}`}
                      className="text-sm text-blue-600 hover:underline"
                    >
                      View profile
                    </Link>

                    <span className="text-xs text-slate-400">
                      {c.category ? c.category : ""}
                    </span>
                  </div>
                </div>
              </div>

              {/* optional footer */}
              <div className="px-4 py-2 border-t bg-slate-50 dark:bg-slate-900 dark:border-slate-700">
                <div className="text-xs text-slate-500 dark:text-slate-300">
                  {c.recruitmentOpen ? "Recruiting" : "Not recruiting"}
                </div>
              </div>
            </article>
          ))}
        </div>
      )}
    </div>
  );
}