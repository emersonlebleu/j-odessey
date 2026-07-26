import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
import { crx } from '@crxjs/vite-plugin'
import manifest from './manifest.config'

export default defineConfig({
  plugins: [react(), crx({ manifest })],
  server: {
    // Stable port so the extension's dev HMR client can reconnect reliably.
    port: 5173,
    strictPort: true,
    hmr: {
      port: 5173,
    },
  },
})
