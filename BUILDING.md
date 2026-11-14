# Building Improved Numismatic Purse UI 1.0.1.1

**Target:** Minecraft Java 1.20.1, Fabric, Java 17, Gradle 8.8.

The build uses the exact published compatibility targets:
- Numismatic Overhaul **0.2.18+1.20**
- owo-lib **0.11.2+1.20**
- Fabric API **0.92.2+1.20.1**
- Fabric Loader **0.16.14** as the compilation target

Install JDK 17 and Gradle 8.8, then run:

```sh
python3 tools/verify_repo.py
gradle --no-daemon clean build
```

Gradle resolves the external dependencies using the repositories specified in `build.gradle`. No third-party mod JARs are bundled or required from a local `libs` directory.

The verified output is `build/libs/improved-numismatic-purse-ui-1.0.1.1.jar`. The build also produces a sources JAR for private verification.

This is a **client-side** addon only. To use the mod, install Numismatic Overhaul, owo-lib and Fabric API alongside it. The original mod handles all balance storage, deposits, withdrawals and transactions.

**Permissions:** This public repository is source-available for inspection and private local verification, **not conventional open source**. See [LICENSE](LICENSE) and [NOTICE.md](NOTICE.md) before reusing any material.
