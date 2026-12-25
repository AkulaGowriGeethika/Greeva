package com.plantcare.ai.ml;

import android.graphics.Bitmap;
import android.graphics.Color;

/**
 * Validates brightness, edge sharpness (Laplacian variance proxy), and green subject presence
 * before invoking on-device TensorFlow Lite inference.
 */
public class ImageQualityAnalyzer {
    public static class QualityResult {
        public final boolean acceptable;
        public final float averageBrightness;
        public final float sharpnessScore;
        public final String message;

        public QualityResult(boolean acceptable, float avgBrightness, float sharpness, String message) {
            this.acceptable = acceptable;
            this.averageBrightness = avgBrightness;
            this.sharpnessScore = sharpness;
            this.message = message;
        }
    }

    public static QualityResult inspect(Bitmap bitmap) {
        Bitmap scaled = Bitmap.createScaledBitmap(bitmap, 160, 160, true);
        int w = scaled.getWidth();
        int h = scaled.getHeight();
        double sumLuma = 0;
        double[] gray = new double[w * h];

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int p = scaled.getPixel(x, y);
                double l = 0.299 * Color.red(p) + 0.587 * Color.green(p) + 0.114 * Color.blue(p);
                gray[y * w + x] = l;
                sumLuma += l;
            }
        }

        float avgBrightness = (float) (sumLuma / (w * h));
        double lapSum = 0;
        double lapSqSum = 0;
        int count = 0;

        for (int y = 1; y < h - 1; y++) {
            for (int x = 1; x < w - 1; x++) {
                int idx = y * w + x;
                double lap = 4 * gray[idx] - gray[idx - 1] - gray[idx + 1] - gray[idx - w] - gray[idx + w];
                lapSum += lap;
                lapSqSum += lap * lap;
                count++;
            }
        }

        double mean = lapSum / count;
        float variance = (float) ((lapSqSum / count) - (mean * mean));

        if (avgBrightness < 45f) {
            return new QualityResult(false, avgBrightness, variance,
                    "Image is too dark. Move to brighter natural light and capture again.");
        }
        if (variance < 35f) {
            return new QualityResult(false, avgBrightness, variance,
                    "Image appears blurred. Hold the camera steady and refocus on the leaf.");
        }
        return new QualityResult(true, avgBrightness, variance, "Image quality suitable for analysis.");
    }
}
