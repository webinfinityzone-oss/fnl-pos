# POS Android App

Offline-first Android POS application. App display name: **POS**. Currency: PKR.

## Features
- Dashboard with daily/monthly sales, gross profit, expenses, net profit and 7-day sales chart.
- Billing with product search, cart quantities, cash/credit selection and stock deduction.
- Products with purchase price, selling price, SKU and stock.
- Customer directory and customer-wise ledger (udhaar/payment entries with descriptions and dates).
- Expense tracking, sales history, analytics and CSV export.
- Local WebView storage and automatic on-launch daily JSON backup, plus manual export/import.

## Build APK on GitHub
1. Create a new GitHub repository.
2. Upload the contents of this folder to the repository root (not the folder wrapper).
3. Ensure the default branch is `main`.
4. Open **Actions** → **Build POS Android APK** → **Run workflow** (or push to `main`).
5. Open the completed workflow run and download the `POS-debug-apk` artifact.
6. Extract it; install `app-debug.apk` on your Android phone.

## Local build
Requires JDK 17, Android SDK platform 35 and Gradle 8.9+ (or compatible). Run `gradle assembleDebug`.

## Data and backups
Business records are kept in WebView local storage on the phone. Automatic JSON snapshots are written to the app's private `files/backups` folder when the app opens on a new day. Use **Settings → Download backup JSON** to copy a portable backup outside the app. Restore from that JSON file after reinstalling. App-private backups may be lost if app data is cleared or the app is uninstalled, so export backups regularly.

## Notes
This is an initial functional offline release. It does not yet include thermal printer integration, barcode-camera scanning, multi-device sync, user accounts, or signed release builds.
