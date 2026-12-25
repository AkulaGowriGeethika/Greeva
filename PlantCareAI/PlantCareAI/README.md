# PlantCare AI — Hybrid AI Plant Identification & Personalized Care Suite

This archive contains the complete reference project structure requested in the PlantCare AI specification:

- `android-app/`: Android Studio (Java + XML Material Design 3 + MVVM + Room + CameraX + TFLite) starter project.
- `backend/`: Python FastAPI hybrid AI recommendation backend with Open-Meteo integration and verified botanical knowledge retrieval.
- `ml-training/`: Real TensorFlow/Keras transfer-learning training scripts for MobileNetV2 (Real vs. Artificial, Plant Species, Plant Disease) + evaluation + TFLite export.
- `datasets/`: Dataset preparation guide and class mapping JSON.
- `documentation/`: Architecture, setup, API docs, ML training guide, and testing checklist.

## Important: External Assets Required Before Production
1. **Datasets**: Download or curate real vs. artificial, species, and disease datasets (see `datasets/README.md`).
2. **Trained TFLite Weights**: No fabricated weights or accuracy numbers are bundled. Run the scripts in `ml-training/` to export `real_artificial.tflite`, `plant_species.tflite`, and `plant_disease.tflite` into `android-app/app/src/main/assets/models/`.
3. **API Keys**: Configure `GEMINI_API_KEY` in `backend/.env` (copied from `backend/.env.example`). Never hardcode secrets inside the Android APK.
4. **HTTPS Backend URL**: Configure `BACKEND_BASE_URL` in `android-app/app/build.gradle` to point to your deployed FastAPI server.
