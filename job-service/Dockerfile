#FROM maven:3.9.9-ibm-semeru-17-focal AS BUILDER
#WORKDIR /build
#COPY src src
#COPY pom.xml pom.xml
#RUN mvn clean package

FROM bellsoft/liberica-openjdk-alpine:17-cds-aarch64
WORKDIR /usr/share/app
#COPY --from=BUILDER /build/target/*.jar app.jar
EXPOSE 8080
COPY target/*.jar app.jar
CMD ["java", "-jar", "app.jar"]