import { useEffect, useMemo, useRef, useState } from "react";
import { api, saveSession, loadSession, clearSession } from "./services/api.js";
import {
  DEMO_USERS, SEED_JOBS, SEED_APPLICATIONS, SEED_WALKINS,
  SEED_QUESTIONS, LOCATIONS, STAGES
} from "./services/seedData.js";
import { computeSkillMatch } from "./services/skillMatch.js";
import { careerAssistantAnswer } from "./services/aiFallback.js";

const NAV = [
  ["dashboard", "Dashboard"], ["jobs", "Jobs"], ["pipeline", "Pipeline"],
  ["skillmatch", "Skill Match"], ["assistant", "AI Assistant"],
  ["mocktests", "Mock Tests"], ["walkins", "Walk-ins"], ["reports", "Reports"]
];

const today = () => new Date().toISOString().slice(0, 10);
const stageLabel = (s) => s.charAt(0) + s.slice(1).toLowerCase();

export default function App() {
  const [session, setSession] = useState(() => loadSession());
  const [page, setPage] = useState("dashboard");
  const [demoMode, setDemoMode] = useState(false);
  const [jobs, setJobs] = useState(SEED_JOBS);
  const [applications, setApplications] = useState(SEED_APPLICATIONS);
  const [walkins, setWalkins] = useState(SEED_WALKINS);
  const [activity, setActivity] = useState([
    "Demo data loaded - login with a demo account to explore",
    "Application moved to TECHNICAL stage",
    "Walk-in drive added in Bangalore"
  ]);
  const [globalQuery, setGlobalQuery] = useState("");
  const user = session?.user;

  const log = (text) => setActivity((a) => [`${today()} - ${text}`, ...a].slice(0, 20));

  // Try to load live data from Spring Boot; stay in labelled demo mode if offline.
  useEffect(() => {
    if (!session || demoMode) return;
    (async () => {
      try {
        const [jobPage, pipeline, upcoming] = await Promise.all([
          api.jobs(), api.pipeline(), api.walkins()
        ]);
        if (jobPage?.content?.length) setJobs(jobPage.content);
        if (Array.isArray(pipeline) && pipeline.length) {
          setApplications(pipeline.map((a) => ({ ...a })));
        }
        if (Array.isArray(upcoming) && upcoming.length) setWalkins(upcoming);
      } catch {
        setDemoMode(true);
      }
    })();
  }, [session, demoMode]);

  if (!session) {
    return <LoginPage onLogin={(token, u, demo) => {
      saveSession(token, u); setSession({ token, user: u }); setDemoMode(demo);
    }} />;
  }

  const logout = () => { clearSession(); setSession(null); setDemoMode(false); };

  const searchResults = globalQuery.trim()
    ? [
        ...jobs.filter((j) => `${j.company} ${j.title} ${j.location} ${j.skillsRequired}`
          .toLowerCase().includes(globalQuery.toLowerCase()))
          .map((j) => ({ type: "Job", id: j.id, title: `${j.title} at ${j.company}`, sub: j.location, page: "jobs" })),
        ...walkins.filter((w) => `${w.company} ${w.role} ${w.city}`
          .toLowerCase().includes(globalQuery.toLowerCase()))
          .map((w) => ({ type: "Walk-in", id: w.id, title: `${w.role} at ${w.company}`, sub: `${w.city} ${w.driveDate}`, page: "walkins" }))
      ].slice(0, 8)
    : [];

  return (
    <div className="layout">
      <aside className="sidebar">
        <div className="brand">
          <div className="brand-mark">H</div>
          <div>
            <strong>HireTrack AI</strong>
            <span>Job Readiness Platform</span>
          </div>
        </div>
        <nav>
          {NAV.map(([key, label]) => (
            <button key={key} data-testid={`nav-${key}`}
              className={page === key ? "nav active" : "nav"}
              onClick={() => setPage(key)}>{label}</button>
          ))}
        </nav>
        <div className="user-card">
          <strong>{user.name}</strong>
          <span>{user.role} · {user.location || "India"}</span>
          <button className="ghost" data-testid="logout-button" onClick={logout}>Logout</button>
        </div>
      </aside>

      <main className="main">
        <header className="topbar">
          <div>
            <h1>{NAV.find(([k]) => k === page)[1]}</h1>
            <p>Java Full Stack + QA fresher job readiness, built for the Indian market.</p>
          </div>
          <div className="search-wrap">
            <input data-testid="global-search" placeholder="Global search jobs, walk-ins..."
              value={globalQuery} onChange={(e) => setGlobalQuery(e.target.value)} />
            {searchResults.length > 0 && (
              <div className="search-results">
                {searchResults.map((r) => (
                  <button key={`${r.type}-${r.id}`} onClick={() => { setPage(r.page); setGlobalQuery(""); }}>
                    <b>{r.type}</b> {r.title} <span>{r.sub}</span>
                  </button>
                ))}
              </div>
            )}
          </div>
        </header>

        {demoMode && (
          <div className="demo-banner" data-testid="demo-banner">
            Demo mode: Spring Boot backend is offline, so clearly-labelled seed data is shown.
            Start the backend and login again for live MySQL data.
          </div>
        )}

        {page === "dashboard" && (
          <Dashboard jobs={jobs} applications={applications} walkins={walkins}
            activity={activity} go={setPage} />
        )}
        {page === "jobs" && (
          <JobsPage jobs={jobs} setJobs={setJobs} user={user} demoMode={demoMode}
            applications={applications} setApplications={setApplications} log={log} />
        )}
        {page === "pipeline" && (
          <PipelinePage jobs={jobs} applications={applications}
            setApplications={setApplications} demoMode={demoMode} log={log} />
        )}
        {page === "skillmatch" && <SkillMatchPage user={user} jobs={jobs} demoMode={demoMode} />}
        {page === "assistant" && <AssistantPage user={user} demoMode={demoMode} />}
        {page === "mocktests" && <MockTestsPage demoMode={demoMode} log={log} />}
        {page === "walkins" && (
          <WalkinsPage walkins={walkins} setWalkins={setWalkins} demoMode={demoMode} log={log} />
        )}
        {page === "reports" && <ReportsPage jobs={jobs} applications={applications} />}
      </main>
    </div>
  );
}

