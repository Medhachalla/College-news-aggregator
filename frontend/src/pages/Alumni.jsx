import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";

export default function Alumni() {
  const [list, setList] = useState([]);
  const [loading, setLoading] = useState(true);
  useEffect(() => {
    setLoading(true);
    fetch("/api/alumni")
      .then(r => r.ok ? r.json() : Promise.reject(r))
      .then(data => setList(data || []))
      .catch(err => { console.error("alumni fetch failed", err); setList([]); })
      .finally(()=>setLoading(false));
  }, []);
  if (loading) return <div className="p-6">Loading alumni...</div>;
  if (!list.length) return <div className="p-6">No alumni found</div>;

  return (
    <div className="max-w-4xl mx-auto p-6">
      <h1 className="text-2xl font-semibold mb-4">Alumni</h1>
      <div className="grid grid-cols-1 gap-4">
        {list.map(a => {
          const id = a.id || a._id || a.email || a.name;
          return (
            <Link key={a._id || id} to={`/alumni/${encodeURIComponent(id)}`} className="block p-4 bg-white rounded shadow">
              <div className="flex justify-between items-center">
                <div>
                  <div className="font-semibold">{a.name || id}</div>
                  <div className="text-sm text-gray-500">{a.batch ? `Batch ${a.batch}` : a.company}</div>
                </div>
                <div className="text-sm text-blue-600">View</div>
              </div>
            </Link>
          );
        })}
      </div>
    </div>
  );
}