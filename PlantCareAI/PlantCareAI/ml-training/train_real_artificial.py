"""Train Model 1: Binary Real vs. Artificial Plant Classifier (MobileNetV2 Transfer Learning)."""
import json
from pathlib import Path
import tensorflow as tf
from tensorflow.keras import layers, models
from preprocess import IMG_SIZE, preprocess_image

DATA_DIR = Path("../datasets/real_vs_artificial")
OUT_DIR = Path("./artifacts/real_artificial")
OUT_DIR.mkdir(parents=True, exist_ok=True)
BATCH_SIZE = 32
EPOCHS = 12

def main():
    if not (DATA_DIR / "train").exists():
        raise SystemExit(f"Dataset missing at {DATA_DIR / 'train'}. See datasets/README.md.")

    train_ds = tf.keras.utils.image_dataset_from_directory(
        DATA_DIR / "train", image_size=IMG_SIZE, batch_size=BATCH_SIZE, label_mode="categorical"
    )
    val_ds = tf.keras.utils.image_dataset_from_directory(
        DATA_DIR / "val", image_size=IMG_SIZE, batch_size=BATCH_SIZE, label_mode="categorical"
    )
    class_names = train_ds.class_names
    (OUT_DIR / "labels.json").write_text(json.dumps(class_names, indent=2))

    aug = tf.keras.Sequential([
        layers.RandomFlip("horizontal"),
        layers.RandomRotation(0.15),
        layers.RandomZoom(0.15),
        layers.RandomBrightness(0.2),
        layers.RandomContrast(0.2),
    ])

    train_ds = train_ds.map(lambda x, y: (preprocess_image(aug(x)), y)).prefetch(tf.data.AUTOTUNE)
    val_ds = val_ds.map(lambda x, y: (preprocess_image(x), y)).prefetch(tf.data.AUTOTUNE)

    base = tf.keras.applications.MobileNetV2(
        input_shape=(*IMG_SIZE, 3), include_top=False, weights="imagenet"
    )
    base.trainable = False

    model = models.Sequential([
        base,
        layers.GlobalAveragePooling2D(),
        layers.Dropout(0.3),
        layers.Dense(len(class_names), activation="softmax"),
    ])
    model.compile(optimizer="adam", loss="categorical_crossentropy", metrics=["accuracy"])
    model.fit(train_ds, validation_data=val_ds, epochs=EPOCHS)
    model.save(OUT_DIR / "model.keras")
    print(f"Saved model to {OUT_DIR / 'model.keras'} with classes: {class_names}")

if __name__ == "__main__":
    main()
