# Offline Attendance Management App

A professional Android application built to manage employee attendance entirely offline. Designed with Material Design 3 guidelines for a clean, modern, and intuitive user experience.

## ✨ Features

- **Offline-First Architecture**: Powered by Room Database, ensuring full functionality without internet dependency.
- **Employee Management**: Easily add, edit, and keep track of employee details (name, specific home location coordinates, etc.).
- **Smart Attendance Marking**: 
  - Choose to check in via Map/GPS Lat-Long or Manual Total Distance inputs.
  - Automatically calculates Travel Allowance (TA) and Overtime (OT).
  - Visual status indicators for On-Time, Late, and Absent based on customizable office schedules.
- **Reporting & Exporting**: View aggregated summaries of TA & OT in ₹ (INR), and export detailed attendance records to CSV.
- **Customizable Settings**: Set specific office start/end times, grace period rules, rates for TA/OT, and base office GPS coordinates.

## 🛠️ Tech Stack

- **Platform**: Android (Kotlin)
- **UI Framework**: XML Layouts with Material Design 3 Components
- **Database**: Room (SQLite)
- **Architecture**: MVVM with Kotlin Coroutines & Flow
- **Navigation**: Jetpack Navigation Component

## 🎨 UI/UX Highlights

- **Dynamic Distance Toggle**: Swap between absolute coordinates or exact distance for versatile logging.
- **Modern Color Palette**: Calming deep indigo and blue theme with distinct semantic alerts.
- **Currency Regionalization**: Fully configured for ₹ (INR) standards.

## 🚀 Getting Started

1. Clone this repository.
2. Open the project in Android Studio.
3. Sync Gradle dependencies.
4. Run the app on an emulator or physical Android device.
