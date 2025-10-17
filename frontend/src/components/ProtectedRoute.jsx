import { Navigate } from "react-router-dom";

export default function ProtectedRoute({ children }) {
  // Simple check: replace with real session check
  const isLoggedIn = !!localStorage.getItem("user");

  return isLoggedIn ? children : <Navigate to="/login" replace />;
}