function LoginPage({ onLogin }) {
  const [mode, setMode] = useState("login");
  const [form, setForm] = useState({ name: "", email: "candidate@hiretrack.demo", password: "Demo@123", role: "CANDIDATE", location: "Bangalore", skills: "" });
  const [error, setError] = useState("");
  const set = (k) => (e) => setForm({ ...form, [k]: e.target.value });

  async function submit(e) {
    e.preventDefault();
    setError("");
    try {
      const res = mode === "login"
        ? await api.login(form.email, form.password)
        : await api.register(form);
      onLogin(res.token, { name: res.name, email: res.email, role: res.role, location: res.location, skills: res.skills }, false);
    } catch (err) {
      // Offline demo fallback with seeded demo accounts.
      const demo = DEMO_USERS.find((u) => u.email === form.email && u.password === form.password);
      if (mode === "login" && demo) {
        onLogin("demo-token", { name: demo.name, email: demo.email, role: demo.role, location: demo.location, skills: demo.skills }, true);
      } else if (mode === "register") {
        onLogin("demo-token", { name: form.name || "New Candidate", email: form.email, role: form.role, location: form.location, skills: form.skills }, true);
      } else {
        setError(err.message || "Login failed. Try a demo account below.");
      }
    }
  }

  return (
    <div className="login-wrap">
      <section className="login-hero">
        <div className="brand-mark big">H</div>
        <h1>HireTrack AI</h1>
        <p>AI-Powered Job Readiness &amp; Application Tracker for Freshers</p>
        <ul>
          <li>Track applications from Saved to Offer</li>
          <li>Resume skill-match score for every job</li>
          <li>AI career assistant + mock tests</li>
          <li>Walk-in drive tracker for Indian cities</li>
        </ul>
        <p className="stack-line">Core Java · Spring Boot · Spring AI · Hibernate · MySQL · React.js · Selenium · TestNG · REST Assured</p>
      </section>
      <form className="login-card" onSubmit={submit}>
        <h2>{mode === "login" ? "Welcome back" : "Create account"}</h2>
        {mode === "register" && (
          <>
            <label>Full name<input data-testid="register-name" value={form.name} onChange={set("name")} required /></label>
            <label>Role
              <select data-testid="register-role" value={form.role} onChange={set("role")}>
                <option value="CANDIDATE">Candidate</option>
                <option value="RECRUITER">Recruiter</option>
                <option value="ADMIN">Admin</option>
              </select>
            </label>
            <label>Location<input value={form.location} onChange={set("location")} /></label>
            <label>Skills (comma separated)<input value={form.skills} onChange={set("skills")} placeholder="Core Java, Spring Boot, Selenium" /></label>
          </>
        )}
        <label>Email<input data-testid="login-email" type="email" value={form.email} onChange={set("email")} required /></label>
        <label>Password<input data-testid="login-password" type="password" value={form.password} onChange={set("password")} required /></label>
        {error && <p className="error">{error}</p>}
        <button className="primary" data-testid="login-button" type="submit">
          {mode === "login" ? "Login" : "Register"}
        </button>
        <button type="button" className="ghost" onClick={() => setMode(mode === "login" ? "register" : "login")}>
          {mode === "login" ? "New here? Create an account" : "Already registered? Login"}
        </button>
        <div className="demo-accounts">
          <strong>Demo accounts</strong>
          {DEMO_USERS.map((u) => (
            <button type="button" key={u.email} className="chip"
              onClick={() => { setMode("login"); setForm({ ...form, email: u.email, password: u.password }); }}>
              {u.role}: {u.email}
            </button>
          ))}
          <span>Password for all demo accounts: Demo@123</span>
        </div>
      </form>
    </div>
  );
}

