// REST API client for the Spring Boot backend.
// The JWT from login is stored in localStorage and sent as
// "Authorization: Bearer <token>" on every request.
const TOKEN_KEY = "hiretrack_token";
const USER_KEY = "hiretrack_user";

export function saveSession(token, user) {
  localStorage.setItem(TOKEN_KEY, token);
  localStorage.setItem(USER_KEY, JSON.stringify(user));
}

export function loadSession() {
  try {
    const token = localStorage.getItem(TOKEN_KEY);
    const user = JSON.parse(localStorage.getItem(USER_KEY));
    return token && user ? { token, user } : null;
  } catch {
    return null;
  }
}

export function clearSession() {
  localStorage.removeItem(TOKEN_KEY);
  localStorage.removeItem(USER_KEY);
}

export async function apiFetch(path, options = {}) {
  const token = localStorage.getItem(TOKEN_KEY);
  let response;
  try {
    response = await fetch((import.meta.env.VITE_API_BASE || "") + path, {
      headers: {
        "Content-Type": "application/json",
        ...(token ? { Authorization: `Bearer ${token}` } : {}),
      },
      ...options,
    });
  } catch {
    const err = new Error(
      "Cannot reach the backend. Is the Spring Boot server running on port 8080?"
    );
    err.isNetwork = true;
    throw err;
  }
  const data = await response.json().catch(() => null);
  if (!response.ok) {
    const err = new Error(data?.message || `Request failed (${response.status})`);
    err.status = response.status;
    if (response.status === 404 || response.status === 405) err.isNetwork = true;
    throw err;
  }
  return data;
}

// File uploads: let the browser set the multipart boundary, so no
// Content-Type header here.
export async function apiUpload(path, formData) {
  const token = localStorage.getItem(TOKEN_KEY);
  let response;
  try {
    response = await fetch((import.meta.env.VITE_API_BASE || "") + path, {
      method: "POST",
      headers: token ? { Authorization: `Bearer ${token}` } : {},
      body: formData,
    });
  } catch {
    const err = new Error(
      "Cannot reach the backend. Is the Spring Boot server running on port 8080?"
    );
    err.isNetwork = true;
    throw err;
  }
  const data = await response.json().catch(() => null);
  if (!response.ok) {
    const err = new Error(data?.message || `Request failed (${response.status})`);
    err.status = response.status;
    throw err;
  }
  return data;
}
