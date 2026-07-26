# j-odessey — Chrome Extension

A Manifest V3 Chrome extension built with **React + TypeScript + Vite** (via
[`@crxjs/vite-plugin`](https://crxjs.dev/)). Part of the `j-odessey` monorepo;
it talks to the sibling Java backend.

## Structure

```
manifest.config.ts        # MV3 manifest (typed)
vite.config.ts            # Vite + React + CRXJS
index.html                # Side panel entry
src/
  sidepanel/              # React sidebar UI (main.tsx, App.tsx, sidepanel.css)
  background/             # Service worker (opens the side panel, backend calls)
  lib/api.ts              # Thin fetch client for the backend
public/icons/             # Toolbar icons (placeholders — swap in real art)
```

The UI is a right-hand **sidebar** built on Chrome's
[Side Panel API](https://developer.chrome.com/docs/extensions/reference/api/sidePanel).
Clicking the toolbar icon opens it (wired via `setPanelBehavior` in the service
worker). No content scripts are injected into pages.

## Prerequisites

- Node.js 20+ (developed on v24)
- Google Chrome (or any Chromium browser)

## Setup

```bash
npm install
```

Optionally copy the env template and point it at your backend:

```bash
cp .env.example .env   # then edit VITE_BACKEND_URL
```

## Develop (with hot reload)

```bash
npm run dev
```

Then load the unpacked extension into Chrome:

1. Open `chrome://extensions`
2. Toggle **Developer mode** (top right)
3. Click **Load unpacked**
4. Select the **`dist/`** folder in this directory

CRXJS keeps `dist/` updated and hot-reloads the sidebar while `npm run dev` is
running. Click the toolbar icon to open the side panel on the right.

## Production build

```bash
npm run build
```

Outputs a static, loadable extension to `dist/`. Load it the same way as above,
or zip `dist/` for the Chrome Web Store.

## Backend connection

`src/lib/api.ts` reads `VITE_BACKEND_URL` (default `http://localhost:8080`).
When you change the backend origin, update **both**:

- `VITE_BACKEND_URL` in `.env`
- `host_permissions` in `manifest.config.ts`

Otherwise Chrome will block the cross-origin request.
