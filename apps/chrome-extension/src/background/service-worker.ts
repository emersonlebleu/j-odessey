/**
 * Background service worker (Manifest V3).
 *
 * Runs in an extension-privileged context, so it's the right place to make
 * cross-origin calls to the backend and coordinate long-lived state. It is
 * ephemeral: Chrome may terminate it when idle and restart it on demand.
 */

// Open the side panel when the toolbar icon is clicked, instead of a popup.
chrome.runtime.onInstalled.addListener((details) => {
  console.log('[j-odessey] installed:', details.reason)
  chrome.sidePanel
    .setPanelBehavior({ openPanelOnActionClick: true })
    .catch((err) => console.error('[j-odessey] setPanelBehavior failed:', err))
})

// Simple message bus. The side panel UI can call:
//   chrome.runtime.sendMessage({ type: 'PING' })
chrome.runtime.onMessage.addListener((message, _sender, sendResponse) => {
  if (message?.type === 'PING') {
    sendResponse({ type: 'PONG', at: Date.now() })
  }
  // Return true to keep the channel open for async responses.
  return false
})
