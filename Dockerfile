FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app
# Copia os arquivos de configuração do Maven
COPY pom.xml .

# Baixa as dependências antes de copiar o código
RUN mvn dependency:go-offline

# Copia o código-fonte
COPY src ./src

# Compila e gera o JAR
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre AS runtime

WORKDIR /app

# Copia somente o JAR gerado na etapa anterior
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
