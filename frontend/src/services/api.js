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
    if (response.status === 404 || response.status === 405) err.isNetwork = true;
    throw err;
  }
  return data;
}

const post = (path, body) =>
  apiFetch(path, { method: "POST", body: JSON.stringify(body) });
const put = (path, body) =>
  apiFetch(path, { method: "PUT", body: JSON.stringify(body) });
const patch = (path, body) =>
  apiFetch(path, { method: "PATCH", body: JSON.stringify(body) });
const del = (path) => apiFetch(path, { method: "DELETE" });

export const api = {
  health: () => apiFetch("/api/health"),

  // Auth
  register: (payload) => post("/api/auth/register", payload),
  verifyOtp: (email, otp) => post("/api/auth/verify-otp", { email, otp }),
  resendOtp: (email) => post("/api/auth/resend-otp", { email }),
  login: (email, password) => post("/api/auth/login", { email, password }),
  forgotPassword: (email) => post("/api/auth/forgot-password", { email }),
  resetPassword: (email, otp, newPassword) =>
    post("/api/auth/reset-password", { email, otp, newPassword }),

  // Dashboard
  dashboard: () => apiFetch("/api/dashboard"),

  // Jobs
  jobs: () => apiFetch("/api/jobs"),
  createJob: (payload) => post("/api/jobs", payload),
  updateJob: (id, payload) => put(`/api/jobs/${id}`, payload),
  deleteJob: (id) => del(`/api/jobs/${id}`),

  // Candidates
  candidates: () => apiFetch("/api/candidates"),
  createCandidate: (payload) => post("/api/candidates", payload),
  updateCandidate: (id, payload) => put(`/api/candidates/${id}`, payload),
  updateCandidateStatus: (id, status) =>
    patch(`/api/candidates/${id}/status`, { status }),
  deleteCandidate: (id) => del(`/api/candidates/${id}`),
  parseResume: (file) => {
    const formData = new FormData();
    formData.append("file", file);
    return apiUpload("/api/candidates/parse-resume", formData);
  },

  // Interviews
  interviews: () => apiFetch("/api/interviews"),
  createInterview: (payload) => post("/api/interviews", payload),
  updateInterview: (id, payload) => put(`/api/interviews/${id}`, payload),
  deleteInterview: (id) => del(`/api/interviews/${id}`),

  // AI (Spring AI + OpenAI on the server)
  aiStatus: () => apiFetch("/api/ai/status"),
  aiResumeSummary: (resumeText) => post("/api/ai/resume-summary", { resumeText }),
  aiJobDescription: (role, skills) =>
    post("/api/ai/job-description", { role, skills }),
  aiInterviewQuestions: (role, skills) =>
    post("/api/ai/interview-questions", { role, skills }),
  aiChat: (message) => post("/api/ai/chat", { message }),

  // Users
  users: () => apiFetch("/api/users"),
  updateUserRole: (id, role) => patch(`/api/users/${id}/role`, { role }),
  deleteUser: (id) => del(`/api/users/${id}`),
};
