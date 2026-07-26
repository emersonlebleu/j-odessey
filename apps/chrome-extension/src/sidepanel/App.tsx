import { useActiveTab } from './useActiveTab'

export function App() {
  const tab = useActiveTab()
  const url = tab?.url ?? ''

  return (
    <main className="sidebar">
      <h1>j-odessey</h1>
      <p className="subtitle">Sidebar</p>

      <section className="card">
        <div className="label">Current page URL</div>
        {url ? (
          <a className="url" href={url} target="_blank" rel="noreferrer">
            {url}
          </a>
        ) : (
          <div className="url url--empty">No active tab URL available</div>
        )}
      </section>
    </main>
  )
}
