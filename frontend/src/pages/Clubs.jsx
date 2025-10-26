// src/pages/Clubs.jsx
import React, { useEffect, useState } from "react";
import { Link } from "react-router-dom";

export default function Clubs(){
  const [clubs, setClubs] = useState([]);
  useEffect(() => {
    fetch("/api/clubs")
      .then(r => r.json())
      .then(setClubs)
      .catch(e => console.error("failed to load clubs", e));
  }, []);

  return (
    <div>
      <h1 className="text-2xl mb-4">Clubs</h1>
      <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
        {clubs.map(c => (
          <div key={c._id || c.id} className="bg-gray-800 p-4 rounded shadow">
            <h2 className="font-bold">{c.name}</h2>
            <p className="text-sm text-gray-300">{c.description}</p>
            <Link className="text-blue-400 mt-2 inline-block" to={`/clubs/${c._id || c.id}`}>View profile</Link>
          </div>
        ))}
      </div>
    </div>
  );
}
