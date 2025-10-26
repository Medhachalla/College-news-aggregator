// src/components/NavBar.jsx
import React from "react";
import { Link } from "react-router-dom";

export default function NavBar(){
  return (
    <nav className="bg-blue-900 text-white p-4">
      <div className="container mx-auto flex items-center space-x-6">
        <div className="text-xl font-bold"><Link to="/">CBIT Tribune</Link></div>
        <div className="flex gap-4">
          <Link to="/">Home</Link>
          <Link to="/clubs">Clubs</Link>
          <Link to="/alumni">Alumni</Link>
          <Link to="/login">Login</Link>
        </div>
      </div>
    </nav>
  );
}
