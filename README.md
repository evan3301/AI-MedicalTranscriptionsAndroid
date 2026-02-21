# Transcriptive – AI-Powered Medical Transcription Intelligence (Android Client)

This repository contains the Android demo application for the Transcriptive system.

The app connects to the Transcriptive FastAPI backend and demonstrates a complete end-to-end AI workflow:

- Model tier selection (Instant / Standard / Thinking)
- CSV upload for training
- Run status monitoring
- Validation metric display
- Clinical note diagnosis
- Confidence scoring
- SOAP-style summary generation

This application is intentionally lightweight and presentation-focused.

---

## 🏗 System Role

The Android app serves as the user interface layer for the Transcriptive backend.

Workflow:

1. User selects model tier  
2. User uploads labeled CSV dataset  
3. App sends dataset to backend  
4. Server trains selected model  
5. App retrieves validation metrics  
6. User submits a clinical note  
7. App displays:
   - Predicted specialty
   - Confidence score
   - Generated SOAP summary

All machine learning logic runs on the server.  
The Android app functions strictly as a client.

---

## 📂 Project Structure

```
app/
  src/main/
    java/...        # Compose UI + ViewModels
    assets/         # Demo CSV (train.csv)
    AndroidManifest.xml
gradle/
build.gradle.kts
settings.gradle.kts
```

---

## ⚙️ Requirements

- Android Studio (stable version recommended)
- Android 14 emulator (or similar stable image)
- Java 17 (default in modern Android Studio)
- Backend server running locally

---

## 🚀 Setup Instructions

### 1️⃣ Clone the Repository

```
git clone https://github.com/YOUR_USERNAME/AI-MedicalTranscriptions-Android.git
```

---

### 2️⃣ Open in Android Studio

Open the project folder directly in Android Studio.

Allow Gradle to sync completely before running.

---

### 3️⃣ Start Emulator

Use a stable device configuration (e.g., Android 14).

---

### 4️⃣ Ensure Backend Server Is Running

The Android emulator connects to:

```
http://10.0.2.2:8000
```

`10.0.2.2` maps the Android emulator to your local machine’s `localhost`.

The FastAPI backend must be running before launching the app.

---

## 📱 Demo Flow

1. Launch app  
2. Select model tier:
   - Instant
   - Standard
   - Thinking  
3. Tap to upload included `train.csv`  
4. Wait for training to complete  
5. Submit demo clinical note  
6. View:
   - Validation metrics
   - Predicted specialty
   - Confidence score
   - SOAP-style summary

---

## 🎨 UI Design

The app is built with:

- Jetpack Compose
- Retrofit for HTTP requests
- Simple state-driven ViewModel logic

Design goals:

- Clean presentation
- Minimal complexity
- Reliable API communication
- Clear model-tier differentiation

---

## 🔌 Backend Endpoints Used

- `POST /train/data`
- `GET /train/runs/{run_id}`
- `GET /models/active`
- `POST /notes/predict`
- `GET /health`

All data exchange is JSON-based.

---

## 🧪 Notes on Emulator Networking

- Do **not** use `localhost`
- Always use `10.0.2.2`
- Ensure firewall is not blocking port `8000`

---

## ⚠️ Important

- Backend must be running before launching app
- Large model weights (DistilBERT) are not included in repository
- Training times vary by model tier
- This is a demonstration client, not a production medical application

---

## 🛑 Disclaimer

This application is an educational prototype.

- Not a medical device
- No PHI should be used
- Outputs require clinical validation
- Confidence scores reflect model uncertainty, not medical certainty

---

## 📌 Summary

The Android client completes the Transcriptive system by:

- Providing user interaction
- Demonstrating model-tier flexibility
- Displaying structured AI outputs
- Showcasing full-stack AI integration

Together with the backend server, this project represents a cohesive, communicating AI-powered medical transcription enhancement system.
