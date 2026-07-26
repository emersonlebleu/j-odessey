import { defineManifest } from '@crxjs/vite-plugin'
import pkg from './package.json'

// Manifest V3. See https://developer.chrome.com/docs/extensions/reference/manifest
export default defineManifest({
  manifest_version: 3,
  name: 'j-odessey',
  version: pkg.version,
  description: pkg.description,
  // Toolbar icon. With no `default_popup`, clicking it opens the side panel
  // (wired up via chrome.sidePanel.setPanelBehavior in the service worker).
  action: {
    default_title: 'Open j-odessey',
  },
  // Right-hand sidebar UI (Chrome Side Panel API).
  side_panel: {
    default_path: 'index.html',
  },
  // Background service worker (MV3). Talk to the backend from here.
  background: {
    service_worker: 'src/background/service-worker.ts',
    type: 'module',
  },
  permissions: ['storage', 'sidePanel', 'tabs'],
  // Hosts the extension may call. Update to your backend origin(s).
  host_permissions: ['http://localhost:8080/*'],
  icons: {
    16: 'public/icons/icon-16.png',
    48: 'public/icons/icon-48.png',
    128: 'public/icons/icon-128.png',
  },
})
