import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";

export default function Clubs() {
  const [clubs, setClubs] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    setLoading(true);
    fetch("/api/clubs")
      .then(r => r.ok ? r.json() : Promise.reject(r))
      .then(data => setClubs(data || []))
      .catch(err => { console.error("failed to fetch clubs", err); setClubs([]); })
      .finally(()=>setLoading(false));
  }, []);

  if (loading) return <div className="p-6">Loading clubs...</div>;
  if (!clubs.length) return <div className="p-6">No clubs found</div>;

  return (
    <div className="max-w-4xl mx-auto p-6">
      <h1 className="text-2xl font-semibold mb-4">Clubs</h1>
      <div className="grid grid-cols-1 gap-4">
        {clubs.map(club => {
          // prefer club.id (explicit public id), fallback to _id
          const id = club.id || club._id || club.name;
          return (
            <Link key={club._id || id} to={`/clubs/${encodeURIComponent(id)}`} className="block p-4 bg-white rounded shadow">
              <div className="flex justify-between items-center">
                <div>
                  <div className="font-semibold">{club.name || id}</div>
                  <div className="text-sm text-gray-500">{club.category || club.description?.slice?.(0,80)}</div>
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