import React, { useEffect, useState } from "react";
import API from "../services/api";
import { Link } from "react-router-dom";

export default function Clubs() {
  const [clubs, setClubs] = useState([]);

  useEffect(() => {
    // try fetch, but ignore errors while backend not ready
    API.get("/clubs").then(r => setClubs(r.data)).catch(()=>{});
  }, []);

  return (
    <div className="max-w-4xl mx-auto py-6">
      <h2 className="text-2xl font-semibold mb-4">Clubs</h2>
      <ul className="space-y-3">
        {clubs.length === 0 ? (
          <li className="text-gray-500">No clubs (or backend not connected)</li>
        ) : clubs.map(c => (
          <li key={c.id} className="p-3 border rounded bg-white">
            <Link to={`/clubs/${c.id}`} className="font-medium text-blue-600">{c.name}</Link>
            <p className="text-sm text-gray-600">{c.description}</p>
          </li>
        ))}
      </ul>
    </div>
  );
}
