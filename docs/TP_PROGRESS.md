# Suivi de Progression - TP Pipeline CI/CD

## Vue d'ensemble

| Exercice | Statut | Avancement | Remarques |
|----------|--------|------------|-----------|
| Ex 1 : Environnement | ✅ Terminé | 100% | Java 17, Maven 3.9.11, Git 2.52 |
| Ex 2 : Cycle Maven | ✅ Terminé | 100% | compile, test, package, clean OK |
| Ex 3 : Échec volontaire | ✅ Terminé | 100% | Bug chevauche() testé et corrigé |
| Ex 4 : Dépendances | ✅ Terminé | 100% | AssertJ ajouté, 7 deps transitives JUnit |
| Ex 5 : JaCoCo | ✅ Terminé | 100% | Couverture ~55% instructions |
| Ex 6 : Maven Wrapper | ✅ Terminé | 100% | v3.9.9 fonctionnel |
| Ex 7 : Git/Azure | 🔄 En cours | 70% | Git initialisé, en attente Azure DevOps |
| Ex 8 : Pipeline V1 | ⏳ En attente | 0% | Dépend de Ex 7 |
| Ex 9 : Pipeline V2 | ⏳ En attente | 0% | Dépend de Ex 8 |
| Ex 10 : Protection main | ⏳ En attente | 0% | Dépend de Ex 9 |
| Ex 11 : Pipeline V3 | ⏳ En attente | 0% | Dépend de Ex 10 |
| Ex 12 : Pipeline V4 | ⏳ En attente | 0% | Dépend de Ex 11 |
| Ex 13 : Docker | ⏳ En attente | 0% | Dépend de Ex 12 |

---

## Exercice 1 : Vérification de l'environnement

**Statut** : ✅ Terminé  
**Date** : 11 décembre 2024  

### Objectif
Vérifier que l'environnement local dispose de tous les outils requis.

### Réalisations
- ✅ Java 17.0.16 (Zulu) disponible et configuré via JAVA_HOME
- ✅ Maven 3.9.11 installé
- ✅ Git 2.52.0 installé
- ✅ Toutes les versions Java listées (8, 11, 17, 21, 23, 25, 27)

### Commandes exécutées
```bash
java -version
/usr/libexec/java_home -V
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
mvn -version
git --version
```

### Résultat
✅ Environnement conforme aux prérequis du TP.

---

## Exercice 2 : Cycle de vie Maven

**Statut** : ✅ Terminé  
**Date** : 11 décembre 2024  

### Objectif
Comprendre et exécuter les phases principales du cycle de vie Maven.

### Réalisations
- ✅ `mvn compile` : 5 classes compilées sans erreur
- ✅ `mvn test` : 11 tests passent (4 SalleTest + 7 ServiceReservationTest)
- ✅ `mvn package` : JAR créé → `roombook-api-1.0.0-SNAPSHOT.jar` (8.2 KB)
- ✅ `java -jar target/roombook-api-1.0.0-SNAPSHOT.jar` : Application fonctionne
- ✅ `mvn clean` : Dossier `target/` supprimé

### Fichiers modifiés
Aucun (projet créé de zéro conforme au PDF)

