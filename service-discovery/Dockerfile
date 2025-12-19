# -------------------------------------------------
# 1️⃣ Builder – Maven + JDK, compile everything
# -------------------------------------------------
FROM maven:3.9.9-eclipse-temurin-21-alpine AS builder

# Tell Maven to use a local repo that survives layer reuse
ENV MAVEN_OPTS="-Dmaven.repo.local=/root/.m2"

WORKDIR /src

# ----------------------------------------------------------------
# 1️⃣ Copy only the pom hierarchy – this layer is cached until a
#    dependency or plugin changes.
# ----------------------------------------------------------------
# Copy parent/root POM
COPY pom.xml .

# Copy ALL module POMs (Maven requires all modules listed in parent POM to exist)
COPY service-discovery/pom.xml ./service-discovery/
COPY common-library/pom.xml ./common-library/
COPY tenant-core/pom.xml ./tenant-core/
COPY IdentityService/pom.xml ./IdentityService/
COPY Tenant-Management-Service/pom.xml ./Tenant-Management-Service/

# ----------------------------------------------------------------
# 2️⃣ Download dependencies first (separate layer for caching)
# ----------------------------------------------------------------
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B dependency:go-offline \
        -pl service-discovery -am

# ----------------------------------------------------------------
# 3️⃣ Copy the source for modules we actually need to build
# ----------------------------------------------------------------
COPY service-discovery/src ./service-discovery/src

# ----------------------------------------------------------------
# 4️⃣ Build everything
# ----------------------------------------------------------------
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -DskipTests clean install \
        -pl service-discovery -am

# -------------------------------------------------
# 2️⃣ Runtime – smallest possible JRE, copy only the jar
# -------------------------------------------------
FROM eclipse-temurin:21-jre-alpine AS runtime

# Optional: time‑zone data (helpful for log timestamps)
RUN apk add --no-cache tzdata

# Create a non‑root user (best practice for container security)
ARG USERNAME=appuser
ARG UID=10001
RUN addgroup -g ${UID} -S ${USERNAME} && \
    adduser -S -u ${UID} -G ${USERNAME} ${USERNAME}
USER ${USERNAME}

WORKDIR /app

# Copy the built JAR
COPY --from=builder --chown=${USERNAME}:${USERNAME} /src/service-discovery/target/*.jar app.jar

# Expose the default Spring Boot port
EXPOSE 8761

# Set the active Spring profile to "docker"
ENV SPRING_PROFILES_ACTIVE=docker

ENTRYPOINT ["java","-jar","/app/app.jar"]
