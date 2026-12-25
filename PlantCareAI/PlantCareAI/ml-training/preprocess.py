"""Shared preprocessing matching Android PlantClassifierPipeline.java exactly."""
import tensorflow as tf

IMG_SIZE = (224, 224)

def preprocess_image(image, label=None):
    image = tf.image.resize(image, IMG_SIZE)
    image = (tf.cast(image, tf.float32) / 127.5) - 1.0  # MobileNetV2 [-1, 1]
    if label is not None:
        return image, label
    return image
