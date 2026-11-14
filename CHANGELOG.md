# Changelog

## 1.0.1.1 — Version alignment
- Updated the version number to match the new four-part Path of the Ascended release system.
- **No functional changes.** UI, controls, economy behaviour, code and resources remain identical to 1.0.1.

## 1.0.1
- Preserved the existing Improved Numismatic Purse UI layout and purse mechanics.
- Replaced the fragile compiler-generated `lambda$accept$3` injection with a direct replacement of Numismatic Overhaul's after-render listener argument inside `PurseLayerElement.accept()`.
- Replaced the string-based public mixin target with a typed `PurseLayerElement` target.
- Refresh the Available denomination labels only while the popup is open and only when the synced balance changes.
- Use Numismatic Overhaul's own `CurrencyResolver.splitValues` denomination logic.
- Removed obsolete local dependency synchronization/build fallback scaffolding.
- Cleaned CI dependency refresh behavior and enabled reproducible archive ordering/timestamps.

## 1.0.0
- Established the certified CurseForge production baseline in Git.
- Recovered/structured the project for future maintenance.
- No gameplay or UI behavior change is intended by recovery-only commits.
