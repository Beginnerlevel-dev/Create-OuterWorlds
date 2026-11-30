#!/bin/bash

./gradlew runData && ./gradlew jar

rm -rf "/home/beginnerleveldev/.local/share/PrismLauncher/instances/Mod Testing Neoforge 1.21.1/minecraft/mods/create_outerworlds-*.jar"

mv ./build/libs/* "/home/beginnerleveldev/.local/share/PrismLauncher/instances/Mod Testing Neoforge 1.21.1/minecraft/mods/" 
