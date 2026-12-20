# Smartinellis Innovation — Android App

A native Android app built with **Kotlin + Jetpack Compose** for Smartinellis Innovation.

## What's Included
- **Home** — Branded hero banner ("Transforming Your Business, Remotely."), stats, featured services, and a CTA banner.
- **Services** — All 8 services from your flier with icons, descriptions, starting prices, and detailed service pages.
- **Pricing** — Starter (₦50,000), Business (₦120,000 — Most Popular), and Enterprise (₦250,000+) monthly plans, plus per-task price list and quarterly discount note.
- **Contact** — One-tap Call, WhatsApp, and Email buttons, plus a working **Quote Request Form** that opens WhatsApp with the visitor's details pre-filled to `+2348075501993`.
- Branded navy & lime launcher icon at all screen densities. Works offline (pricing info is bundled; internet is only used when opening WhatsApp links).

## Requirements
- **Android Studio** Koala (2024.1.1) or newer — download free from https://developer.android.com/studio
- **JDK 17** (Android Studio comes with JDK 17 built in — choose it when asked for a Gradle JDK)

## How to Open & Build Your APK

1. **Extract** this ZIP somewhere easy to find (e.g. Desktop). You'll see a `SmartinellisAndroid` folder.
2. Open **Android Studio** → **File → Open** → select the `SmartinellisAndroid` folder → click **OK**.
3. **First sync:** Android Studio will download Gradle 8.7 and all dependencies (needs internet — can take 5–15 minutes the first time).
   - If you see a prompt saying a Gradle wrapper is missing, let Android Studio generate it (or click **Sync Project with Gradle Files** so Studio configures Gradle automatically).
4. Wait until Gradle sync finishes ("Gradle sync finished" in the bottom status bar).
5. **Build the APK:** go to **Build → Build App Bundle(s) / APK(s) → Build APK(s)**.
6. When it finishes, click **Locate** in the popup — or find the file at:
   `app/build/outputs/apk/debug/app-debug.apk`
7. Send `app-debug.apk` to your Android phone (via WhatsApp, email, USB, or Google Drive), tap it, and allow **Install unknown apps** to install and test it.

## How to Run on a Connected Phone (Emulator or Real Device)
- Enable **Developer Options** and **USB Debugging** on your Android phone, plug it into your computer, and click the green ▶️ **Run** button in Android Studio.
- Or create a virtual phone: **Tools → Device Manager → Create Device**.

## Publishing on Google Play (when you're ready)
1. In Android Studio: **Build → Generate Signed Bundle / APK…** → choose **Android App Bundle (AAB)**.
2. Create a new **keystore** (keep the keystore file and passwords safe forever — you need them for every future update!).
3. Build the release `.aab` file.
4. Create a Google Play Console developer account ($25 one-time fee), create your app, upload the `.aab`, fill in the store listing (you can reuse the text from your website), and submit for review.
- Package name (applicationId): `com.smartinellis.app`
- Version: `1.0` (increase `versionCode` and `versionName` in `app/build.gradle.kts` before each update).

## How to Edit Services, Prices, or Phone Number
- Open `app/src/main/java/com/smartinellis/app/Data.kt`
  - Edit `services` to change service names, descriptions, emojis, or prices.
  - Edit `plans` to change the monthly plans and prices.
  - Edit `PHONE_DISPLAY`, `PHONE_INTL`, `PHONE_TEL`, or `EMAIL` at the top if contact details change.
- App name on the phone's home screen: edit `app/src/main/res/values/strings.xml`.


## OPTION B — Build the APK in the Cloud (No Android Studio Needed!)

This project includes a ready-made **GitHub Actions** workflow (`.github/workflows/build-apk.yml`). GitHub's servers will compile your APK for free.

1. Create a free account at **https://github.com** if you don't have one.
2. Create a new repository (e.g. named `smartinellis-app`), keep it Private or Public.
3. **Upload this ZIP file to that repository** and choose **Upload files** — or extract it first and upload the `SmartinellisAndroid` folder's contents (so `app/` and `build.gradle.kts` sit at the top level of the repo).
4. On GitHub, open your repo → click the **Actions** tab → if prompted, click **"I understand my workflows, go ahead and enable them"**.
5. On the left, select **"Build Smartinellis APK"** → click the **"Run workflow"** dropdown → click **Run workflow**.
6. Wait about **5–10 minutes** until the run shows a green checkmark ✅.
7. Click on that completed run, scroll down to **Artifacts**, and download **Smartinellis-App** (a small ZIP containing `app-debug.apk`).
8. Extract `app-debug.apk` and send it to your Android phone (WhatsApp, email, or USB cable).
