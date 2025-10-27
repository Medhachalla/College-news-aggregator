import React from "react";
import { Link, useNavigate } from "react-router-dom";

// Small helper to read and manage logged-in user
function getUser() {
  try {
    return JSON.parse(localStorage.getItem("user") || "null");
  } catch {
    return null;
  }
}

function hasRole(role) {
  const u = getUser();
  if (!u || !u.roles) return false;
  return u.roles.includes(role);
}

export default function NavBar() {
  const navigate = useNavigate();
  const user = getUser();

  function handleLogout() {
    localStorage.removeItem("user");
    navigate("/login");
  }

  return (
    <nav className="bg-white border-b shadow-sm px-6 py-3 flex items-center justify-between">
      {/* Left side */}
      <div className="flex items-center gap-6">
        <Link to="/" className="text-xl font-semibold text-gray-800">
          CBIT Tribune
        </Link>

        <div className="flex gap-10 text-sm font-medium text-gray-600">
          <Link to="/clubs" className="hover:text-blue-600">Clubs</Link>
          <Link to="/alumni" className="hover:text-blue-600">Alumni</Link>
          <Link to="/" className="hover:text-blue-600">Home</Link>
        </div>
      </div>

      {/* Right side */}
      <div className="flex items-center gap-4">
        {/* New Post (only visible for Contributor/Admin) */}
        {(hasRole("ADMIN") || hasRole("CONTRIBUTOR")) && (
          <Link
            to="/create-post"
            className="bg-blue-600 text-white px-3 py-1 rounded hover:bg-blue-700"
          >
            + New Post
          </Link>
        )}

        {/* Auth Links */}
        {!user ? (
          <>
            <Link to="/login" className="text-gray-700 hover:text-blue-600">
              Login
            </Link>
            <Link
              to="/register"
              className="bg-green-600 text-white px-3 py-1 rounded hover:bg-green-700"
            >
              Register
            </Link>
          </>
        ) : (
          <div className="flex items-center gap-3">
            <span className="text-sm text-gray-700">
              Hey {user.name || user.email}
            </span>
            <Link
  to="/following"
  className="text-sm bg-yellow-500 text-white px-3 py-1 rounded hover:bg-yellow-600"
>
  Following
</Link>

            <button
              onClick={handleLogout}
              className="text-sm bg-red-500 text-white px-3 py-1 rounded hover:bg-red-600"
            >
              Logout
            </button>
          </div>
        )}
      </div>
    </nav>
  );
}