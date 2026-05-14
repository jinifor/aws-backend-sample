FROM amazoncorretto:21-alpine
WORKDIR /app

RUN apk add --no-cache tzdata
ENV TZ=Asia/Seoul

COPY build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

# docker build -t gaia3d-awssmpl-dev-api .
# docker run -d --name aws-backend-sample -p 8080:8080 aws-backend-sample:latest
# docker logs -f aws-backend-sample
# curl http://localhost:8080/actuator/health
