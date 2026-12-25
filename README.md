# 🌿 GREEVA
### Every Plant Has a Story. Greeva Helps You Understand It.

**What if your plants could tell you what they need?**

Meet **Greeva** — an intelligent plant-care companion that brings together Machine Learning and Generative AI to turn plant images and everyday observations into meaningful care insights.

Greeva goes beyond identifying plant problems. It aims to understand the plant, interpret its condition, and translate complex analysis into practical recommendations that anyone can follow.

Whether it's a farmer protecting crops, a gardener nurturing a home garden, or a beginner growing their first plant, Greeva makes understanding plant health simpler.

---

## 🍃 The Idea Behind Greeva

Plant care shouldn't require expert knowledge.

A yellowing leaf, an unusual spot, or changing weather can indicate that a plant needs attention. But knowing what to do next is often the hardest part.

Greeva bridges this gap through a hybrid AI approach — combining machine learning predictions with contextual, AI-generated guidance.

**Not just detecting. Understanding. Not just suggesting. Guiding.**

## ✨ What Makes Greeva Different?

| Capability | What it brings |
|---|---|
| 🌱 Plant Reality Check | Distinguishes real plants from artificial ones. |
| 🔍 Plant Recognition | Identifies plant species from images. |
| 🩺 Health Intelligence | Analyzes potential plant-health issues. |
| 🧠 Hybrid AI | Combines ML insights with Generative AI. |
| 🌦️ Contextual Care | Aims to incorporate environmental and weather information. |
| 🌿 Dynamic Recommendations | Provides context-based suggestions for watering, compost, fertilizers, and care. |
| 🗣️ Accessible Assistance | Designed to make plant-care guidance easier through voice and simple explanations. |

## 🧠 The Intelligence Behind Greeva

Greeva follows a multi-stage analysis pipeline:

**01 — SEE**

The user captures or uploads a plant image.

**02 — VERIFY**

The system checks whether the image contains a real plant rather than an artificial one.

**03 — IDENTIFY**

The plant species is identified using image-based machine learning.

**04 — UNDERSTAND**

Potential health conditions are evaluated using the available analysis models.

**05 — GUIDE**

Generative AI combines the available results and user context to create understandable care recommendations.

<escape>Image → Verification → Identification → Analysis → Personalized Guidance</escape>

## ⚙️ Technology Ecosystem

- **Mobile:** Android, Java, XML
- **Backend:** Python, FastAPI
- **Machine Learning:** TensorFlow, Keras, TensorFlow Lite
- **Model Architecture:** MobileNetV2
- **Generative AI:** Google Gemini API
- **Data Validation:** Pydantic
- **Local Storage:** Room Database
- **Deployment:** Render
- **Version Control:** GitHub

## 📁 Project Architecture

```text
Greeva/
└── PlantCareAI/
    ├── android-app/
    │   └── app/
    ├── backend/
    │   ├── main.py
    │   ├── requirements.txt
    │   └── .env.example
    ├── ml-training/
    │   ├── preprocess.py
    │   ├── train_real_artificial.py
    │   └── export_tflite.py
    ├── datasets/
    └── documentation/
```

## 🚀 Getting Started

### Requirements
- Python 3.11
- Android Studio
- JDK 17
- Git
- Google Gemini API key

### Clone the project

```bash
git clone https://github.com/AkulaGowriGeethika/Greeva.git
cd Greeva/PlantCareAI
```

### Start the backend

```bash
cd backend
python -m venv venv
```

Windows:

```bash
venv\Scripts\activate
```

Install dependencies:

```bash
pip install -r requirements.txt
```

Configure your `.env` file:

```env
GEMINI_API_KEY=your_api_key
CONFIDENCE_THRESHOLD=0.75
```

Run the server:

```bash
uvicorn main:app --reload
```

API documentation:

`http://127.0.0.1:8000/docs`

### Android Application

Open the `android-app` directory in Android Studio, configure the backend URL, sync Gradle, and build the application.

## 🔭 Beyond Plant Detection

Greeva's vision extends beyond a single image or diagnosis.

Future development aims to introduce:

- Regional-language plant-care conversations.
- Voice-guided assistance for farmers and beginners.
- Weather-responsive care recommendations.
- Plant growth and health history.
- More diverse plant and disease recognition models.
- Personalized care journeys for individual plants.

## 🌍 Our Mission

To make intelligent plant care accessible to everyone — transforming technology into a bridge between people and the plants they nurture.

---

## 💚 GREEVA

**See Beyond the Leaves. Understand the Life Within.**

*Because every plant deserves more than a guess.*

