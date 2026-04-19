FROM eclipse-temurin:17

WORKDIR /app
COPY . .

RUN javac --release 17 -cp "lib/*" -d bin src/*.java

CMD ["java", "-cp", "bin:lib/*", "StudentResultSystem"]