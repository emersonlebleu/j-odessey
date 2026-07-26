import { useEffect, useState } from 'react'

/**
 * Tracks the active tab in the current window and keeps it up to date as the
 * user switches tabs, navigates, or focuses a different window. Requires the
 * `tabs` permission (declared in manifest.config.ts) to read `tab.url`.
 */
export function useActiveTab(): chrome.tabs.Tab | null {
  const [tab, setTab] = useState<chrome.tabs.Tab | null>(null)

  useEffect(() => {
    let cancelled = false

    async function refresh() {
      const [active] = await chrome.tabs.query({
        active: true,
        lastFocusedWindow: true,
      })
      if (!cancelled) setTab(active ?? null)
    }

    void refresh()

    // Switched tabs.
    const onActivated = () => void refresh()
    // The active tab navigated / its URL or title changed.
    const onUpdated = (
      _id: number,
      changeInfo: chrome.tabs.TabChangeInfo,
      changed: chrome.tabs.Tab,
    ) => {
      if (changed.active && (changeInfo.url || changeInfo.title || changeInfo.status)) {
        void refresh()
      }
    }
    // Focused a different window.
    const onFocusChanged = () => void refresh()

    chrome.tabs.onActivated.addListener(onActivated)
    chrome.tabs.onUpdated.addListener(onUpdated)
    chrome.windows.onFocusChanged.addListener(onFocusChanged)

    return () => {
      cancelled = true
      chrome.tabs.onActivated.removeListener(onActivated)
      chrome.tabs.onUpdated.removeListener(onUpdated)
      chrome.windows.onFocusChanged.removeListener(onFocusChanged)
    }
  }, [])

  return tab
}
