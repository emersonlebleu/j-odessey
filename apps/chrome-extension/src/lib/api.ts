/**
 * Thin client for the j-odessey Java backend.
 *
 * The base URL is compiled in via Vite env vars. Set VITE_BACKEND_URL in a
 * `.env` file to override the default. Remember to also add the origin to
 * `host_permissions` in manifest.config.ts, or the browser will block the call.
 */
const BACKEND_URL = import.meta.env.VITE_BACKEND_URL ?? 'http://localhost:8080'

export async function apiFetch<T>(path: string, init?: RequestInit): Promise<T> {
  const res = await fetch(`${BACKEND_URL}${path}`, {
    headers: { 'Content-Type': 'application/json', ...init?.headers },
    ...init,
  })
  if (!res.ok) {
    throw new Error(`Backend ${res.status} ${res.statusText}`)
  }
  return (await res.json()) as T
}

/** Example call — adjust the path to a real endpoint on the backend. */
export function getBackendHealth(): Promise<unknown> {
  return apiFetch('/actuator/health')
}
