export function saveUser(user) {
  localStorage.setItem("user", JSON.stringify(user));
}
export function getUser() {
  try { return JSON.parse(localStorage.getItem("user") || "null"); } catch(e){ return null; }
}
export function hasRole(role) {
  const u = getUser();
  if (!u || !u.roles) return false;
  return u.roles.includes(role);
}
export function logout() {
  localStorage.removeItem("user");
}