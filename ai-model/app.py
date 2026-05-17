from flask import Flask, request, jsonify
from flask_cors import CORS

import tensorflow as tf
import numpy as np

from tensorflow.keras.preprocessing import image

import traceback

app = Flask(__name__)

CORS(app)

# LOAD TRAINED MODEL

model = tf.keras.models.load_model(
    "crop_disease_model.h5"
)

# CLASS NAMES

class_names = [

    "Pepper__bell___Bacterial_spot",
    "Pepper__bell___healthy",

    "Potato___Early_blight",
    "Potato___Late_blight",
    "Potato___healthy",

    "Tomato_Bacterial_spot",
    "Tomato_Early_blight",
    "Tomato_Late_blight",
    "Tomato_Leaf_Mold",
    "Tomato_Septoria_leaf_spot",
    "Tomato_Spider_mites_Two_spotted_spider_mite",
    "Tomato__Target_Spot",
    "Tomato__Tomato_YellowLeaf__Curl_Virus",
    "Tomato__Tomato_mosaic_virus",
    "Tomato_healthy"
]


@app.route('/predict', methods=['POST'])
def predict():

    try:

        if 'file' not in request.files:

            return jsonify({

                "prediction": "No file uploaded",

                "symptoms": "-",

                "solution": "-",

                "confidence": "0%"
            })

        file = request.files['file']

        file_path = "temp.jpg"

        file.save(file_path)

        # IMAGE PREPROCESSING

        img = image.load_img(

            file_path,

            target_size=(128, 128)
        )

        img_array = image.img_to_array(img)

        img_array = np.expand_dims(
            img_array,
            axis=0
        )

        img_array = img_array / 255.0

        # PREDICTION

        prediction = model.predict(img_array)

        predicted_index = np.argmax(prediction)

        predicted_class = class_names[predicted_index]

        confidence = round(
            float(np.max(prediction)) * 100,
            2
        )

        # RESPONSE

        return jsonify({

            "prediction": predicted_class,

            "symptoms":
                "Leaf infection symptoms detected",

            "solution":
                "Use recommended fungicide and monitor crop",

            "confidence":
                str(confidence) + "%"
        })

    except Exception as e:

        print("ERROR:")
        traceback.print_exc()

        return jsonify({

            "prediction": "Error occurred",

            "symptoms": "-",

            "solution": "-",

            "confidence": "0%"
        })


if __name__ == '__main__':

    app.run(port=5000)