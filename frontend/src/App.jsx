// src/App.jsx (or your top-level layout file)
import React from "react";
import { Routes, Route } from "react-router-dom";
import NavBar from "./components/NavBar";
import Home from "./pages/Home";
import Clubs from "./pages/Clubs";
import ClubProfile from "./pages/ClubProfile";
import Alumni from "./pages/Alumni";
import AlumniProfile from "./pages/AlumniProfile";
import Login from "./pages/Login";
import PostDetail from "./pages/PostDetail";
import Register from "./pages/Register";  
import CreatePost from "./pages/CreatePost";
import Following from "./pages/Following";
import FollowButton from "./components/FollowButton";
 


export default function App() {
  return (
    // full-width background
    <div className="min-h-screen bg-slate-900 flex flex-col">
      <NavBar />

      {/* Layout: sidebar (optional) + main content */}
      <div className="flex flex-1">
        {/* If you have a left sidebar, keep it here with fixed width.
              If not, remove this block or set it to hidden on small screens. */}
        <aside className="hidden md:block w-20 lg:w-56 bg-slate-800">
          {/* optional small sidebar icons or nav */}
        </aside>

        {/* Main content takes remaining width and is scrollable */}
        <main className="flex-1 overflow-auto">
          {/* Use an inner padding container; adjust max-w to taste.
                For full-bleed feed use w-full; to cap width use max-w-6xl mx-auto */}
          <div className="w-full md:max-w-6xl lg:max-w-7xl mx-auto p-6">
            <Routes>
              <Route path="/" element={<Home />} />
              <Route path="/login" element={<Login />} />
              <Route path="/clubs" element={<Clubs />} />
              <Route path="/clubs/:ownerId" element={<ClubProfile />} />
              <Route path="/alumni" element={<Alumni />} />
              <Route path="/alumni/:ownerId" element={<AlumniProfile />} />
              <Route path="/post/:postId" element={<PostDetail />} />
              <Route path="/register" element={<Register />} />
              <Route path="/create-post" element={<CreatePost />} />
              <Route path="/following" element={<Following />} />"
              <Route path="/follow" element={<FollowButton />} />
              
              {/* other routes */}
            </Routes>
          </div>
        </main>
      </div>
    </div>
  );
}