function Bar({ label, value, max, suffix = "" }) {
  const pct = max > 0 ? Math.round((value * 100) / max) : 0;
  return (
    <div className="bar-row">
      <span>{label}</span>
      <div className="bar-track"><div className="bar-fill" style={{ width: `${pct}%` }} /></div>
      <b>{value}{suffix}</b>
    </div>
  );
}

function Dashboard({ jobs, applications, walkins, activity, go }) {
  const byStage = useMemo(() => {
    const map = Object.fromEntries(STAGES.map((s) => [s, 0]));
    applications.forEach((a) => { map[a.stage] = (map[a.stage] || 0) + 1; });
    return map;
  }, [applications]);
  const applied = applications.filter((a) => a.stage !== "SAVED").length;
  const interviews = applications.filter((a) => ["TECHNICAL", "HR", "OFFER"].includes(a.stage)).length;
  const conversion = applied ? Math.round((interviews * 1000) / applied) / 10 : 0;
  const avgMatch = applications.length
    ? Math.round(applications.reduce((s, a) => s + (a.matchScore || 0), 0) / applications.length) : 0;
  const upcoming = walkins.filter((w) => w.driveDate >= today())
    .sort((a, b) => a.driveDate.localeCompare(b.driveDate)).slice(0, 4);
  const weekly = useMemo(() => {
    const days = [];
    for (let i = 6; i >= 0; i--) {
      const d = new Date(); d.setDate(d.getDate() - i);
      const iso = d.toISOString().slice(0, 10);
      days.push({ label: d.toLocaleDateString("en-IN", { weekday: "short" }),
                  count: applications.filter((a) => a.appliedDate === iso).length });
    }
    return days;
  }, [applications]);
  const maxStage = Math.max(1, ...Object.values(byStage));
  const maxWeek = Math.max(1, ...weekly.map((d) => d.count));

  return (
    <div data-testid="dashboard-page">
      <section className="cards">
        <div className="card stat"><span>Total applications</span><strong>{applications.length}</strong></div>
        <div className="card stat"><span>Interview conversion</span><strong>{conversion}%</strong></div>
        <div className="card stat"><span>Average skill match</span><strong>{avgMatch}%</strong></div>
        <div className="card stat"><span>Upcoming walk-ins</span><strong>{upcoming.length}</strong></div>
        <div className="card stat"><span>Open jobs tracked</span><strong>{jobs.length}</strong></div>
      </section>
      <section className="grid-2">
        <div className="card">
          <h3>Applications by stage</h3>
          {STAGES.map((s) => <Bar key={s} label={stageLabel(s)} value={byStage[s]} max={maxStage} />)}
          <button className="ghost" onClick={() => go("pipeline")}>Open pipeline</button>
        </div>
        <div className="card">
          <h3>Weekly application trend</h3>
          <div className="trend">
            {weekly.map((d) => (
              <div key={d.label} className="trend-col">
                <div className="trend-bar" style={{ height: `${20 + (d.count * 70) / maxWeek}px` }} />
                <span>{d.label}</span><b>{d.count}</b>
              </div>
            ))}
          </div>
          <h3>Upcoming walk-ins / interviews</h3>
          {upcoming.map((w) => (
            <p key={w.id} className="list-line"><b>{w.company}</b> · {w.role} · {w.city} · {w.driveDate} {w.reportingTime}</p>
          ))}
          {upcoming.length === 0 && <p>No upcoming walk-ins tracked.</p>}
        </div>
      </section>
      <section className="card">
        <h3>Recent activity</h3>
        {activity.slice(0, 8).map((a, i) => <p key={i} className="list-line">{a}</p>)}
      </section>
    </div>
  );
}

