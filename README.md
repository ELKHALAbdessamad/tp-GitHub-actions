# RoomBook API

Système de réservation de salles développé dans le cadre du TP "Automatiser le pipeline CI/CD".

## Description

RoomBook API est une application Java permettant de gérer les réservations de salles. Le système empêche les chevauchements de réservations pour une même salle.

## Prérequis

- Java 17
- Maven 3.9.9+
- Git

## Compilation et tests

```bash
# Compilation
mvn compile

# Exécution des tests
mvn test

# Package (compile + test + JAR)
mvn package

# Tests avec couverture JaCoCo
mvn clean verify

# Nettoyage
mvn clean
```

## Exécution

```bash
java -jar target/roombook-api-1.0.0-SNAPSHOT.jar
```

## Utilisation du Maven Wrapper

```bash
./mvnw clean verify
```

## Rapports

- **Tests** : `target/surefire-reports/`
- **Couverture JaCoCo** : `target/site/jacoco/index.html`

## Architecture

```
ma.insea.roombook
├── App.java                          # Point d'entrée
├── Salle.java                        # Entité Salle
├── Reservation.java                  # Entité Réservation
├── ReservationRefuseeException.java  # Exception métier
└── ServiceReservation.java           # Service de gestion
```

## Règles métier

1. Une salle est identifiée par un numéro unique
2. Une réservation concerne une salle, une date et un créneau horaire
3. Deux réservations ne peuvent pas se chevaucher sur la même salle et la même date
4. Deux créneaux qui se suivent exactement sont acceptés (fin de l'un = début de l'autre)
5. L'heure de fin doit être strictement après l'heure de début

## CI/CD

Ce projet utilise :
- **Azure Pipelines** pour l'intégration continue
- **GitHub Actions** (workflow complémentaire)
- **Docker** pour la conteneurisation

## Auteur

Projet réalisé dans le cadre du TP DevOps - INSEA
