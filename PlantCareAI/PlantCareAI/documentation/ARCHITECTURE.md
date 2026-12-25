# PlantCare AI Hybrid Architecture

1. **Image Quality Validation**: Brightness, sharpness, and framing checks before inference.
2. **Stage 1 — Real vs. Artificial Gate**: Runs `real_artificial.tflite` (or vision backend) first. Halts biological disease diagnosis if artificial or below configurable confidence threshold (default 75%).
3. **Stage 2 — Plant Species Identification**: Predicts common/scientific name and confidence. Returns unknown/low-confidence for unsupported species.
4. **Stage 3 — Plant Disease Detection**: Healthy vs. affected classification with symptoms and next checks. Never diagnoses nutrient deficiency from leaf color alone.
5. **Stage 4 — Hybrid AI Care Engine**: Combines ML results, user form inputs, verified botanical knowledge base, and live Open-Meteo weather into personalized recommendations.
