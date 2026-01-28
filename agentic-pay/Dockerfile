
# ---------- Build stage ----------
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /build

# Copy just the pom from the subfolder to warm dependencies
COPY agentic-pay/pom.xml ./pom.xml
RUN mvn -B -DskipTests dependency:go-offline

# Copy the source tree from the subfolder and build
COPY agentic-pay/src ./src
RUN mvn -B -DskipTests package

# ---------- Run stage ----------
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /build/target/*.jar app.jar

ENV PORT=8080
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT} -jar app.jar"]
