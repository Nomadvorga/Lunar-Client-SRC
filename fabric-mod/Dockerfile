FROM eclipse-temurin:21.0.11_10-jdk-jammy AS builder
RUN apt-get update && apt-get install -y --no-install-recommends make \
    && rm -rf /var/lib/apt/lists/*
WORKDIR /workspace
ENV GRADLE_USER_HOME=/workspace/.gradle-user
COPY . .
# First pass downloads pinned dependencies; the second pass must work offline.
RUN sh ./gradlew --no-daemon build && make test
CMD ["make", "test"]

# A mod is deployed to a Fabric client, not run as a standalone server.
FROM scratch AS artifact
COPY --from=builder /workspace/build/libs/render-hud-0.2.3.jar /
