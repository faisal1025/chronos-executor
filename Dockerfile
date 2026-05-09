#---------------BUILD-----------------
FROM eclipse-temurin:17-jdk AS build
WORKDIR /Executor
COPY build.gradle settings.gradle ./
COPY gradlew ./
COPY gradle ./gradle
# 3️⃣ Give permission
RUN chmod +x gradlew
RUN ./gradlew dependencies --no-daemon
COPY src ./src
RUN ./gradlew build --no-daemon
#-------------RUN---------------------
FROM eclipse-temurin:17-jdk
WORKDIR /Executor
COPY --from=build /Executor/build/libs/*.jar executor.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "executor.jar"]
CMD ["--spring.profiles.active=prod"]
