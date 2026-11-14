# Improved Numismatic Purse UI

**Minecraft 1.20.1 · Fabric · Client-side**

Improved Numismatic Purse UI makes the Numismatic Overhaul purse easier to read without changing any currency, transaction or merchant mechanics. Developed and maintained for Path of the Ascended.

## What it changes

- Shows the live **Gold / Silver / Bronze** available balance inside the purse popup
- Separates the available balance from withdrawal selection
- Aligns denomination controls, increment/decrement buttons and extraction control
- Hides the redundant original purse hover display
- Preserves Numismatic Overhaul's deposits, withdrawals, store-all and merchant payments

## Version

**Stable: 1.0.1.1** (previous: 1.0.1)

This is a version-number alignment release for the Path of the Ascended four-part system. **No functional or visual changes** were made. Java code, Mixin hooks, purse XML, currency functionality and dependency requirements remain identical to 1.0.1.


## Requirements

- Minecraft **1.20.1**
- Fabric Loader **0.14.0 or newer**
- Fabric API
- **Numismatic Overhaul 0.2.18+1.20**
- **owo-lib 0.11.2+1.20**
- Java 17 or newer

Install only on the **client**. The compatibility versions above are intentionally specific; other releases are not verified.

## Source and build

Publicly inspectable source: https://github.com/10bibbys-cmyk/Improved-Numismatic-Purse-UI-Source (source-available, All Rights Reserved for independently owned material; see LICENSE and NOTICE.md).

Install Java 17 and Gradle 8.8; build with:

```sh
python3 tools/verify_repo.py
gradle --no-daemon clean build
```

Numismatic Overhaul remains authoritative for purse storage, packet exchanges and all economy mechanics. The addon changes the presentation layer only.

**AI-assisted development disclosure:** AI-assisted tools were used during development and documentation. The source has been reviewed and tested by the maintainer.
