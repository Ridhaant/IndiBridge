# IndiBridge

**Trade beyond borders.** An India-focused prototype for sourcing, auctions and shipment workflows.

![Prototype](https://img.shields.io/badge/STATUS-PROTOTYPE-0d9488?style=for-the-badge) ![Web](https://img.shields.io/badge/WEB-HTML%20%2F%20CSS%20%2F%20JS-2563eb?style=for-the-badge) ![Mobile](https://img.shields.io/badge/MOBILE-WEBVIEW-7c3aed?style=for-the-badge)

[Live demo](https://ridhaant.github.io/IndiBridge/) | [Android demo APK](https://github.com/Ridhaant/IndiBridge/releases/tag/v0.1.0-demo) | [iOS source & setup](ios/README-iOS.txt)

> **Prototype, not a live marketplace.** Auctions, bids and shipment records are demo data stored in the browser. Payments, carrier tracking, inspections, insurance and compliance services are not connected.
>
## Recruiter snapshot — how I can add value

IndiBridge turns a fragmented trade journey into a concrete experience that product and operations teams can explore. It shows how I can connect a business problem to an interactive interface, communicate trade-offs and identify the next steps.

**Product-minded prototyping.** Supply-listing bids, sourcing-request offers and manual shipment stages give stakeholders a tangible flow to review before investing in integrations.

**Practical front-end delivery.** Responsive HTML, CSS and JavaScript, a skip link and visible keyboard focus show an approach to making complex workflows easier to explore across devices.

**Cross-platform thinking.** A Kotlin/WebView Android demo and SwiftUI/WKWebView iOS source explore reuse of a web experience, while making platform limitations visible early.

**Engineering judgment.** Explicitly separating browser-local sample data from real services helps a team distinguish a proof of concept from production requirements and prioritize the next build.

## What the demo explores

Two auction directions: higher bids on supply listings and lower offers on sourcing requests. The trade journey includes sample product search, manual shipment stages, inspection, compliance and insurance gates, and an illustrative fee.

## Project map & local setup

**Web:** `index.html` contains the responsive HTML, CSS and JavaScript; `manifest.webmanifest`, `icon.svg` and `sw.js` form the web shell. Serve the root on localhost or open `index.html` directly. The service worker requires localhost or HTTPS.

**Android:** `android/` is a Kotlin/WebView project with an older bundled web snapshot. Open it in Android Studio for a debug build. The release APK is debug-signed and was emulator-tested.

**iOS:** `ios/` contains untested SwiftUI/WKWebView source and a Mac/Xcode setup guide, with an older web snapshot. No IPA is available. See [iOS setup](ios/README-iOS.txt).

## Beyond the prototype

A real launch needs secure authentication, authoritative server-side auctions, payment and logistics integrations, real verification, and broader security and accessibility testing. The value described above is potential, not a measured outcome.
