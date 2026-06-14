import { useEffect, useMemo, useState } from 'react';

type AuthUser = {
  username: string;
  fullName: string;
  role: string;
};

type AuthResponse = {
  token: string;
  user: AuthUser;
};

type DashboardResponse = {
  activeProjects: number;
  openTasks: number;
  overdueTasks: number;
  studyGoalsInProgress: number;
  recommendations: string[];
};

type Project = { id: string; name: string; focusArea: string; status: string; completion: number };
type Task = { id: string; title: string; projectName: string; priority: string; dueDate: string; status: string };
type StudyGoal = { id: string; title: string; progress: number; status: string };
type WeeklySummary = { plannedHours: number; focusedHours: number; completionRate: number; wins: string[]; nextActions: string[] };

const API_BASE = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080/api';

type Section = 'dashboard' | 'projects' | 'tasks' | 'study' | 'weekly';

const navItems: { id: Section; label: string }[] = [
  { id: 'dashboard', label: 'Dashboard' },
  { id: 'projects', label: 'Projects' },
  { id: 'tasks', label: 'Tasks' },
  { id: 'study', label: 'Study Goals' },
  { id: 'weekly', label: 'Weekly Summary' }
];

export function App() {
  const [section, setSection] = useState<Section>('dashboard');
  const [token, setToken] = useState<string | null>(localStorage.getItem('devtrack-token'));
  const [user, setUser] = useState<AuthUser | null>(null);
  const [dashboard, setDashboard] = useState<DashboardResponse | null>(null);
  const [projects, setProjects] = useState<Project[]>([]);
  const [tasks, setTasks] = useState<Task[]>([]);
  const [studyGoals, setStudyGoals] = useState<StudyGoal[]>([]);
  const [weeklySummary, setWeeklySummary] = useState<WeeklySummary | null>(null);
  const [error, setError] = useState<string | null>(null);

  const [username, setUsername] = useState('devtrack.admin');
  const [password, setPassword] = useState('devtrack@123');

  useEffect(() => {
    if (!token) return;
    void fetchWithAuth('/dashboard').then(setDashboard).catch(handleError);
    void fetchWithAuth('/projects').then(setProjects).catch(handleError);
    void fetchWithAuth('/tasks').then(setTasks).catch(handleError);
    void fetchWithAuth('/study-goals').then(setStudyGoals).catch(handleError);
    void fetchWithAuth('/weekly-summary').then(setWeeklySummary).catch(handleError);
    void fetchWithAuth<AuthUser>('/auth/me').then(setUser).catch(() => undefined);
  }, [token]);

  const heroStat = useMemo(() => {
    if (!dashboard) return '72%';
    const total = dashboard.activeProjects + dashboard.openTasks + dashboard.studyGoalsInProgress;
    return `${Math.min(99, 50 + total * 5)}%`;
  }, [dashboard]);

  async function login() {
    setError(null);
    const response = await fetch(`${API_BASE}/auth/login`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ username, password })
    });
    if (!response.ok) throw new Error('Falha no login');
    const data = (await response.json()) as AuthResponse;
    localStorage.setItem('devtrack-token', data.token);
    setToken(data.token);
    setUser(data.user);
  }

  function logout() {
    localStorage.removeItem('devtrack-token');
    setToken(null);
    setUser(null);
    setDashboard(null);
  }

  async function fetchWithAuth<T>(path: string): Promise<T> {
    const response = await fetch(`${API_BASE}${path}`, {
      headers: token ? { Authorization: `Bearer ${token}` } : undefined
    });
    if (!response.ok) throw new Error(`Erro ao carregar ${path}`);
    return response.json() as Promise<T>;
  }

  function handleError(err: unknown) {
    setError(err instanceof Error ? err.message : 'Erro inesperado');
  }

  if (!token) {
    return (
      <main className="auth-screen">
        <section className="auth-card">
          <p className="eyebrow">DevTrack AI</p>
          <h1>Productivity control for developers.</h1>
          <p className="lead">
            Sign in to inspect projects, tasks, study goals and weekly guidance.
          </p>
          <div className="form-grid">
            <label>
              Username
              <input value={username} onChange={(e) => setUsername(e.target.value)} />
            </label>
            <label>
              Password
              <input type="password" value={password} onChange={(e) => setPassword(e.target.value)} />
            </label>
          </div>
          <button className="primary-button" onClick={() => void login().catch(handleError)}>Enter workspace</button>
          <p className="muted">Demo: devtrack.admin / devtrack@123</p>
          {error && <p className="error">{error}</p>}
        </section>
      </main>
    );
  }

  return (
    <main className="app-shell">
      <header className="topbar">
        <div>
          <p className="eyebrow">DevTrack AI</p>
          <h1>Workspace dashboard</h1>
          <p className="lead">Signed in as {user?.fullName ?? 'Loading...'}</p>
        </div>
        <button className="secondary-button" onClick={logout}>Logout</button>
      </header>

      <nav className="nav-tabs">
        {navItems.map((item) => (
          <button
            key={item.id}
            className={item.id === section ? 'tab active' : 'tab'}
            onClick={() => setSection(item.id)}
          >
            {item.label}
          </button>
        ))}
      </nav>

      {error && <div className="banner">{error}</div>}

      {section === 'dashboard' && (
        <>
          <section className="hero">
            <div className="hero-copy">
              <p className="eyebrow">Weekly focus</p>
              <h2>Keep delivery, study and planning in the same control surface.</h2>
              <p className="lead">
                The dashboard highlights overload, overdue work and progress signals that matter for the week.
              </p>
            </div>
            <div className="hero-card">
              <span>Focus score</span>
              <strong>{heroStat}</strong>
              <p>Derived from active projects, open tasks and study consistency.</p>
            </div>
          </section>

          <section className="stats-grid">
            <Stat label="Active projects" value={dashboard?.activeProjects ?? 0} />
            <Stat label="Open tasks" value={dashboard?.openTasks ?? 0} />
            <Stat label="Overdue tasks" value={dashboard?.overdueTasks ?? 0} />
            <Stat label="Study goals in progress" value={dashboard?.studyGoalsInProgress ?? 0} />
          </section>

          <section className="content-grid">
            <Panel title="Recommendations">
              <ul className="action-list">
                {(dashboard?.recommendations ?? []).map((item) => <li key={item}>{item}</li>)}
              </ul>
            </Panel>
            <Panel title="Weekly Summary">
              {weeklySummary && (
                <div className="summary-grid">
                  <Metric label="Planned hours" value={weeklySummary.plannedHours} />
                  <Metric label="Focused hours" value={weeklySummary.focusedHours} />
                  <Metric label="Completion" value={`${weeklySummary.completionRate}%`} />
                </div>
              )}
            </Panel>
          </section>
        </>
      )}

      {section === 'projects' && (
        <Panel title="Projects">
          <div className="stack">
            {projects.map((project) => (
              <RowCard
                key={project.id}
                title={project.name}
                subtitle={project.focusArea}
                metaLeft={project.status}
                metaRight={`${project.completion}%`}
              />
            ))}
          </div>
        </Panel>
      )}

      {section === 'tasks' && (
        <Panel title="Tasks">
          <div className="stack">
            {tasks.map((task) => (
              <RowCard
                key={task.id}
                title={task.title}
                subtitle={`${task.projectName} · Due ${task.dueDate}`}
                metaLeft={task.priority}
                metaRight={task.status}
              />
            ))}
          </div>
        </Panel>
      )}

      {section === 'study' && (
        <Panel title="Study Goals">
          <div className="stack">
            {studyGoals.map((goal) => (
              <RowCard
                key={goal.id}
                title={goal.title}
                subtitle={`Progress ${goal.progress}%`}
                metaLeft={goal.status}
                metaRight={`${goal.progress}%`}
              />
            ))}
          </div>
        </Panel>
      )}

      {section === 'weekly' && weeklySummary && (
        <Panel title="Weekly Summary">
          <div className="content-grid">
            <div className="panel-inner">
              <h3>Wins</h3>
              <ul className="action-list">
                {weeklySummary.wins.map((item) => <li key={item}>{item}</li>)}
              </ul>
            </div>
            <div className="panel-inner">
              <h3>Next actions</h3>
              <ul className="action-list">
                {weeklySummary.nextActions.map((item) => <li key={item}>{item}</li>)}
              </ul>
            </div>
          </div>
        </Panel>
      )}
    </main>
  );
}

function Stat({ label, value }: { label: string; value: number }) {
  return (
    <article className="stat-card">
      <span>{label}</span>
      <strong>{value}</strong>
    </article>
  );
}

function Metric({ label, value }: { label: string; value: string | number }) {
  return (
    <div className="metric">
      <span>{label}</span>
      <strong>{value}</strong>
    </div>
  );
}

function Panel({ title, children }: { title: string; children: React.ReactNode }) {
  return (
    <section className="panel">
      <h2>{title}</h2>
      {children}
    </section>
  );
}

function RowCard({
  title,
  subtitle,
  metaLeft,
  metaRight
}: {
  title: string;
  subtitle: string;
  metaLeft: string;
  metaRight: string;
}) {
  return (
    <article className="row-card">
      <div>
        <strong>{title}</strong>
        <p>{subtitle}</p>
      </div>
      <div className="row-meta">
        <span>{metaLeft}</span>
        <strong>{metaRight}</strong>
      </div>
    </article>
  );
}
