# Commandes Utilisées - TP CI/CD

Ce document liste toutes les commandes exécutées réellement durant le TP.

## Configuration de l'environnement

```bash
# Vérification de Java
java -version

# Lister les versions Java disponibles
/usr/libexec/java_home -V

# Configurer Java 17 pour la session
export JAVA_HOME=$(/usr/libexec/java_home -v 17)

# Vérifier Maven
mvn -version

# Vérifier Git
git --version
```

## Exercice 2 : Cycle de vie Maven

```bash
# Compilation
mvn compile

# Exécution des tests
mvn test

# Package (compile + test + JAR)
mvn package

# Exécution du JAR
java -jar target/roombook-api-1.0.0-SNAPSHOT.jar

# Nettoyage
mvn clean
```

## Exercice 3 : Provoquer un échec

```bash
# Tester avec le bug
mvn test

# Vérifier que package échoue
mvn package

# Après correction, retester
mvn clean test
```

## Exercice 4 : Gestion des dépendances

```bash
# Afficher l'arbre des dépendances
mvn dependency:tree

# Filtrer pour voir JUnit
mvn dependency:tree | grep -A30 "junit-jupiter"

# Retester avec AssertJ
mvn clean test
```

## Exercice 5 : Couverture JaCoCo

```bash
# Générer les rapports JaCoCo
mvn clean verify

# Vérifier la présence des rapports
ls -la target/site/jacoco/

# Ouvrir le rapport HTML dans le navigateur
open target/site/jacoco/index.html
```

## Exercice 6 : Maven Wrapper

```bash
# Générer le Maven Wrapper 3.9.9
mvn wrapper:wrapper -Dmaven=3.9.9

# Rendre exécutable (déjà fait automatiquement)
chmod +x mvnw

# Vérifier la version
./mvnw -v

# Tester avec clean verify
./mvnw clean verify
```

## Exercice 7 : Versionnement Git

```bash
# Initialiser le dépôt Git
git init

# Renommer la branche en main
git branch -M main

# Vérifier le statut
git status

# Ajouter tous les fichiers
git add .

# Créer le commit initial
git commit -m "Initial commit - RoomBook API v1.0.0

- Structure du projet Maven avec Java 17
- Modèle métier : Salle, Reservation, ServiceReservation
- 11 tests unitaires (JUnit 5 + AssertJ)
- Couverture JaCoCo configurée
- Maven Wrapper 3.9.9
- Dockerfile multi-stage
- Configuration .gitignore et .dockerignore"

# Vérifier l'historique
git log --oneline

# Ajouter le remote Azure DevOps
git remote add origin <URL_AZURE_REPOS>

# Pousser sur Azure DevOps
git push -u origin main
```

## Commandes Azure DevOps (à venir)

```bash
# Configuration du remote
git remote add origin https://dev.azure.com/[organisation]/[projet]/_git/roombook-api

# Push initial
git push -u origin main

# Créer une branche
git checkout -b fix/chevauchement

# Pousser une branche
git push -u origin fix/chevauchement
```

## Exercice 13 : Docker (bonus)

```bash
# Construire l'image Docker
docker build -t roombook-api:latest .

# Tester l'image localement
docker run --rm roombook-api:latest

# Tag pour Docker Hub
docker tag roombook-api:latest [username]/roombook-api:latest

# Push vers Docker Hub
docker push [username]/roombook-api:latest
```

## Notes importantes

- Toutes les commandes Maven utilisent Java 17 via `JAVA_HOME`
- Les tests passent tous : 11/11 tests réussis
- Couverture JaCoCo : ~55% instructions, ~63% branches
- Maven Wrapper permet d'utiliser `./mvnw` au lieu de `mvn`
- Le fichier `.gitignore` exclut `target/` et les secrets
