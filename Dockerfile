# imagen base con java 21
FROM eclipse-temurin:21-jdk-alpine

# directorio de trabajo
WORKDIR /app

# copia del proyecto
COPY . .

# permisos al wrapper de Maven
RUN chmod +x mvnw

# compila el proyecto
RUN ./mvnw clean package -DskipTests

# puerto de sb
EXPOSE 8080

# ejecuta el jar generado
CMD ["java", "-jar", "target/unidad4ej6-0.0.1-SNAPSHOT.jar"]