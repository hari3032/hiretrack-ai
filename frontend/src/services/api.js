const TOKEN_KEY = "hiretrack_token";
const USER_KEY = "hiretrack_user";
export function saveSession(token, user) { localStorage.setItem(TOKEN_KEY, token); localStorage.setItem(USER_KEY, JSON.stringify(user)); }
export function loadSession() { try { const token = localStorage.getItem(TOKEN_KEY); const user = JSON.parse(localStorage.getItem(USER_KEY) || "null"); return token && user ? { token, user } : null; } catch { return null; } }
export function clearSession() { localStorage.removeItem(TOKEN_KEY); localStorage.removeItem(USER_KEY); }
export async function apiFetch(path, options = {}) {
  const token = localStorage.getItem(TOKEN_KEY);
  const response = await fetch((import.meta.env.VITE_API_BASE || "") + path, { headers: { "Content-Type": "application/json", ...(token ? { Authorization: `Bearer ${token}` } : {}), ...(options.headers || {}) }, ...options });
  if (!response.ok) { let message = `Request failed (${response.status})`; try { const body = await response.json(); if (body.message) message = body.message; } catch {} throw new Error(message); }
  if (response.status === 204) return null;
  return response.json();
}
export const api = {
  login: (email, password) => apiFetch("/api/auth/login", { method: "POST", body: JSON.stringify({ email, password }) }),
  register: (payload) => apiFetch("/api/auth/register", { method: "POST", body: JSON.stringify(payload) }),
  jobs: (params = "") => apiFetch(`/api/jobs?size=50${params}`),
  createJob: (payload) => apiFetch("/api/jobs", { method: "POST", body: JSON.stringify(payload) }),
  deleteJob: (id) => apiFetch(`/api/jobs/${id}`, { method: "DELETE" }),
  pipeline: () => apiFetch("/api/applications/pipeline"),
  createApplication: (payload) => apiFetch("/api/applications", { method: "POST", body: JSON.stringify(payload) }),
  updateStage: (id, stage) => apiFetch(`/api/applications/${id}/stage`, { method: "PATCH", body: JSON.stringify({ stage }) }),
  walkins: () => apiFetch("/api/walkins/upcoming"),
  createWalkin: (payload) => apiFetch("/api/walkins", { method: "POST", body: JSON.stringify(payload) }),
  dashboard: () => apiFetch("/api/dashboard"),
  reports: () => apiFetch("/api/reports"),
  skillMatch: (candidateSkills, jobSkills) => apiFetch("/api/skill-match", { method: "POST", body: JSON.stringify({ candidateSkills, jobSkills }) }),
  chat: (message, context) => apiFetch("/api/ai/chat", { method: "POST", body: JSON.stringify({ message, context }) }),
  mockQuestions: (category) => apiFetch(`/api/mock-tests/questions?limit=10${category ? `&category=${encodeURIComponent(category)}` : ""}`),
  submitMock: (payload) => apiFetch("/api/mock-tests/submit", { method: "POST", body: JSON.stringify(payload) }),
  search: (q) => apiFetch(`/api/search?q=${encodeURIComponent(q)}`)
};
