# RoomBook API

Système de réservation de salles développé dans le cadre du TP "Automatiser le pipeline CI/CD".

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen)](.)
[![Coverage](https://img.shields.io/badge/coverage-55%25-yellow)](.)
[![Tests](https://img.shields.io/badge/tests-11%2F11-brightgreen)](.)
[![Java](https://img.shields.io/badge/Java-17-orange)](.)
[![Maven](https://img.shields.io/badge/Maven-3.9.9-blue)](.)

## 📋 Description

RoomBook API est une application Java permettant de gérer les réservations de salles. Le système empêche les chevauchements de réservations pour une même salle.

## 📊 Statut du TP

**Avancement** : 70% (7/13 exercices terminés)

| Partie | Statut | Détails |
|--------|--------|---------|
| Exercices 1-6 | ✅ Terminé | Build local, tests, JaCoCo, Maven Wrapper |
| Exercice 7 | 🔄 70% | Git OK, Azure DevOps en attente |
| Exercices 8-13 | ⏳ Préparés | Pipelines prêts, besoin accès Azure |

Voir [`docs/STATUT_FINAL.md`](docs/STATUT_FINAL.md) pour le détail complet.

## 📚 Documentation

- **[STATUT_FINAL.md](docs/STATUT_FINAL.md)** - Vue d'ensemble et tableau récapitulatif
- **[RAPPORT_TP.md](docs/RAPPORT_TP.md)** - Rapport complet avec réponses aux questions
- **[TP_PROGRESS.md](docs/TP_PROGRESS.md)** - Suivi détaillé de progression
- **[COMMANDES.md](docs/COMMANDES.md)** - Référence de toutes les commandes
- **[Pipelines](docs/pipelines/)** - 4 versions Azure Pipelines prêtes

## Prérequis

- Java 17
- Maven 3.9.9+
- Git

## 🧪 Tests et Couverture

### Résultats des tests

```bash
./mvnw test
```

**Résultat** : ✅ 11/11 tests passent (100%)
- SalleTest : 4 tests
- ServiceReservationTest : 7 tests

### Couverture JaCoCo

```bash
./mvnw clean verify
```

**Couverture globale** :
- Instructions : 54.8%
- Branches : 63.0%
- Lignes : 60.5%

Rapports : `target/site/jacoco/index.html`

## 🏗️ Build et Exécution

## 🏗️ Build et Exécution

### Avec Maven local

```bash
# Compilation
mvn compile

# Tests
mvn test

# Package complet
mvn package

# Tests avec couverture
mvn clean verify
```

### Avec Maven Wrapper (recommandé)

```bash
# Compilation
./mvnw compile

# Tests
./mvnw test

# Package complet
./mvnw package

# Tests avec couverture
./mvnw clean verify
```

### Exécution de l'application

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
