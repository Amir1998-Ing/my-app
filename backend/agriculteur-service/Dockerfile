# Étape 1 : Build avec Maven
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copier les fichiers de configuration Maven
COPY pom.xml .
# Télécharger les dépendances (cache)
RUN mvn dependency:go-offline -B

# Copier le code source
COPY src ./src

# Build de l'application
RUN mvn clean package -DskipTests

# Étape 2 : Image d'exécution
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Installer curl pour health checks
RUN apk add --no-cache curl

# Copier le JAR depuis l'étape de build
COPY --from=build /app/target/*.jar app.jar

# Créer un utilisateur non-root pour la sécurité
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

# Exposer le port
EXPOSE 8089

# Commande de démarrage avec variables d'environnement
ENTRYPOINT ["java", "-jar", "/app/app.jar"]