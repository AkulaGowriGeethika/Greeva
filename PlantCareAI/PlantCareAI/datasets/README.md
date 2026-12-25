# Dataset Preparation Guide

Organize each training dataset into `train/`, `val/`, and `test/` directories (70/15/15 stratified split):

1. `datasets/real_vs_artificial/` — folders: `ARTIFICIAL_PLANT/` (plastic, silk, faux potted leaves & flowers) and `REAL_PLANT/` (healthy/diseased living leaves under varied light).
2. `datasets/plant_species/` — one folder per supported species in `class_mapping.json`.
3. `datasets/plant_disease/` — one folder per supported healthy/disease class in `class_mapping.json`.

Verify there is no data leakage between train, val, and test splits, and evaluate with `precision`, `recall`, `F1-score`, and confusion matrix before deploying `.tflite` files to Android.
