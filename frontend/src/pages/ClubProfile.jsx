import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import API from "../services/api";

export default function ClubProfile() {
  const { id } = useParams();
  const [club, setClub] = useState(null);

  useEffect(() => {
    if (!id) return;
    API.get(`/clubs/${id}`).then(r => setClub(r.data)).catch(()=>setClub(null));
  }, [id]);

  if (!club) return <div className="max-w-4xl mx-auto py-6">Club not found or backend unreachable.</div>;

  return (
    <div className="max-w-4xl mx-auto py-6">
      <h2 className="text-2xl font-semibold mb-2">{club.name}</h2>
      <p className="text-gray-700 mb-4">{club.description}</p>
      <div className="text-sm text-gray-500">Core members: {club.coreMembers?.join(", ") || "None listed"}</div>
    </div>
  );
}
