#!/bin/bash

echo "Building the project..."
./gradlew build

if [ $? -eq 0 ]; then
    echo "Build successful! Starting the game..."
    ./gradlew run --console=plain
else
    echo "Build failed. Please check the errors above."
    exit 1
fi