function JobsPage({ jobs, setJobs, user, demoMode, applications, setApplications, log }) {
  const [query, setQuery] = useState("");
  const [location, setLocation] = useState("");
  const [sort, setSort] = useState("deadline");
  const [page, setPage] = useState(0);
  const [showForm, setShowForm] = useState(false);
  const [form, setForm] = useState({ company: "", title: "", location: "Bangalore", experience: "0-1 years",
    salaryMinLpa: 3, salaryMaxLpa: 5, skillsRequired: "", deadline: today(), sourceLink: "", description: "" });
  const pageSize = 6;
  const set = (k) => (e) => setForm({ ...form, [k]: e.target.value });

  const filtered = jobs
    .filter((j) => !location || j.location === location)
    .filter((j) => `${j.company} ${j.title} ${j.skillsRequired}`.toLowerCase().includes(query.toLowerCase()))
    .sort((a, b) => sort === "salary"
      ? (b.salaryMaxLpa || 0) - (a.salaryMaxLpa || 0)
      : String(a.deadline).localeCompare(String(b.deadline)));
  const pageJobs = filtered.slice(page * pageSize, page * pageSize + pageSize);
  const canDelete = user.role === "RECRUITER" || user.role === "ADMIN";

  async function addJob(e) {
    e.preventDefault();
    const payload = { ...form, salaryMinLpa: Number(form.salaryMinLpa), salaryMaxLpa: Number(form.salaryMaxLpa) };
    try {
      if (!demoMode) {
        const created = await api.createJob(payload);
        setJobs([created, ...jobs]);
      } else {
        setJobs([{ ...payload, id: Date.now() }, ...jobs]);
      }
      log(`Job added: ${payload.title} at ${payload.company}`);
      setShowForm(false);
    } catch (err) { alert(err.message); }
  }

  async function removeJob(id) {
    try {
      if (!demoMode) await api.deleteJob(id);
      setJobs(jobs.filter((j) => j.id !== id));
      log("Job deleted");
    } catch (err) { alert(err.message); }
  }

  function track(job, stage) {
    if (applications.some((a) => a.jobId === job.id)) { alert("Already in your pipeline."); return; }
    const match = computeSkillMatch(user.skills || "", job.skillsRequired || "");
    const app = { id: Date.now(), jobId: job.id, stage,
      appliedDate: stage === "APPLIED" ? today() : "", followUpDate: "", notes: "", matchScore: match.matchPercent };
    setApplications([app, ...applications]);
    if (!demoMode) api.createApplication({ jobId: job.id, stage, appliedDate: app.appliedDate || null,
      followUpDate: null, notes: "", matchScore: match.matchPercent }).catch(() => {});
    log(`Application ${stage.toLowerCase()}: ${job.title} at ${job.company} (${match.matchPercent}% match)`);
  }

  return (
    <div data-testid="jobs-page">
      <section className="card toolbar">
        <input data-testid="search-input" placeholder="Search company, role or skill..."
          value={query} onChange={(e) => { setQuery(e.target.value); setPage(0); }} />
        <select data-testid="location-filter" value={location} onChange={(e) => { setLocation(e.target.value); setPage(0); }}>
          <option value="">All locations</option>
          {LOCATIONS.map((l) => <option key={l} value={l}>{l}</option>)}
        </select>
        <select value={sort} onChange={(e) => setSort(e.target.value)}>
          <option value="deadline">Sort: deadline</option>
          <option value="salary">Sort: salary</option>
        </select>
        <button className="primary" data-testid="add-job-button" onClick={() => setShowForm(!showForm)}>Add Job</button>
      </section>

      {showForm && (
        <form className="card form-grid" onSubmit={addJob}>
          <label>Company<input data-testid="job-company" value={form.company} onChange={set("company")} required /></label>
          <label>Role / Title<input data-testid="job-title" value={form.title} onChange={set("title")} required /></label>
          <label>Location
            <select data-testid="job-location" value={form.location} onChange={set("location")}>
              {LOCATIONS.map((l) => <option key={l} value={l}>{l}</option>)}
            </select>
          </label>
          <label>Experience<input value={form.experience} onChange={set("experience")} /></label>
          <label>Salary min (LPA)<input type="number" step="0.1" value={form.salaryMinLpa} onChange={set("salaryMinLpa")} /></label>
          <label>Salary max (LPA)<input type="number" step="0.1" value={form.salaryMaxLpa} onChange={set("salaryMaxLpa")} /></label>
          <label>Skills required<input data-testid="job-skills" value={form.skillsRequired} onChange={set("skillsRequired")} placeholder="Core Java, Spring Boot, MySQL" /></label>
          <label>Deadline<input type="date" value={form.deadline} onChange={set("deadline")} /></label>
          <label>Source link<input value={form.sourceLink} onChange={set("sourceLink")} /></label>
          <label>Description<input value={form.description} onChange={set("description")} /></label>
          <button className="primary" data-testid="save-job" type="submit">Save Job</button>
        </form>
      )}

      <section className="grid-2">
        {pageJobs.map((job) => {
          const match = computeSkillMatch(user.skills || "", job.skillsRequired || "");
          return (
            <article className="card job-card" key={job.id} data-testid="job-card">
              <div className="job-head">
                <div><h3>{job.title}</h3><span>{job.company} · {job.location}</span></div>
                <span className="match-badge">{match.matchPercent}% match</span>
              </div>
              <p>{job.description}</p>
              <p className="muted">{job.experience} · ₹{job.salaryMinLpa}-{job.salaryMaxLpa} LPA · Apply by {job.deadline}</p>
              <div className="chips">
                {String(job.skillsRequired || "").split(",").map((s) => <span className="chip" key={s}>{s.trim()}</span>)}
              </div>
              <div className="actions">
                <button className="ghost" onClick={() => track(job, "SAVED")}>Save</button>
                <button className="primary" data-testid={`apply-job-${job.id}`} onClick={() => track(job, "APPLIED")}>Mark Applied</button>
                {job.sourceLink && <a className="ghost link" href={job.sourceLink} target="_blank" rel="noreferrer">Source</a>}
                {canDelete && <button className="danger" onClick={() => removeJob(job.id)}>Delete</button>}
              </div>
            </article>
          );
        })}
        {pageJobs.length === 0 && <p className="card">No jobs match your search/filter.</p>}
      </section>

      <div className="pager">
        <button className="ghost" disabled={page === 0} onClick={() => setPage(page - 1)}>Previous</button>
        <span>Page {page + 1} of {Math.max(1, Math.ceil(filtered.length / pageSize))}</span>
        <button className="ghost" disabled={(page + 1) * pageSize >= filtered.length}
          onClick={() => setPage(page + 1)}>Next</button>
      </div>
    </div>
  );
}

