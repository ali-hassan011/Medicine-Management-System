# Medicine Management System - Android Java Project

A complete, beginner-friendly offline-first Android application built with Java, SQLite, Retrofit, Material Components, and WebView.

## Features & Architecture

1. **Dashboard UI**:
   - Total medicines counter.
   - Real-time search/filter bar.
   - Quick access to Add, Sync, and Web Browser.
   - Material Design UI with cards and floating action button.

2. **Offline-First SQLite Storage**:
   - Built using `SQLiteOpenHelper`.
   - Fields: `id`, `name`, `dosage`, `quantity`, `expiry_date`, `category`, `remote_id`, `sync_status`.
   - Full CRUD support (Insert, Select, Update, Delete) working completely offline without internet dependency.

3. **SharedPreferences**:
   - Stores user preferences and configurable MockAPI endpoint base URL.

4. **REST API Integration (Retrofit)**:
   - Communicates with MockAPI.io endpoints.
   - `MedicineApiService`, `RetrofitClient`, and `MedicineApiModel`.

5. **Manual Offline-Online Synchronization**:
   - Tap **Sync** on the dashboard to push unsynced local records to the remote API and fetch updates.
   - Tracks sync status (`0` = pending, `1` = synced).

6. **WebView Mini Browser**:
   - Built-in mini web browser with URL bar, Go, Back, Forward, Refresh, and progress indicator.
   - Defaults to `https://www.google.com`.

---

## How to Configure MockAPI.io

1. Go to [MockAPI.io](https://mockapi.io/) and create a free project.
2. Create a resource named `medicines` with the following schema:
   - `name` (String)
   - `dosage` (String)
   - `quantity` (Number)
   - `expiry_date` (String)
   - `category` (String)
3. Copy your project endpoint URL (e.g., `https://65a0123...mockapi.io/api/`).
4. Open the Android app, tap the menu in the top-right corner of the Dashboard, select **Configure API URL**, paste your MockAPI endpoint, and tap **Save**.

---

## Postman Testing Guide

1. Open Postman.
2. Click **Import** and select `Medicine_Management_System_API_Testing.postman_collection.json`.
3. Set the collection variable `baseUrl` to your MockAPI endpoint.
4. Test all endpoints:
   - **GET All Medicines** (`GET /medicines`)
   - **GET Medicine by ID** (`GET /medicines/:id`)
   - **POST Add Medicine** (`POST /medicines`)
   - **PUT Update Medicine** (`PUT /medicines/:id`)
   - **DELETE Medicine** (`DELETE /medicines/:id`)

---

## How to Run on Your Connected Android Phone

1. Connect your Android phone via USB with **USB Debugging** enabled in Developer Options.
2. In Android Studio, select your physical device from the device dropdown menu.
3. Click the **Run** (Green Play) button or execute Gradle build:
   ```bash
   ./gradlew assembleDebug
   ```
4. The app will be installed and launched on your device.
