# Étape 1 : Build avec Maven
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copier uniquement pom.xml pour télécharger les dépendances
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

# Variables d'environnement pour Hibernate + Flyway
ENV SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/taimpel_portage \
    SPRING_DATASOURCE_USERNAME=postgres \
    SPRING_DATASOURCE_PASSWORD=postgres \
    SPRING_JPA_HIBERNATE_DDL_AUTO=validate \
    SPRING_JPA_SHOW_SQL=true \
    SPRING_JPA_PROPERTIES_HIBERNATE_DIALECT=org.hibernate.dialect.PostgreSQLDialect

# Commande de lancement
ENTRYPOINT ["java","-jar","app.jar"]
