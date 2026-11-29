.PHONY: setup test build run

setup:
	sh ./gradlew --no-daemon build verifyDistribution

# Offline after setup, using only project-local cached artifacts.
test:
	sh ./gradlew --offline --no-daemon clean check build verifyDistribution

build:
	sh ./gradlew --offline --no-daemon build verifyDistribution

run:
	sh ./gradlew --no-daemon runClient
