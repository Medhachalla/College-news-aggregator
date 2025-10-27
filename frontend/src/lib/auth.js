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
// 🟠 Utility: can this user create a post?
export function canCreatePost() {
  return hasRole("ADMIN") || hasRole("CONTRIBUTOR");
}
export function updateFollowState(ownerType, ownerId, isFollowing) {
  const u = getUser();
  if (!u) return;

  // If the user object doesn’t have a follow list, create it
  if (!u.following) u.following = { CLUB: [], ALUMNI: [] };

  // Normalize structure
  if (!u.following[ownerType]) u.following[ownerType] = [];

  if (isFollowing) {
    // add if not already followed
    if (!u.following[ownerType].includes(ownerId)) {
      u.following[ownerType].push(ownerId);
    }
  } else {
    // remove if unfollowing
    u.following[ownerType] = u.following[ownerType].filter((id) => id !== ownerId);
  }

  saveUser(u);
}

// 🟢 Check if the logged-in user follows a specific entity
export function isFollowing(ownerType, ownerId) {
  const u = getUser();
  if (!u || !u.following) return false;
  return (u.following[ownerType] || []).includes(ownerId);
}