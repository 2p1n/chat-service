FROM openjdk:21
ADD target/demogigachat.jar demogigachat.jar
ENTRYPOINT ["java", "-jar", "demogigachat.jar"]