import React, { useEffect, useState } from "react";
import API from "../services/api";

export default function Alumni() {
  const [alumni, setAlumni] = useState([]);
  const [formVisible, setFormVisible] = useState(false);
  const [newAlumni, setNewAlumni] = useState({
    name: "",
    batch: "",
    company: "",
    domains: "",
    bio: "",
    contact: ""
  });

  // Fetch alumni list
  useEffect(() => {
    API.get("/alumni")
      .then((res) => setAlumni(res.data))
      .catch(() => console.warn("Backend not reachable yet, showing demo data"));
  }, []);

  // Handle form submission
  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const res = await API.post("/alumni", newAlumni);
      if (res.data.ok) {
        alert("Alumni added!");
        setAlumni([...alumni, { ...newAlumni, id: res.data.id }]);
        setNewAlumni({
          name: "",
          batch: "",
          company: "",
          domains: "",
          bio: "",
          contact: ""
        });
        setFormVisible(false);
      }
    } catch (err) {
      console.error(err);
      alert("Failed to add alumni (check backend)");
    }
  };

  return (
    <div className="max-w-5xl mx-auto py-8 px-4">
      <div className="flex justify-between items-center mb-6">
        <h2 className="text-2xl font-semibold text-gray-800">Alumni Network</h2>
        <button
          className="bg-blue-600 text-white px-4 py-2 rounded-md"
          onClick={() => setFormVisible(!formVisible)}
        >
          {formVisible ? "Cancel" : "Add Alumni"}
        </button>
      </div>

      {formVisible && (
        <form
          onSubmit={handleSubmit}
          className="bg-white p-6 rounded-lg shadow mb-6 space-y-4"
        >
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <input
              className="border p-2 rounded"
              placeholder="Name"
              value={newAlumni.name}
              onChange={(e) =>
                setNewAlumni({ ...newAlumni, name: e.target.value })
              }
              required
            />
            <input
              className="border p-2 rounded"
              placeholder="Batch (e.g., 2020)"
              value={newAlumni.batch}
              onChange={(e) =>
                setNewAlumni({ ...newAlumni, batch: e.target.value })
              }
            />
            <input
              className="border p-2 rounded"
              placeholder="Company"
              value={newAlumni.company}
              onChange={(e) =>
                setNewAlumni({ ...newAlumni, company: e.target.value })
              }
            />
            <input
              className="border p-2 rounded"
              placeholder="Domains (comma-separated)"
              value={newAlumni.domains}
              onChange={(e) =>
                setNewAlumni({ ...newAlumni, domains: e.target.value })
              }
            />
          </div>
          <textarea
            className="border p-2 rounded w-full"
            rows="3"
            placeholder="Short Bio"
            value={newAlumni.bio}
            onChange={(e) =>
              setNewAlumni({ ...newAlumni, bio: e.target.value })
            }
          />
          <input
            className="border p-2 rounded w-full"
            placeholder="Contact info (LinkedIn / Email)"
            value={newAlumni.contact}
            onChange={(e) =>
              setNewAlumni({ ...newAlumni, contact: e.target.value })
            }
          />
          <button
            type="submit"
            className="bg-green-600 text-white px-4 py-2 rounded-md"
          >
            Save
          </button>
        </form>
      )}

      <div className="grid gap-4 md:grid-cols-2">
        {alumni.length === 0 ? (
          <p className="text-gray-500">
            No alumni profiles yet. Add one to test!
          </p>
        ) : (
          alumni.map((a) => (
            <div
              key={a.id || a._id}
              className="bg-white p-4 rounded-lg shadow hover:shadow-md transition"
            >
              <h3 className="text-lg font-semibold text-gray-800">
                {a.name}{" "}
                <span className="text-sm text-gray-500">
                  ({a.batch || "Unknown Batch"})
                </span>
              </h3>
              <p className="text-sm text-gray-600 mb-2">
                {a.company || "—"} | {a.domains || "—"}
              </p>
              <p className="text-gray-700 text-sm mb-3">{a.bio}</p>
              {a.contact && (
                <a
                  href={a.contact.startsWith("http") ? a.contact : `mailto:${a.contact}`}
                  target="_blank"
                  rel="noreferrer"
                  className="text-blue-600 text-sm hover:underline"
                >
                  {a.contact}
                </a>
              )}
            </div>
          ))
        )}
      </div>
    </div>
  );
}

