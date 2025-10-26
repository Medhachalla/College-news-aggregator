// src/pages/Alumni.jsx
import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";

export default function Alumni(){
  const [alumni, setAlumni] = useState([]);
  useEffect(() => {
    fetch("/api/alumni")
      .then(r => r.json())
      .then(setAlumni)
      .catch(e => console.error("failed to load alumni", e));
  }, []);

  return (
    <div>
      <h1 className="text-2xl mb-4">Alumni Network</h1>
      <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
        {alumni.map(a => (
          <div key={a._id || a.id} className="bg-gray-800 p-4 rounded shadow">
            <h2 className="font-bold">{a.name} {a.batch ? `(${a.batch})` : ""}</h2>
            <p className="text-sm text-gray-300">{a.company || a.domain}</p>
            <Link className="text-blue-400 mt-2 inline-block" to={`/alumni/${a._id || a.id}`}>View profile</Link>
          </div>
        ))}
      </div>
    </div>
  );
}