function PipelinePage({ jobs, applications, setApplications, demoMode, log }) {
  const jobById = Object.fromEntries(jobs.map((j) => [j.id, j]));
  const flow = ["SAVED", "APPLIED", "SCREENING", "TECHNICAL", "HR", "OFFER"];

  function move(app, stage) {
    setApplications(applications.map((a) => a.id === app.id
      ? { ...a, stage, appliedDate: a.appliedDate || (stage !== "SAVED" ? today() : "") } : a));
    if (!demoMode) api.updateStage(app.id, stage).catch(() => {});
    log(`Application moved to ${stage}: ${jobById[app.jobId]?.company || "job"}`);
  }

  function remove(app) {
    setApplications(applications.filter((a) => a.id !== app.id));
    log("Application removed from pipeline");
  }

  return (
    <div className="kanban" data-testid="pipeline-board">
      {STAGES.map((stage) => (
        <section className="kanban-col" key={stage} data-testid={`stage-${stage}`}>
          <h3>{stageLabel(stage)} <span>{applications.filter((a) => a.stage === stage).length}</span></h3>
          {applications.filter((a) => a.stage === stage).map((app) => {
            const job = jobById[app.jobId] || {};
            const idx = flow.indexOf(stage);
            return (
              <article className="kanban-card" key={app.id} data-testid="pipeline-card">
                <strong>{job.title || "Job"}</strong>
                <span>{job.company} · {job.location}</span>
                <span className="match-badge">{app.matchScore ?? "-"}% match</span>
                {app.appliedDate && <span>Applied: {app.appliedDate}</span>}
                {app.followUpDate && <span>Follow-up: {app.followUpDate}</span>}
                {app.notes && <p>{app.notes}</p>}
                <div className="actions">
                  {idx > 0 && <button className="ghost" onClick={() => move(app, flow[idx - 1])}>Back</button>}
                  {idx >= 0 && idx < flow.length - 1 && (
                    <button className="primary" data-testid={`move-next-${app.id}`}
                      onClick={() => move(app, flow[idx + 1])}>Move to {stageLabel(flow[idx + 1])}</button>
                  )}
                  {stage !== "REJECTED" && stage !== "OFFER" && (
                    <button className="danger" onClick={() => move(app, "REJECTED")}>Rejected</button>
                  )}
                  <button className="ghost" onClick={() => remove(app)}>Remove</button>
                </div>
              </article>
            );
          })}
        </section>
      ))}
    </div>
  );
}

function SkillMatchPage({ user, jobs, demoMode }) {
  const [candidateSkills, setCandidateSkills] = useState(user.skills || "");
  const [jobSkills, setJobSkills] = useState("Core Java, Spring Boot, Hibernate, MySQL, React.js, REST APIs, Selenium");
  const [result, setResult] = useState(null);

  async function compute() {
    if (!demoMode) {
      try { setResult(await api.skillMatch(candidateSkills, jobSkills)); return; }
      catch { /* fall through to local logic */ }
    }
    setResult(computeSkillMatch(candidateSkills, jobSkills));
  }

  return (
    <section className="card" data-testid="skill-match-page">
      <h3>Resume Skill Match</h3>
      <p className="muted">Paste your skills and a job's required skills. Aliases like ReactJS/Core Java are normalised automatically.</p>
      <label>Your skills
        <textarea data-testid="candidate-skills" rows={4} value={candidateSkills}
          onChange={(e) => setCandidateSkills(e.target.value)} />
      </label>
      <label>Job skills
        <textarea data-testid="job-skills-input" rows={3} value={jobSkills}
          onChange={(e) => setJobSkills(e.target.value)} />
      </label>
      <div className="actions">
        <button className="primary" data-testid="skill-match-button" onClick={compute}>Compute Match</button>
        <select defaultValue="" onChange={(e) => {
          const job = jobs.find((j) => String(j.id) === e.target.value);
          if (job) setJobSkills(job.skillsRequired || "");
        }}>
          <option value="">Load skills from a tracked job...</option>
          {jobs.map((j) => <option key={j.id} value={j.id}>{j.title} at {j.company}</option>)}
        </select>
      </div>
      {result && (
        <div className="match-result" data-testid="match-result">
          <div className="match-score">{result.matchPercent}%</div>
          <div>
            <h4>Matched skills</h4>
            <div className="chips">{result.matchedSkills.map((s) => <span className="chip ok" key={s}>{s}</span>)}</div>
            <h4>Missing skills</h4>
            <div className="chips">
              {result.missingSkills.length
                ? result.missingSkills.map((s) => <span className="chip missing" key={s}>{s}</span>)
                : <span className="chip ok">None - strong match</span>}
            </div>
            <h4>Learning suggestions</h4>
            <ul>{result.suggestions.map((s, i) => <li key={i}>{s}</li>)}</ul>
          </div>
        </div>
      )}
    </section>
  );
}

