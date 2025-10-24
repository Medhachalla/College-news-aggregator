import React from "react";
import { Link } from "react-router-dom";

const Navbar = () => {
  return (
    <nav className="bg-gray-900 text-white shadow-md">
      <div className="max-w-7xl mx-auto px-6 py-4 flex justify-between items-center">
        <h1 className="text-2xl font-bold tracking-wide">CBIT Tribune</h1>
        <ul className="flex space-x-6 text-lg">
          <li>
            <Link to="/" className="hover:text-blue-400 transition">
              Home
            </Link>
          </li>
          <li>
            <Link to="/clubs" className="hover:text-blue-400 transition">
              Clubs
            </Link>
          </li>
          <li>
            <Link to="/alumni" className="hover:text-blue-400 transition">
              Alumni
            </Link>
          </li>
          <li>
            <Link to="/login" className="hover:text-blue-400 transition">
              Login
            </Link>
          </li>
        </ul>
      </div>
    </nav>
  );
};

export default Navbar;
