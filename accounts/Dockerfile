FROM amazoncorretto:21-alpine3.22
LABEL "org.opencontainers.image.authors"="abhirup"
COPY  target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "accounts-0.0.1-SNAPSHOT.jar"]