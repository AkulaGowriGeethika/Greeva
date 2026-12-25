package com.plantcare.ai.ml;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import org.tensorflow.lite.Interpreter;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/**
 * Sequential Hybrid ML Pipeline:
 *   1. Executes real_artificial.tflite FIRST.
 *   2. If ARTIFICIAL_PLANT or confidence < threshold, biological diagnosis is halted.
 *   3. Only REAL_PLANT proceeds to plant_species.tflite and plant_disease.tflite.
 *
 * NOTE: Copy trained .tflite models into app/src/main/assets/models/ before running inference.
 * Do NOT fabricate model weights.
 */
public class PlantClassifierPipeline {
    private static final int INPUT_SIZE = 224;
    private static final float CONFIDENCE_THRESHOLD = 0.75f;

    private Interpreter realArtificialModel;
    private Interpreter speciesModel;
    private Interpreter diseaseModel;

    public static class StageOneResult {
        public final String label; // REAL_PLANT | ARTIFICIAL_PLANT | LOW_CONFIDENCE | MODEL_NOT_READY
        public final float confidence;
        public final String message;

        public StageOneResult(String label, float confidence, String message) {
            this.label = label;
            this.confidence = confidence;
            this.message = message;
        }
    }

    public PlantClassifierPipeline(Context context) {
        this.realArtificialModel = tryLoadModel(context, "models/real_artificial.tflite");
        this.speciesModel = tryLoadModel(context, "models/plant_species.tflite");
        this.diseaseModel = tryLoadModel(context, "models/plant_disease.tflite");
    }

    private Interpreter tryLoadModel(Context context, String assetPath) {
        try {
            AssetFileDescriptor fd = context.getAssets().openFd(assetPath);
            FileInputStream in = new FileInputStream(fd.getFileDescriptor());
            FileChannel channel = in.getChannel();
            MappedByteBuffer buffer = channel.map(
                    FileChannel.MapMode.READ_ONLY, fd.getStartOffset(), fd.getDeclaredLength());
            return new Interpreter(buffer);
        } catch (IOException e) {
            return null; // Model weights not yet bundled — report MODEL_NOT_READY honestly
        }
    }

    public StageOneResult classifyRealOrArtificial(Bitmap bitmap) {
        if (realArtificialModel == null) {
            return new StageOneResult(
                    "MODEL_NOT_READY", 0f,
                    "On-device model real_artificial.tflite is not installed yet. Run ml-training scripts and copy the exported model into assets/models/.");
        }
        ByteBuffer input = preprocessToFloatBuffer(bitmap);
        float[][] output = new float[1][2]; // [ARTIFICIAL_PLANT, REAL_PLANT]
        realArtificialModel.run(input, output);

        float artificialProb = output[0][0];
        float realProb = output[0][1];
        boolean isReal = realProb >= artificialProb;
        float topConfidence = isReal ? realProb : artificialProb;

        if (topConfidence < CONFIDENCE_THRESHOLD) {
            return new StageOneResult(
                    "LOW_CONFIDENCE", topConfidence,
                    "We couldn't confidently determine whether this is a real or artificial plant. Please capture another image with better lighting and a clearer view.");
        }
        if (!isReal) {
            return new StageOneResult(
                    "ARTIFICIAL_PLANT", topConfidence,
                    "This appears to be an artificial plant. Plant species identification, disease detection and biological care recommendations are not applicable.");
        }
        return new StageOneResult("REAL_PLANT", topConfidence, "Real living plant confirmed.");
    }

    private ByteBuffer preprocessToFloatBuffer(Bitmap bitmap) {
        // Matches MobileNetV2 preprocess_input: [-1, 1] normalization at 224x224
        Bitmap resized = Bitmap.createScaledBitmap(bitmap, INPUT_SIZE, INPUT_SIZE, true);
        ByteBuffer buffer = ByteBuffer.allocateDirect(4 * INPUT_SIZE * INPUT_SIZE * 3);
        buffer.order(ByteOrder.nativeOrder());
        int[] pixels = new int[INPUT_SIZE * INPUT_SIZE];
        resized.getPixels(pixels, 0, INPUT_SIZE, 0, 0, INPUT_SIZE, INPUT_SIZE);
        for (int pixel : pixels) {
            float r = (((pixel >> 16) & 0xFF) / 127.5f) - 1.0f;
            float g = (((pixel >> 8) & 0xFF) / 127.5f) - 1.0f;
            float b = ((pixel & 0xFF) / 127.5f) - 1.0f;
            buffer.putFloat(r);
            buffer.putFloat(g);
            buffer.putFloat(b);
        }
        return buffer;
    }

    public boolean areModelsReady() {
        return realArtificialModel != null && speciesModel != null && diseaseModel != null;
    }
}
