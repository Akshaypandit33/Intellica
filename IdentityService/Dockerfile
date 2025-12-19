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
COPY IdentityService/pom.xml ./IdentityService/
COPY common-library/pom.xml ./common-library/
COPY tenant-core/pom.xml ./tenant-core/
COPY service-discovery/pom.xml ./service-discovery/
COPY Tenant-Management-Service/pom.xml ./Tenant-Management-Service/

#COPY authService/pom.xml ./authService/

# ----------------------------------------------------------------
# 2️⃣ Download dependencies first (separate layer for caching)
# ----------------------------------------------------------------
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B dependency:go-offline \
        -pl IdentityService,common-library,tenant-core -am

# ----------------------------------------------------------------
# 3️⃣ Copy the source for modules we actually need to build
# ----------------------------------------------------------------
COPY IdentityService/src ./IdentityService/src
COPY common-library/src ./common-library/src
COPY tenant-core/src ./tenant-core/src

# ----------------------------------------------------------------
# 4️⃣ Build everything and install shared modules to local Maven repo
# ----------------------------------------------------------------
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -DskipTests clean install \
        -pl IdentityService,common-library,tenant-core -am

# -------------------------------------------------
# 2️⃣ Runtime – smallest possible JRE, copy only the jar
# -------------------------------------------------
FROM eclipse-temurin:21-jre-alpine AS runtime

# Optional: time‑zone data (helpful for log timestamps)
RUN apk add --no-cache tzdata

# Run as a non‑root user (security best‑practice)
ARG USERNAME=appuser
ARG UID=10001
RUN addgroup -S ${USERNAME} -g ${UID} && \
    adduser -S -G ${USERNAME} -u ${UID} ${USERNAME}

WORKDIR /app

# The JAR Maven produced ends up in <module>/target/*.jar
COPY --from=builder --chown=${USERNAME}:${USERNAME} /src/IdentityService/target/*.jar app.jar

# Switch to non-root user
USER ${USERNAME}

# Expose the HTTP port the service listens on
EXPOSE 8082

# Choose the Spring profile that is appropriate for Docker containers
ENV SPRING_PROFILES_ACTIVE=docker

ENTRYPOINT ["java","-jar","/app/app.jar"]