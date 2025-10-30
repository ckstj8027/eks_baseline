# Java 11 버전을 베이스 이미지로 사용합니다.
FROM eclipse-temurin:11-jdk-focal

# JAR_FILE 변수를 선언합니다. (이제는 빌드 시 덮어쓸 필요가 없습니다)
ARG JAR_FILE=build/libs/*.jar

# 작업 디렉토리를 /app으로 설정합니다.
WORKDIR /app

# 빌드된 JAR 파일을 컨테이너의 /app/app.jar로 복사합니다.
# 이제 버전이 바뀌어도 항상 *.jar 패턴에 맞는 파일 1개를 찾아 복사합니다.
COPY ${JAR_FILE} app.jar

# 애플리케이션이 8080 포트를 사용함을 명시합니다.
EXPOSE 8080

# 컨테이너가 시작될 때 JAR 파일을 실행합니다.
ENTRYPOINT ["java","-jar","/app/app.jar"]
