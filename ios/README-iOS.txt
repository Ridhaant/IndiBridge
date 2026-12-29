IndiBridge iOS demo - Mac setup

Status: source and bundled web demo only. This wrapper has not been compiled or tested on iOS. No IPA or working Xcode project is included; create one as described below.

1. Copy the ios folder, including IndiBridgeApp.swift and the entire Web folder, to a Mac with Xcode.
2. In Xcode, create an iOS App in a different folder. Choose SwiftUI, Swift, a unique organization identifier, and iOS 15 or later.
3. Remove the generated App entry-point file from the target. Add IndiBridgeApp.swift and check the app target. There must be exactly one @main App.
4. Drag Web into Xcode. Choose Create folder references (blue), copy items if needed, and check the app target. In Build Phases, confirm Web is in Copy Bundle Resources; the wrapper expects Web/index.html in the bundle.
5. Run an iPhone simulator. Verify page loading, both bid directions, creation prompts, confirmations, the tracking gate, keyboard and rotation.
6. For a physical device, configure signing with your own Apple team and bundle identifier. Distribution requires separate release work.

This is a local prototype, not a live marketplace. Bids and statuses are demo data. There are no real payments, accounts, tracking, inspections, legal verification or insurance integrations. Do not use it for real transactions.
