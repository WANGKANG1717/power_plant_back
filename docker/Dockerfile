FROM openjdk:17

COPY power_plant_back-0.0.1-SNAPSHOT.jar app.jar
COPY DataTestNew20240203.db DataTestNew20240203.db

CMD ["--server.port=4568"]

EXPOSE 4568

ENTRYPOINT ["java","-jar","app.jar"]
