![IndiBridge — isometric trade illustration](hero.svg)

# IndiBridge
**Trade beyond borders.** An India-focused cross-border marketplace prototype.

[Live demo](https://ridhaant.github.io/IndiBridge/) · [Android demo APK](https://github.com/Ridhaant/IndiBridge/releases/tag/v0.1.0-demo) · [iOS source & setup](ios/README-iOS.txt)

> **Prototype, not a live marketplace.** Auctions, bids and shipment records are demo data stored in the browser. Payments, carrier tracking, inspections, insurance and compliance services are not connected.

## What the demo explores
- **Two auction directions:** higher bids on supply listings and lower offers on sourcing requests.
- **Trade workflow:** sample product search, manual shipment stages, inspection/compliance/insurance gates and an illustrative fee.
- **Accessible by design:** responsive layouts, a skip link and visible keyboard focus in the web preview.

## Project map
- `index.html` — responsive HTML, CSS and JavaScript; `manifest.webmanifest`, `icon.svg` and `sw.js` form the web shell.
- `android/` — Kotlin/WebView project with an older bundled web snapshot. The release APK is debug-signed and emulator-tested.
- `ios/` — untested SwiftUI/WKWebView source and a Mac/Xcode setup guide, with an older web snapshot. No IPA is available yet.

## Run locally
Serve the root on localhost, or open `index.html` directly (the service worker needs localhost or HTTPS). Open `android/` in Android Studio for a debug build; for iOS, follow the Mac guide above.

## Beyond the prototype
A real launch needs secure authentication, authoritative server-side auctions, payment and logistics integrations, real verification, and broader security and accessibility testing.