function AssistantPage({ user, demoMode }) {
  const [messages, setMessages] = useState([
    { from: "ai", text: "Hi! I am your HireTrack AI Career Assistant. Ask me for Java/Spring Boot/Selenium interview prep, a cover letter, resume tips or a 7-day plan.", mode: demoMode ? "built-in-assistant" : "spring-ai" }
  ]);
  const [input, setInput] = useState("");
  const [busy, setBusy] = useState(false);
  const endRef = useRef(null);
  useEffect(() => { endRef.current?.scrollIntoView({ behavior: "smooth" }); }, [messages]);

  async function send(text) {
    const message = (text ?? input).trim();
    if (!message || busy) return;
    setMessages((m) => [...m, { from: "user", text: message }]);
    setInput(""); setBusy(true);
    const context = `Candidate skills: ${user.skills || ""}. Location: ${user.location || "India"}.`;
    try {
      if (!demoMode) {
        const res = await api.chat(message, context);
        setMessages((m) => [...m, { from: "ai", text: res.reply, mode: res.mode }]);
      } else {
        setMessages((m) => [...m, { from: "ai", text: careerAssistantAnswer(message, context), mode: "built-in-assistant" }]);
      }
    } catch {
      setMessages((m) => [...m, { from: "ai", text: careerAssistantAnswer(message, context), mode: "built-in-assistant" }]);
    } finally { setBusy(false); }
  }

  const quick = ["Prepare me for a Java interview", "Spring Boot interview questions",
    "Selenium automation prep", "Write a cover letter for this job",
    "Improve my resume", "Give me a 7-day preparation plan", "Walk-in drive tips"];

  return (
    <section className="card chat-card" data-testid="assistant-page">
      <div className="chips">
        {quick.map((q) => <button key={q} className="chip button" onClick={() => send(q)}>{q}</button>)}
      </div>
      <div className="chat-messages" data-testid="chat-messages">
        {messages.map((m, i) => (
          <div key={i} className={`chat-msg ${m.from}`}>
            <pre>{m.text}</pre>
            {m.from === "ai" && <span className="mode-label">{m.mode === "spring-ai" ? "Spring AI" : "Built-in assistant (demo fallback)"}</span>}
          </div>
        ))}
        <div ref={endRef} />
      </div>
      <form className="chat-form" onSubmit={(e) => { e.preventDefault(); send(); }}>
        <input data-testid="chat-input" placeholder="Ask about interviews, resume, cover letter..."
          value={input} onChange={(e) => setInput(e.target.value)} />
        <button className="primary" data-testid="chat-send" disabled={busy}>{busy ? "Thinking..." : "Send"}</button>
      </form>
    </section>
  );
}

