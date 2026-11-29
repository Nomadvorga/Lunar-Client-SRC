FROM eclipse-temurin:21.0.11_10-jdk-jammy
WORKDIR /workspace
COPY src/client/java/dev/renderhud/client/web/ src/client/java/dev/renderhud/client/web/
COPY tools/web-runtime/BackendChecks.java tools/web-runtime/CheckRuntime.java tools/web-runtime/ExtractRuntime.java tools/web-runtime/
RUN java tools/web-runtime/CheckRuntime.java
CMD ["java", "tools/web-runtime/CheckRuntime.java"]
