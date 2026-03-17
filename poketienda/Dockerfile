# Usamos Eclipse Temurin (Java 21 - versión LTS)
FROM eclipse-temurin:21-jdk-alpine
# Directorio de trabajo dentro del contenedor
WORKDIR /app
# Copiamos el archivo JAR (generado con Maven)
COPY target/poketienda-*.jar app.jar
# Puerto que usa la app
EXPOSE 8080
# Comando para ejecutar la app
ENTRYPOINT ["java", "-jar", "app.jar"]