function MockTestsPage({ demoMode, log }) {
  const categories = ["All", ...new Set(SEED_QUESTIONS.map((q) => q.category))];
  const [category, setCategory] = useState("All");
  const [questions, setQuestions] = useState([]);
  const [answers, setAnswers] = useState({});
  const [result, setResult] = useState(null);
  const [secondsLeft, setSecondsLeft] = useState(600);
  const [history, setHistory] = useState(() => {
    try { return JSON.parse(localStorage.getItem("hiretrack_mock_history") || "[]"); } catch { return []; }
  });

  useEffect(() => {
    if (!questions.length || result) return;
    const timer = setInterval(() => setSecondsLeft((s) => Math.max(0, s - 1)), 1000);
    return () => clearInterval(timer);
  }, [questions, result]);

  async function start() {
    setResult(null); setAnswers({}); setSecondsLeft(600);
    if (!demoMode) {
      try {
        const qs = await api.mockQuestions(category === "All" ? "" : category);
        if (qs?.length) {
          setQuestions(qs.map((q) => ({ ...q, options: { A: q.optionA, B: q.optionB, C: q.optionC, D: q.optionD } })));
          return;
        }
      } catch { /* use seed questions */ }
    }
    const pool = SEED_QUESTIONS.filter((q) => category === "All" || q.category === category);
    setQuestions([...pool].sort(() => Math.random() - 0.5).slice(0, 10));
  }

  async function submit() {
    let results;
    let correct;
    let score;
    if (!demoMode) {
      try {
        // Live mode: backend scores the test (correct answers stay server-side).
        const res = await api.submitMock({ category, answers, timeTakenSeconds: 600 - secondsLeft });
        const byId = Object.fromEntries(res.results.map((r) => [r.questionId, r]));
        results = questions.map((q) => ({
          ...q,
          yourAnswer: byId[q.id]?.yourAnswer || "-",
          correctOption: byId[q.id]?.correctOption,
          correct: !!byId[q.id]?.correct,
          explanation: byId[q.id]?.explanation
        }));
        correct = res.correctAnswers;
        score = res.scorePercent;
      } catch { /* fall through to local scoring */ }
    }
    if (!results) {
      results = questions.map((q) => ({
        ...q, yourAnswer: answers[q.id] || "-",
        correct: (answers[q.id] || "") === q.correctOption
      }));
      correct = results.filter((r) => r.correct).length;
      score = questions.length ? Math.round((correct * 100) / questions.length) : 0;
    }
    const entry = { category, total: questions.length, correct, score, date: today() };
    const nextHistory = [entry, ...history].slice(0, 10);
    setHistory(nextHistory);
    localStorage.setItem("hiretrack_mock_history", JSON.stringify(nextHistory));
    setResult({ results, correct, score });
    log(`Mock test (${category}) score ${score}%`);
  }

  const mm = String(Math.floor(secondsLeft / 60)).padStart(2, "0");
  const ss = String(secondsLeft % 60).padStart(2, "0");

  return (
    <section className="card" data-testid="mock-tests-page">
      <div className="toolbar">
        <select data-testid="mock-category" value={category} onChange={(e) => setCategory(e.target.value)}>
          {categories.map((c) => <option key={c} value={c}>{c}</option>)}
        </select>
        <button className="primary" data-testid="mock-start" onClick={start}>Start Mock Test (10 questions)</button>
        {questions.length > 0 && !result && <span className="timer" data-testid="mock-timer">Time left: {mm}:{ss}</span>}
      </div>

      {questions.map((q, idx) => (
        <div className="question" key={q.id}>
          <p><b>Q{idx + 1}.</b> [{q.category}] {q.question}</p>
          {Object.entries(q.options).map(([key, value]) => (
            <label key={key} className="option">
              <input type="radio" name={`q-${q.id}`} value={key}
                checked={answers[q.id] === key} disabled={!!result}
                onChange={() => setAnswers({ ...answers, [q.id]: key })} />
              {key}. {value}
            </label>
          ))}
          {result && (
            <p className={result.results[idx].correct ? "ok-text" : "error"}>
              {result.results[idx].correct ? "Correct." : `Correct answer: ${q.correctOption}.`} {q.explanation}
            </p>
          )}
        </div>
      ))}

      {questions.length > 0 && !result && (
        <button className="primary" data-testid="mock-submit" onClick={submit}>Submit Test</button>
      )}
      {result && (
        <div className="match-result" data-testid="mock-result">
          <div className="match-score">{result.score}%</div>
          <p>You answered {result.correct} of {questions.length} correctly.
             {result.score >= 70 ? " Great - interview ready for this topic." : " Revise the explanations above and retry."}</p>
        </div>
      )}

      <h3>Attempt history</h3>
      {history.length === 0 && <p className="muted">No attempts yet.</p>}
      {history.map((h, i) => (
        <p key={i} className="list-line">{h.date} · {h.category} · {h.correct}/{h.total} · {h.score}%</p>
      ))}
    </section>
  );
}

