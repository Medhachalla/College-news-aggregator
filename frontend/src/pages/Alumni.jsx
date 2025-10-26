// src/pages/Alumni.jsx
import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";

export default function Alumni() {
  const [alumni, setAlumni] = useState([]);
  const [loading, setLoading] = useState(true);
  const [err, setErr] = useState(null);

  useEffect(() => {
    setLoading(true);
    fetch("/api/alumni")
      .then((r) => {
        if (!r.ok) throw new Error(`HTTP ${r.status}`);
        return r.json();
      })
      .then((data) => {
        setAlumni(data || []);
        setErr(null);
      })
      .catch((e) => {
        console.error("failed to load alumni", e);
        setErr("Failed to load alumni.");
      })
      .finally(() => setLoading(false));
  }, []);

  return (
    <div className="max-w-6xl mx-auto p-4 md:p-6">
      <h1 className="text-3xl font-bold mb-6 text-gray-900 dark:text-white">Alumni Network</h1>

      {loading ? (
        <div className="text-gray-500">Loading alumni...</div>
      ) : err ? (
        <div className="text-red-500">{err}</div>
      ) : alumni.length === 0 ? (
        <div className="text-gray-500">No alumni found.</div>
      ) : (
        <div className="grid gap-4 grid-cols-1 sm:grid-cols-2 lg:grid-cols-3">
          {alumni.map((a) => (
            <article
              key={a.id || a._id}
              className="bg-white dark:bg-slate-800 rounded-lg shadow-sm overflow-hidden flex flex-col"
            >
              <div className="p-4 flex items-start gap-4">
                {/* avatar or initials */}
                <div className="flex-shrink-0">
                  {a.avatar ? (
                    <img
                      src={a.avatar}
                      alt={a.name}
                      className="w-12 h-12 rounded-full object-cover border"
                    />
                  ) : (
                    <div className="w-12 h-12 rounded-full bg-slate-100 dark:bg-slate-700 flex items-center justify-center text-lg font-semibold text-slate-700 dark:text-slate-200 border">
                      {((a.name || "A").match(/\b\w/g) || ["A"]).slice(0,2).join("")}
                    </div>
                  )}
                </div>

                <div className="flex-1 min-w-0">
                  <h2 className="text-lg font-semibold text-slate-900 dark:text-white">
                    {a.name}
                  </h2>
                  <p className="text-sm text-slate-500 dark:text-slate-300 mt-1">
                    {a.company ? `${a.batch ? `${a.batch} • ${a.company}` : a.company}` : a.batch ? `${a.batch} batch` : ""}
                  </p>
                  <p className="text-sm text-slate-500 dark:text-slate-300 mt-2 line-clamp-3">
                    {a.bio || a.description || "No bio provided."}
                  </p>

                  <div className="mt-3 flex items-center justify-between">
                    <Link
                      to={`/alumni/${a.id || a._id}`}
                      className="text-sm text-blue-600 hover:underline"
                    >
                      View profile
                    </Link>

                    <span className="text-xs text-slate-400">
                      {a.domains ? a.domains.join(", ") : ""}
                    </span>
                  </div>
                </div>
              </div>

              <div className="px-4 py-2 border-t bg-slate-50 dark:bg-slate-900 dark:border-slate-700">
                <div className="text-xs text-slate-500 dark:text-slate-300">
                  View posts & profile
                </div>
              </div>
            </article>
          ))}
        </div>
      )}
    </div>
  );
}