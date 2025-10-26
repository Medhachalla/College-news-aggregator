// src/App.jsx
import React from "react";
import { Routes, Route } from "react-router-dom";


import Register from "./pages/Register";
import Login from "./pages/Login";  // auth
import NavBar from "./components/NavBar";
import Home from "./pages/Home";
import Clubs from "./pages/Clubs";
import ClubProfile from "./pages/ClubProfile";   // detail
import Alumni from "./pages/Alumni";
import AlumniProfile from "./pages/AlumniProfile"; // detail

export default function App(){
  return (
    <div className="min-h-screen bg-gray-900 text-white">
      <NavBar />
      <div className="container mx-auto p-4">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />
          <Route path="/clubs" element={<Clubs />} />                     {/* list */}
          <Route path="/clubs/:ownerId" element={<ClubProfile />} />     {/* profile */}
          <Route path="/alumni" element={<Alumni />} />                  {/* list */}
          <Route path="/alumni/:ownerId" element={<AlumniProfile />} />  {/* profile */}
          {/* any other routes */}
        </Routes>
      </div>
    </div>
  );
}
