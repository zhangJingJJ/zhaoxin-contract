FROM eclipse-temurin:11-jre

LABEL maintainer="Lion Li"

RUN mkdir -p /ruoyi/server
RUN mkdir -p /ruoyi/server/logs
RUN mkdir -p /ruoyi/server/temp

WORKDIR /ruoyi/server

EXPOSE 8080

COPY ./target/zxcm-admin.jar ./app.jar

ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]
