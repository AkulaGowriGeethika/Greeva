# Setup Guide

1. Open `android-app/` in Android Studio (JDK 17, compileSdk 34).
2. Train models using `ml-training/` and copy `real_artificial.tflite`, `plant_species.tflite`, and `plant_disease.tflite` into `android-app/app/src/main/assets/models/`.
3. Start backend: `cd backend && pip install -r requirements.txt && cp .env.example .env && uvicorn main:app --reload`.
4. Add your `GEMINI_API_KEY` in `backend/.env`.
5. Update `BACKEND_BASE_URL` in `android-app/app/build.gradle` to your HTTPS backend endpoint.
