#!/usr/bin/env bash

./gradlew assemble && java -XstartOnFirstThread -jar ./build/libs/JavaGame-1.0-SNAPSHOT.jar
