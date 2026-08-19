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