### Résultat
```
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

✅ Tous les objectifs atteints.

---

## Exercice 3 : Provoquer un échec

**Statut** : ✅ Terminé  
**Date** : 11 décembre 2024  

### Objectif
Comprendre comment un test échoué bloque le build Maven.

### Réalisations

#### Étape 1 : Introduire le bug
- ✅ Modifié `Reservation.chevauche()` : remplacé `<` par `<=`
- ✅ Résultat : Le test `accepteDeuxCreneauxQuiSeSuivent` échoue

#### Étape 2 : Analyser l'échec
- ✅ `mvn test` → 1 erreur sur 11 tests
- ✅ Rapport Surefire TXT analysé :
  ```
  ma.insea.roombook.ServiceReservationTest.accepteDeuxCreneauxQuiSeSuivent -- Time elapsed: 0.003 s <<< ERROR!
  ma.insea.roombook.ReservationRefuseeException: La réservation chevauche une réservation existante : R001
  ```
- ✅ Rapport Surefire XML généré : `target/surefire-reports/TEST-*.xml`

#### Étape 3 : Vérifier que package échoue
- ✅ `mvn package` → BUILD FAILURE
- ✅ Message : "Failed to execute goal maven-surefire-plugin:test"

#### Étape 4 : Corriger et vérifier
- ✅ Restauré `<` dans la condition de chevauchement
- ✅ `mvn clean test` → 11/11 tests passent
- ✅ BUILD SUCCESS

### Fichiers modifiés
- `src/main/java/ma/insea/roombook/Reservation.java` (bug puis correction)

### Résultat
✅ Démonstration complète du blocage par un test échoué.

---

## Exercice 4 : Gestion des dépendances

**Statut** : ✅ Terminé  
**Date** : 11 décembre 2024  

### Objectif
Explorer l'arbre des dépendances Maven et ajouter AssertJ.

### Réalisations

#### Dépendances transitives de JUnit Jupiter
- ✅ Exécuté `mvn dependency:tree`
- ✅ Identifié 7 dépendances transitives :
  1. `junit-jupiter-api:5.10.2`
  2. `opentest4j:1.3.0`
  3. `junit-platform-commons:1.10.2`
  4. `apiguardian-api:1.1.2`
  5. `junit-jupiter-params:5.10.2`
  6. `junit-jupiter-engine:5.10.2`
  7. `junit-platform-engine:1.10.2`

#### Ajout AssertJ
- ✅ AssertJ 3.26.0 déjà ajouté dans `pom.xml` avec scope `test`
- ✅ Test `listeLesReservationsDUneSalle()` déjà présent et utilise AssertJ
- ✅ 11 tests passent dont celui avec `assertThat().hasSize(2).containsExactlyInAnyOrder()`

### Fichiers modifiés
Aucun (déjà configuré dès le début)

### Résultat
✅ 11 tests passent, dépendances Maven bien comprises.

---

## Exercice 5 : Couverture JaCoCo

**Statut** : ✅ Terminé  
**Date** : 11 décembre 2024  

### Objectif
Générer et analyser les rapports de couverture de code JaCoCo.

### Réalisations

#### Génération des rapports
- ✅ `mvn clean verify` → Rapports JaCoCo générés
- ✅ Fichiers créés :
  - `target/site/jacoco/index.html` (rapport HTML)
  - `target/site/jacoco/jacoco.xml` (rapport XML)
  - `target/site/jacoco/jacoco.csv` (rapport CSV)

#### Analyse de la couverture

| Classe | Instructions | Branches | Lignes | Méthodes |
|--------|-------------|----------|--------|----------|
| Salle | 75.7% (53/70) | 75.0% (9/12) | 87.5% (14/16) | 66.7% (4/6) |
| Reservation | 54.0% (87/161) | 55.9% (19/34) | 58.8% (20/34) | 50.0% (5/10) |
| ServiceReservation | 85.7% (60/70) | 75.0% (6/8) | 88.9% (16/18) | 100% (5/5) |
| ReservationRefuseeException | 100% (4/4) | - | 100% (2/2) | 100% (1/1) |
| App | 0% (0/67) | - | 0% (0/16) | 0% (0/2) |

**Global** :
- **Instructions** : 54.8% (204/372)
- **Branches** : 63.0% (34/54)
- **Lignes** : 60.5% (52/86)

#### Test additionnel
- ✅ Le test vérifiant qu'une réservation avec fin < début est refusée existe déjà dans le constructeur via `IllegalArgumentException`
- ✅ Test `refuseReservationDontLaFinPrecedeLeDebut()` déjà présent

### Fichiers modifiés
Aucun (tests déjà complets)

### Résultat
✅ Rapports JaCoCo générés et analysés. Couverture satisfaisante pour le TP.

---

## Exercice 6 : Maven Wrapper

**Statut** : ✅ Terminé  
**Date** : 11 décembre 2024  

### Objectif
Installer et configurer Maven Wrapper pour garantir la version Maven utilisée.

### Réalisations

#### Installation
- ✅ `mvn wrapper:wrapper -Dmaven=3.9.9` → Wrapper généré
- ✅ Fichiers créés :
  - `mvnw` (script Unix/macOS, déjà exécutable)
  - `mvnw.cmd` (script Windows)
  - `.mvn/wrapper/maven-wrapper.properties` (configuration)

#### Vérification
- ✅ `./mvnw -v` → Maven 3.9.9
- ✅ `./mvnw clean verify` → 11/11 tests passent

#### Versionnement
- ✅ Fichiers mvnw versionnés dans Git
- ✅ `.gitignore` corrigé pour versionner wrapper (note ajoutée)

### Fichiers modifiés
- `.gitignore` (retrait de l'exclusion maven-wrapper.jar)

### Résultat
✅ Maven Wrapper 3.9.9 fonctionnel et versionné.

---

## Exercice 7 : Versionnement Git et Azure Repos

**Statut** : 🔄 En cours (70%)  
**Date** : 11 décembre 2024  

### Objectif
Initialiser le dépôt Git local et le pousser vers Azure Repos.

### Réalisations

#### Partie locale (terminée)
- ✅ `git init` → Dépôt initialisé
- ✅ `git branch -M main` → Branche principale renommée
- ✅ `.gitignore` vérifié et corrigé
- ✅ `git add .` → 15 fichiers ajoutés
- ✅ Commit initial créé avec message descriptif complet
- ✅ Commit hash : `75729a9`

#### Partie Azure DevOps (en attente)
- ⏳ Configuration du remote Azure DevOps
- ⏳ Création du dépôt `roombook-api` dans Azure Repos
- ⏳ Push initial vers `origin main`

### Fichiers versionnés (15 fichiers)
```
.dockerignore
.gitignore
.mvn/wrapper/maven-wrapper.properties
Dockerfile
README.md
mvnw
mvnw.cmd
pom.xml
src/main/java/ma/insea/roombook/App.java
src/main/java/ma/insea/roombook/Reservation.java
src/main/java/ma/insea/roombook/ReservationRefuseeException.java
src/main/java/ma/insea/roombook/Salle.java
src/main/java/ma/insea/roombook/ServiceReservation.java
src/test/java/ma/insea/roombook/SalleTest.java
src/test/java/ma/insea/roombook/ServiceReservationTest.java
```

### Bloqueurs
- ⚠️ Informations Azure DevOps requises :
  - Organisation Azure DevOps
  - Nom du projet
  - Personal Access Token (PAT) pour l'authentification

### Résultat
🔄 Git local configuré. En attente des informations Azure DevOps pour compléter.

---

## Exercices 8-13 : Azure Pipelines et Docker

**Statut** : ⏳ En attente  
**Blocage** : Dépendent de la configuration Azure DevOps (Ex 7)

Ces exercices seront réalisés dès que l'accès à Azure DevOps sera configuré.

---

## Métriques du projet

### Tests
- **Total** : 11 tests
- **Réussis** : 11 (100%)
- **Échecs** : 0
- **Erreurs** : 0
- **Ignorés** : 0

### Couverture
- **Instructions** : 54.8%
- **Branches** : 63.0%
- **Lignes** : 60.5%
- **Méthodes** : 62.5%
- **Classes** : 80% (4/5, App non testé)

### Build
- **Temps moyen** : ~1.5-2s
- **Statut** : ✅ SUCCESS
- **JAR** : 8.2 KB

### Git
- **Branche** : main
- **Commits** : 1
- **Fichiers versionnés** : 15

---

## Prochaines étapes

1. ⏳ Obtenir les informations Azure DevOps
2. ⏳ Créer le dépôt `roombook-api` dans Azure Repos
3. ⏳ Configurer le remote et pousser le code
4. ⏳ Créer les pipelines V1 → V4
5. ⏳ Tester le workflow de PR avec protection de branche
6. ⏳ Configurer Docker Hub et construire l'image
7. ⏳ Optionnel : GitHub Actions

---

**Dernière mise à jour** : 11 décembre 2024 10:42
