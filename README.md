# EyeLog

Minimal Android app prototype for the Samsung Galaxy S23 Ultra, built around the requirements captured in the EyeLog specification documents.

This implementation intentionally excludes Guardian mode, as requested, and focuses on Self mode: a clean dark UI, protocol overview, and a local measurement start flow.

## Build

```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export ANDROID_HOME=/home/ivar/Android/Sdk
export ANDROID_SDK_ROOT=/home/ivar/Android/Sdk
./gradlew assembleRelease
```

## Notes

- Target SDK: 36
- Compile SDK: 36
- Min SDK: 26
- Release artifact: app/build/outputs/apk/release/app-release-unsigned.apk

---

## Technické informace

_Doplněno při auditu dokumentace 2026-12-14 (automaticky ověřeno ze stromu repozitáře, jazyků a workflow). Původní text výše zůstal zachován._

- **Repozitář:** [RaviSileb/EyeLog](https://github.com/RaviSileb/EyeLog) · viditelnost PUBLIC · poslední push 2026-08-19
- **Jazyky:** Kotlin 1036 B
- **Velikost:** 21 souborů · 1 commitů (včetně datových snapshotů, pokud jde o datový repo)
- **CI:** žádný GitHub Actions workflow v repu

### Struktura

```text
.gitignore
README.md
app
build.gradle.kts
gradle.properties
gradle
gradlew
gradlew.bat
settings.gradle.kts
```

### Build a spuštění

```bash
./gradlew assembleDebug   # debug APK (případně modul dle struktury repa)
./gradlew testDebugUnitTest
```
Instalace na zařízení: `adb install -r app/build/outputs/apk/debug/app-debug.apk` (cestu ověř podle modulu).

### Testy

V repu je 1 testovacích souborů. Spuštění: `./gradlew testDebugUnitTest` (unit) a dle potřeby `connectedDebugAndroidTest`.

### Konfigurace a bezpečnost

Tajné hodnoty (API klíče, hesla, signing) nikdy nepatří do gitu — používej proměnné prostředí, `.env` mimo repo (vzor `.env.example`, pokud existuje), GitHub Secrets v CI a na Androidu Android Keystore. Konkrétní proměnné hledej v konfiguračních souborech repa.

### Související repozitáře

Přehled všech repozitářů účtů IvarBeIis a RaviSileb, srovnání vývoje a kuchařka: [RaviSileb/seznam_repo](https://github.com/RaviSileb/seznam_repo).
