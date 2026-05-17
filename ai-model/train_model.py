import tensorflow as tf

from tensorflow.keras.preprocessing.image import ImageDataGenerator

from tensorflow.keras.models import Sequential

from tensorflow.keras.layers import (
    Conv2D,
    MaxPooling2D,
    Flatten,
    Dense
)

# DATASET PATH

dataset_path = "../dataset/PlantVillage"

# IMAGE PREPROCESSING

train_datagen = ImageDataGenerator(

    rescale=1./255,

    validation_split=0.2
)

train_generator = train_datagen.flow_from_directory(

    dataset_path,

    target_size=(128, 128),

    batch_size=32,

    class_mode='categorical',

    subset='training'
)

validation_generator = train_datagen.flow_from_directory(

    dataset_path,

    target_size=(128, 128),

    batch_size=32,

    class_mode='categorical',

    subset='validation'
)

# CNN MODEL

model = Sequential()

model.add(

    Conv2D(
        32,
        (3,3),
        activation='relu',
        input_shape=(128,128,3)
    )
)

model.add(MaxPooling2D(pool_size=(2,2)))

model.add(

    Conv2D(
        64,
        (3,3),
        activation='relu'
    )
)

model.add(MaxPooling2D(pool_size=(2,2)))

model.add(Flatten())

model.add(

    Dense(
        128,
        activation='relu'
    )
)

model.add(

    Dense(
        train_generator.num_classes,
        activation='softmax'
    )
)

# COMPILE MODEL

model.compile(

    optimizer='adam',

    loss='categorical_crossentropy',

    metrics=['accuracy']
)

# TRAIN MODEL

model.fit(

    train_generator,

    validation_data=validation_generator,

    epochs=5
)

# SAVE MODEL

model.save("crop_disease_model.h5")

print("MODEL TRAINED SUCCESSFULLY")