import React, { useEffect, useState } from "react";

const Alumni = () => {
  const [alumniList, setAlumniList] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/alumni")
      .then((res) => res.json())
      .then((data) => setAlumniList(data))
      .catch((err) => console.error("Error fetching alumni:", err));
  }, []);

  return (
    <div className="min-h-screen bg-gray-950 text-white">
      {/* Top Section */}
      <div className="max-w-7xl mx-auto px-6 py-10">
        <h2 className="text-3xl font-bold mb-6 border-b border-gray-700 pb-2">
          Alumni Network
        </h2>

        {/* Add Alumni Button */}
        <button className="bg-blue-600 hover:bg-blue-700 text-white font-medium px-4 py-2 rounded-md mb-8 transition">
          Add Alumni
        </button>

        {/* Alumni Grid */}
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-8">
          {alumniList.map((alumni) => (
            <div
              key={alumni.id}
              className="bg-gray-900 p-6 rounded-2xl shadow-md hover:shadow-lg hover:-translate-y-1 transition-transform duration-300 border border-gray-800"
            >
              <div className="flex flex-col h-full">
                <div>
                  <h3 className="text-xl font-semibold text-blue-400 mb-1">
                    {alumni.name}{" "}
                    <span className="text-gray-400 text-sm">
                      ({alumni.batch || "N/A"})
                    </span>
                  </h3>
                  <p className="text-gray-300 mb-2">
                    {alumni.company}{" "}
                    {alumni.domains && `| ${alumni.domains.join(", ")}`}
                  </p>
                  <p className="text-gray-400 text-sm mb-4 leading-relaxed">
                    {alumni.bio}
                  </p>
                </div>

                <div className="mt-auto">
                  {alumni.contact && (
                    <a
                      href={`tel:${alumni.contact}`}
                      className="text-blue-400 hover:underline text-sm"
                    >
                      {alumni.contact}
                    </a>
                  )}
                </div>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};

export default Alumni;
