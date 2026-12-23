#!/bin/bash
# Compila el APK de Cron OS sin Gradle. Uso: ANDROID_HOME=/ruta/sdk ./construir.sh [llave.jks]
set -e
VC=5; VN=1.4
cd "$(dirname "$0")"
SDK=${ANDROID_HOME:?define ANDROID_HOME}; BT=$SDK/build-tools/34.0.0; AJ=$SDK/platforms/android-34/android.jar
KS=${1:-$HOME/cronos-llave.jks}
rm -rf build && mkdir -p build/gen build/cls
[ -f "$KS" ] || keytool -genkeypair -keystore "$KS" -alias cronos -keyalg RSA -keysize 2048 -validity 36500 -storepass cronos123 -keypass cronos123 -dname "CN=Cron OS" >/dev/null 2>&1
$BT/aapt2 compile --dir app/src/main/res -o build/res.zip
$BT/aapt2 link -o build/base.apk -I $AJ --manifest app/src/main/AndroidManifest.xml --java build/gen --min-sdk-version 24 --target-sdk-version 34 --version-code $VC --version-name $VN build/res.zip
javac -nowarn -source 8 -target 8 -bootclasspath $AJ -d build/cls $(find build/gen app/src/main/java -name '*.java') 2>&1 | grep -v "^warning\|^Note\|JAVA_TOOL" || true
$BT/d8 --min-api 24 --lib $AJ --output build $(find build/cls -name '*.class')
cd build && cp base.apk unsigned.apk && zip -q -j unsigned.apk classes.dex && cd ..
$BT/zipalign -f 4 build/unsigned.apk build/aligned.apk
$BT/apksigner sign --ks "$KS" --ks-pass pass:cronos123 --key-pass pass:cronos123 --out cron-os.apk build/aligned.apk
rm -rf build; ls -la cron-os.apk
# aviso de versión que lee la app para ofrecer la actualización
printf '{"code":%s,"name":"%s","url":"cron-os.apk"}\n' $VC $VN > ../version.json
