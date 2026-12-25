"""PlantCare AI FastAPI Backend."""
import os
from typing import List, Optional
from dotenv import load_dotenv
from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field

load_dotenv()

app = FastAPI(title="PlantCare AI API", version="1.0.0")


class WeatherContext(BaseModel):
    temperature_c: Optional[float] = None
    relative_humidity: Optional[float] = None
    precipitation_mm: Optional[float] = None
    rain_probability: Optional[float] = None
    condition: Optional[str] = None


class RecommendationRequest(BaseModel):
    real_artificial_result: str
    real_artificial_confidence: float = Field(..., ge=0.0, le=1.0)
    plant_species: Optional[str] = None
    species_confidence: Optional[float] = Field(None, ge=0.0, le=1.0)
    disease_result: Optional[str] = None
    disease_confidence: Optional[float] = Field(None, ge=0.0, le=1.0)
    soil_type: Optional[str] = None
    watering_frequency: Optional[str] = None
    sunlight: Optional[str] = None
    growth_stage: Optional[str] = None
    symptoms: List[str] = Field(default_factory=list)
    user_observations: Optional[str] = None
    weather: Optional[WeatherContext] = None


class FeedbackRequest(BaseModel):
    scan_id: str
    helpful: bool
    note: Optional[str] = None


@app.get("/health")
def health():
    return {
        "status": "ok",
        "ai_configured": bool(os.getenv("GEMINI_API_KEY")),
        "confidence_threshold": float(os.getenv("CONFIDENCE_THRESHOLD", "0.75")),
    }


@app.post("/recommend")
def recommend(payload: RecommendationRequest):
    if payload.real_artificial_result == "ARTIFICIAL_PLANT":
        raise HTTPException(
            status_code=400,
            detail="Biological recommendations are disabled for artificial plants."
        )
    if payload.real_artificial_confidence < float(os.getenv("CONFIDENCE_THRESHOLD", "0.75")):
        raise HTTPException(
            status_code=422,
            detail="Low confidence in real vs. artificial classification. Capture a clearer image."
        )
    if not os.getenv("GEMINI_API_KEY"):
        raise HTTPException(
            status_code=503,
            detail="GEMINI_API_KEY is not configured in backend/.env."
        )
    return {
        "status": "ready",
        "message": "Connect google-genai client in recommendation_engine.py to generate dynamic care plans.",
        "plant_species": payload.plant_species,
        "disease_result": payload.disease_result,
    }


@app.post("/plant/identify")
def identify_plant():
    return {"status": "not_configured", "detail": "Supply trained species model or Vision provider."}


@app.post("/plant/analyse")
def analyse_plant():
    return {"status": "not_configured", "detail": "Run real/artificial gate before calling disease detection."}


@app.get("/plant/{plant_id}")
def get_plant(plant_id: str):
    raise HTTPException(status_code=404, detail=f"Plant {plant_id} not stored in stateless API template.")


@app.post("/feedback")
def submit_feedback(payload: FeedbackRequest):
    return {"received": True, "scan_id": payload.scan_id}
