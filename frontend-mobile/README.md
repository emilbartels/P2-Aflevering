# Ecolink frontend-mobile

React Native + Expo frontend for the Ecolink Spring Boot backend in this repo.
Lives on disk only — see the root `.gitignore` (this folder is excluded).

## What it does

- Map screen: shows nearby Ecopoints as markers on Google Maps, with callouts
  (name, address, status, condition, distance, accepted materials), user
  location, and a recenter button.
- Content screen: lists images and videos from the backend with thumbnails.

## Prerequisites (Windows)

- Node.js 18+ and npm
- Android Studio with an Android Virtual Device (Pixel 6 or similar)
- The Java backend running locally on `:8080`
  (in repo root: `mvn spring-boot:run`)
- For testing on a physical iPhone: Expo Go from the App Store
  (iOS Simulator is macOS-only and cannot run on Windows)

## Install

```cmd
cd frontend-mobile
npm install
```

## Backend connection

The backend is HTTP Basic auth protected. Spring Boot prints the auto-generated
password at startup, e.g.:

```
Using generated security password: 1234abcd-...
```

Open `app.json` and fill in `expo.extra.BACKEND_PASSWORD` with that password.
Username defaults to `user`. Without it every `/api/**` call will return 401.

`expo.extra.BACKEND_URL` is optional. When empty, the helper picks:
- Android Emulator → `http://10.0.2.2:8080` (the host's localhost)
- iOS Simulator → `http://localhost:8080` (only works on macOS)
- Physical phone via Expo Go → set `BACKEND_URL` to your Windows machine's
  LAN IP, e.g. `http://192.168.1.42:8080`. Find it with `ipconfig`.

## Google Maps API key

`react-native-maps` with `PROVIDER_GOOGLE` needs a Google Maps key. Replace
the placeholders in `app.json`:

- `expo.android.config.googleMaps.apiKey` — Android key (enable
  "Maps SDK for Android" in Google Cloud Console)
- `expo.ios.config.googleMapsApiKey` — iOS key (enable "Maps SDK for iOS")

In Expo Go, the bundled key works for development. For a standalone build use
your own keys. Do **not** commit real keys.

## Run

```cmd
:: Android Emulator (recommended on Windows)
npm run android

:: Web preview (limited; native maps may not render)
npm run web

:: Physical phone via Expo Go (iOS or Android)
npm start
```

For `npm start`, scan the QR code with the Expo Go app on your phone. Make
sure the phone and Windows machine are on the same Wi-Fi network and that
`BACKEND_URL` in `app.json` points to your machine's LAN IP.

## File map

```
frontend-mobile/
├── App.tsx                     two-tab shell (Map / Content)
├── index.ts                    Expo root registration
├── app.json                    Expo config: permissions, maps, extra config
├── package.json                deps + scripts
├── tsconfig.json               strict TS
├── babel.config.js             babel-preset-expo
└── src/
    ├── config/apiConfig.ts     per-platform backend URL + Basic auth
    ├── services/api.ts         fetch wrapper, error class
    ├── services/ecopoints.ts   list + detail merge for map markers
    ├── services/content.ts     images + videos list
    └── screens/
        ├── MapScreen.tsx       Google Map + markers + recenter
        └── ContentScreen.tsx   tabs of images / videos
```

## Backend endpoints used

- `GET /api/ecopoints?lat&lng&page&limit` — paginated list
- `GET /api/ecopoints/{id}` — detail with `latitude`/`longitude`
- `GET /api/images?page&limit` — paginated images
- `GET /api/videos?page&limit` — paginated videos

The list endpoint does not include coordinates, so the map screen calls the
detail endpoint per item in parallel and merges. Acceptable for demo-sized
datasets.

## Notes / limitations

- Backend CORS is configured for `http://localhost:3000` only, but native RN
  doesn't run in a browser, so CORS does not apply.
- The `/api/Ecopoint/**` endpoints (capital E) are admin-only in
  `SecurityConfiguration.java`; this app uses the lowercase `/api/ecopoints`
  endpoints which only require authentication.