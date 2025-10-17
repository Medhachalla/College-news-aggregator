import { Link, useLocation } from "react-router-dom";

export default function NavBar() {
  const location = useLocation();

  const links = [
    { to: "/", label: "Home" },
    { to: "/clubs", label: "Clubs" },
    { to: "/alumni", label: "Alumni" },
    { to: "/login", label: "Login" }
  ];

  return (
    <nav className="bg-white shadow-md px-6 py-3">
      <div className="max-w-6xl mx-auto flex justify-between items-center">
        <h1 className="text-xl font-bold text-blue-600">
          CBIT Tribune
        </h1>
        <ul className="flex space-x-6">
          {links.map((link) => (
            <li key={link.to}>
              <Link
                to={link.to}
                className={`font-medium ${
                  location.pathname === link.to
                    ? "text-blue-600 border-b-2 border-blue-600"
                    : "text-gray-700 hover:text-blue-500"
                }`}
              >
                {link.label}
              </Link>
            </li>
          ))}
        </ul>
      </div>
    </nav>
  );
}
