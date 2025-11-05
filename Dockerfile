# Estágio 1: Buildar o projeto com Maven
FROM maven:3.8-openjdk-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Estágio 2: Criar a imagem final
FROM openjdk:17-slim
WORKDIR /app
# Copiar o .jar do estágio de build
COPY --from=build /app/target/*.jar app.jar
# Expor a porta que o Spring usa
EXPOSE 8080
# Comando para rodar a aplicação
ENTRYPOINT ["java", "-jar", "app.jar"]