function WalkinsPage({ walkins, setWalkins, demoMode, log }) {
  const [city, setCity] = useState("");
  const [upcomingOnly, setUpcomingOnly] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const [form, setForm] = useState({ company: "", role: "", driveDate: today(), reportingTime: "9:30 AM",
    city: "Bangalore", venue: "", eligibility: "", documents: "Resume, ID proof, certificates", status: "UPCOMING" });
  const set = (k) => (e) => setForm({ ...form, [k]: e.target.value });
  const [checked, setChecked] = useState({});

  const filtered = walkins
    .filter((w) => !city || w.city === city)
    .filter((w) => !upcomingOnly || w.driveDate >= today())
    .sort((a, b) => String(a.driveDate).localeCompare(String(b.driveDate)));

  async function add(e) {
    e.preventDefault();
    try {
      if (!demoMode) {
        const created = await api.createWalkin(form);
        setWalkins([created, ...walkins]);
      } else {
        setWalkins([{ ...form, id: Date.now() }, ...walkins]);
      }
      log(`Walk-in added: ${form.company} ${form.city}`);
      setShowForm(false);
    } catch (err) { alert(err.message); }
  }

  return (
    <div data-testid="walkins-page">
      <section className="card toolbar">
        <select value={city} onChange={(e) => setCity(e.target.value)}>
          <option value="">All cities</option>
          {LOCATIONS.map((l) => <option key={l} value={l}>{l}</option>)}
        </select>
        <label className="inline-check">
          <input type="checkbox" checked={upcomingOnly} onChange={(e) => setUpcomingOnly(e.target.checked)} />
          Upcoming only
        </label>
        <button className="primary" data-testid="add-walkin-button" onClick={() => setShowForm(!showForm)}>Add Walk-in</button>
      </section>

      {showForm && (
        <form className="card form-grid" onSubmit={add}>
          <label>Company<input value={form.company} onChange={set("company")} required /></label>
          <label>Role<input value={form.role} onChange={set("role")} required /></label>
          <label>Date<input type="date" value={form.driveDate} onChange={set("driveDate")} /></label>
          <label>Reporting time<input value={form.reportingTime} onChange={set("reportingTime")} /></label>
          <label>City
            <select value={form.city} onChange={set("city")}>
              {LOCATIONS.map((l) => <option key={l} value={l}>{l}</option>)}
            </select>
          </label>
          <label>Venue<input value={form.venue} onChange={set("venue")} /></label>
          <label>Eligibility<input value={form.eligibility} onChange={set("eligibility")} /></label>
          <label>Documents<input value={form.documents} onChange={set("documents")} /></label>
          <button className="primary" type="submit">Save Walk-in</button>
        </form>
      )}

      <section className="grid-2">
        {filtered.map((w) => (
          <article className="card" key={w.id} data-testid="walkin-card">
            <h3>{w.role}</h3>
            <p><b>{w.company}</b> · {w.city}</p>
            <p className="muted">{w.driveDate} · Report by {w.reportingTime} · {w.status}</p>
            <p>{w.venue}</p>
            <p><b>Eligibility:</b> {w.eligibility}</p>
            <h4>Documents checklist</h4>
            {String(w.documents || "").split(",").map((doc) => {
              const key = `${w.id}-${doc.trim()}`;
              return (
                <label key={key} className="option">
                  <input type="checkbox" checked={!!checked[key]}
                    onChange={() => setChecked({ ...checked, [key]: !checked[key] })} />
                  {doc.trim()}
                </label>
              );
            })}
          </article>
        ))}
        {filtered.length === 0 && <p className="card">No walk-in drives match this filter.</p>}
      </section>
    </div>
  );
}

function ReportsPage({ jobs, applications }) {
  const jobById = Object.fromEntries(jobs.map((j) => [j.id, j]));
  const funnel = STAGES.map((s) => [s, applications.filter((a) => a.stage === s).length]);
  const byLocation = {};
  const byRole = {};
  applications.forEach((a) => {
    const job = jobById[a.jobId];
    if (!job) return;
    byLocation[job.location] = (byLocation[job.location] || 0) + 1;
    byRole[job.title] = (byRole[job.title] || 0) + 1;
  });
  const avgMatch = applications.length
    ? Math.round(applications.reduce((s, a) => s + (a.matchScore || 0), 0) / applications.length) : 0;
  const maxFunnel = Math.max(1, ...funnel.map(([, v]) => v));

  function exportCsv() {
    const rows = [["Company", "Role", "Location", "Stage", "Applied Date", "Follow-up Date", "Match Score", "Notes"]];
    applications.forEach((a) => {
      const job = jobById[a.jobId] || {};
      rows.push([job.company || "", job.title || "", job.location || "", a.stage,
        a.appliedDate || "", a.followUpDate || "", a.matchScore ?? "", a.notes || ""]);
    });
    const csv = rows.map((r) => r.map((c) => `"${String(c).replaceAll('"', '""')}"`).join(",")).join("\n");
    const url = URL.createObjectURL(new Blob([csv], { type: "text/csv" }));
    const a = document.createElement("a");
    a.href = url; a.download = "hiretrack-applications-report.csv"; a.click();
    URL.revokeObjectURL(url);
  }

  return (
    <div data-testid="reports-page">
      <section className="cards">
        <div className="card stat"><span>Total jobs</span><strong>{jobs.length}</strong></div>
        <div className="card stat"><span>Total applications</span><strong>{applications.length}</strong></div>
        <div className="card stat"><span>Average match</span><strong>{avgMatch}%</strong></div>
      </section>
      <section className="grid-2">
        <div className="card">
          <h3>Application funnel</h3>
          {funnel.map(([stage, count]) => <Bar key={stage} label={stageLabel(stage)} value={count} max={maxFunnel} />)}
        </div>
        <div className="card">
          <h3>Location-wise applications</h3>
          {Object.entries(byLocation).map(([loc, count]) => (
            <Bar key={loc} label={loc} value={count} max={Math.max(1, ...Object.values(byLocation))} />
          ))}
          <h3>Role-wise applications</h3>
          {Object.entries(byRole).map(([role, count]) => (
            <p key={role} className="list-line">{role}: <b>{count}</b></p>
          ))}
        </div>
      </section>
      <button className="primary" data-testid="export-csv" onClick={exportCsv}>
        Export applications report (CSV)
      </button>
    </div>
  );
}
