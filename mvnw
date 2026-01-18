#!/usr/bin/env sh
# Maven Wrapper script (generated)
# This script forwards to the Maven Wrapper JAR.
# It expects the JAR at .mvn/wrapper/maven-wrapper.jar
# For simplicity, this placeholder just calls mvn if available.
if [ -x "$(command -v mvn)" ]; then
  exec mvn "$@"
else
  echo "Maven not found. Please install Maven or use the Maven wrapper JAR."
  exit 1
fi
