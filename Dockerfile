# Étape 1 : Build avec Maven
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copier uniquement pom.xml d'abord pour télécharger les dépendances
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code source
COPY src ./src

# Compiler et packager le projet
RUN mvn clean package -DskipTests

# Étape 2 : Exécution avec JDK
FROM eclipse-temurin:17-jdk
WORKDIR /app

# Copier le jar généré depuis l'étape build
COPY --from=build /app/target/*.jar app.jar

# Exposer le port du backend
EXPOSE 8080

# Commande de lancement
ENTRYPOINT ["java","-jar","app.jar"]

