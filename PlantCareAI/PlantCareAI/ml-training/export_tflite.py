"""Export trained Keras model to quantized TensorFlow Lite format."""
import sys
from pathlib import Path
import tensorflow as tf

def export(keras_path: str, out_tflite: str):
    model = tf.keras.models.load_model(keras_path)
    converter = tf.lite.TFLiteConverter.from_keras_model(model)
    converter.optimizations = [tf.lite.Optimize.DEFAULT]
    tflite_bytes = converter.convert()
    Path(out_tflite).parent.mkdir(parents=True, exist_ok=True)
    Path(out_tflite).write_bytes(tflite_bytes)
    print(f"Exported {out_tflite} ({len(tflite_bytes)} bytes)")

if __name__ == "__main__":
    if len(sys.argv) != 3:
        raise SystemExit("Usage: python export_tflite.py <model.keras> <output.tflite>")
    export(sys.argv[1], sys.argv[2])
