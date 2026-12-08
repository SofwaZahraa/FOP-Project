
FROM eclipse-temurin:26-jdk

RUN apt-get update && apt-get install -y ant

WORKDIR /app

COPY . .

RUN ant clean jar

EXPOSE 8080

CMD ["sh", "-c", "java -cp 'build/classes:dist/QuizMaker.jar:lib/*' quizmaker.Main"]
