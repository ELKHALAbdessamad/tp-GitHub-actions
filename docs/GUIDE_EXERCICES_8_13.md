# Guide Rapide - Exercices 8 à 13

Une fois le code pushé sur Azure DevOps, suis ces étapes dans l'ordre.

---

## 📋 Exercice 8 : Pipeline V1 - Minimal (5 min)

### Objectif
Créer un pipeline qui affiche un message de bienvenue.

### Étapes

1. **Accède aux Pipelines**
   - URL : https://dev.azure.com/AbdessamadElkhal/TP-DevOps/_build
   - Clique sur **"New pipeline"**

2. **Configure le pipeline**
   - Where is your code? → **Azure Repos Git**
   - Select a repository → **roombook-api**
   - Configure your pipeline → **Existing Azure Pipelines YAML file**
   - Branch : **main**
   - Path : **/azure-pipelines.yml**
   - Continue

3. **Exécute**
   - Clique sur **"Run"**
   - Attends que le pipeline termine (~30s)
   - Vérifie le statut : ✅ Success

### Validation
- [ ] Pipeline créé et nommé "roombook-api"
- [ ] Logs affichent "Bienvenue dans le pipeline RoomBook API !"
- [ ] Version Java et Maven affichées
- [ ] Statut : Success

---

## 🧪 Exercice 9 : Pipeline V2 - Build & Tests (10 min)

### Objectif
Ajouter la compilation et les tests avec Maven.

### Étapes

1. **Mettre à jour le pipeline localement**

```bash
cd /Volumes/DQ1/TP-DevOps/roombook-api
cp docs/pipelines/azure-pipelines-v2.yml azure-pipelines.yml
git add azure-pipelines.yml
git commit -m "feat: Update to Pipeline V2 - Build and tests with Maven@4"
git push origin main
```

2. **Observer l'exécution automatique**
   - Le pipeline se déclenche automatiquement (trigger sur main)
   - Durée : ~1-2 min

3. **Vérifier l'onglet Tests**
   - Clique sur le run du pipeline
   - Onglet **"Tests"**
   - Vérifie : **11 passed**, 0 failed

### Validation
- [ ] Pipeline V2 exécuté automatiquement
- [ ] 11/11 tests passent
- [ ] Onglet Tests affiche les détails (SalleTest, ServiceReservationTest)
- [ ] Rapports JUnit publiés

### Questions du TP
- **Q : Combien de tests sont exécutés ?** R : 11 tests
- **Q : Tous les tests passent-ils ?** R : Oui, 11/11

---

## 🔒 Exercice 10 : Protection de main (20 min)

### Objectif
Protéger la branche main et tester le blocage avec un bug.

### Partie A : Configurer la protection

1. **Accède aux Branch Policies**
   - URL : https://dev.azure.com/AbdessamadElkhal/TP-DevOps/_settings/repositories
   - Clique sur **"roombook-api"**
   - Onglet **"Policies"**
   - Clique sur **"main"** (ou + si absent)

2. **Active les protections**
   - ✅ **Require a minimum number of reviewers** : 1
   - ✅ **Allow requestors to approve their own changes** (pour le TP)
   - ✅ **Build Validation** :
     - Build pipeline : Sélectionne ton pipeline
     - Policy requirement : **Required**
     - Display name : "Build Validation"
   - **Save changes**

### Partie B : Tester avec un bug

1. **Créer une branche avec bug**

```bash
cd /Volumes/DQ1/TP-DevOps/roombook-api
git checkout -b fix/chevauchement
```

2. **Introduire le bug dans Reservation.java**

Ouvre `src/main/java/ma/insea/roombook/Reservation.java`

Ligne 74, change :
```java
return this.heureDebut < autre.heureFin && autre.heureDebut < this.heureFin;
```

En :
```java
return this.heureDebut <= autre.heureFin && autre.heureDebut <= this.heureFin;
```

3. **Commit et push**

```bash
git add src/main/java/ma/insea/roombook/Reservation.java
git commit -m "bug: Introduce chevauchement bug for testing"
git push -u origin fix/chevauchement
```

4. **Créer une Pull Request**
   - Accède à : https://dev.azure.com/AbdessamadElkhal/TP-DevOps/_git/roombook-api/pullrequests
   - Clique sur **"New pull request"**
   - Source : **fix/chevauchement**
   - Target : **main**
   - Title : "Fix chevauchement (avec bug volontaire)"
   - Create

5. **Observer le blocage**
   - Le pipeline s'exécute automatiquement
   - Résultat : ❌ **Failed** (1 test échoue)
   - La PR affiche : **"Required"** avec ❌
   - Le bouton **"Complete"** est **grisé/désactivé**

6. **Identifier le test qui échoue**
   - Clique sur le pipeline dans la PR
   - Regarde les logs
   - Test qui échoue : `accepteDeuxCreneauxQuiSeSuivent`
   - Exception : `ReservationRefuseeException: La réservation chevauche une réservation existante : R001`

### Partie C : Corriger et fusionner

1. **Corriger le bug**

```bash
# Annuler le commit avec le bug
git revert HEAD --no-edit
git push origin fix/chevauchement
```

Ou modifie le fichier manuellement et commit la correction.

2. **Vérifier que la PR passe au vert**
   - Le pipeline se relance automatiquement
   - Résultat : ✅ **Success** (11/11 tests)
   - La PR affiche : ✅ Toutes les vérifications passées
   - Le bouton **"Complete"** est **activé**

3. **Fusionner la PR**
   - Clique sur **"Approve"** (auto-approbation)
   - Clique sur **"Complete"**
   - Type : **Merge** (ou Squash si tu préfères)
   - **Complete merge**

### Validation
- [ ] Protection de main configurée
- [ ] PR avec bug créée
- [ ] Pipeline échoue (1 test en erreur)
- [ ] Merge bloqué (bouton grisé)
- [ ] Bug identifié : accepteDeuxCreneauxQuiSeSuivent
- [ ] Bug corrigé, pipeline au vert
- [ ] PR fusionnée avec succès

### Questions du TP
- **Q : La fusion est-elle possible quand le build échoue ?** R : Non, bloquée par la politique
- **Q : Quel test échoue ?** R : accepteDeuxCreneauxQuiSeSuivent
- **Q : Pourquoi ?** R : Le bug <= fait croire que deux créneaux consécutifs se chevauchent

---

## ⚡ Exercice 11 : Pipeline V3 - Cache & Artefacts (15 min)

### Objectif
Optimiser avec cache Maven et publier artefacts.

### Étapes

1. **Mettre à jour le pipeline**

```bash
cd /Volumes/DQ1/TP-DevOps/roombook-api
git checkout main
git pull origin main
cp docs/pipelines/azure-pipelines-v3.yml azure-pipelines.yml
git add azure-pipelines.yml
git commit -m "feat: Update to Pipeline V3 - Cache, coverage, artifacts"
git push origin main
```

2. **Première exécution (Cache MISS)**
   - Observe l'exécution
   - Dans les logs, cherche "Cache" : devrait afficher **"Cache miss"**
   - **Note le temps total** (ex: 2m 30s)

3. **Deuxième exécution (Cache HIT)**

```bash
# Commit vide pour déclencher le pipeline
git commit --allow-empty -m "chore: Test cache Maven"
git push origin main
```

   - Observe l'exécution
   - Dans les logs, cherche "Cache" : devrait afficher **"Cache restored"**
   - **Note le nouveau temps** (ex: 1m 10s)
   - **Calcule le gain** : (Temps1 - Temps2) / Temps1 * 100

4. **Vérifier la couverture JaCoCo**
   - Clique sur le run du pipeline
   - Onglet **"Code Coverage"**
   - Vérifie :
     - Line coverage : ~60%
     - Branch coverage : ~63%
     - Détails par classe

5. **Télécharger l'artefact**
   - Onglet **"Summary"**
   - Section **"Related"** → **"1 published"**
   - Clique sur **"app"**
   - Télécharge le ZIP
   - Extrait et teste :

```bash
java -jar ~/Downloads/roombook-api-1.0.0-SNAPSHOT.jar
```

### Validation
- [ ] Pipeline V3 exécuté
- [ ] Cache MISS à la 1ère exécution
- [ ] Cache HIT à la 2ème exécution
- [ ] Gain de temps calculé (ex: 50%)
- [ ] Couverture JaCoCo publiée (~60%)
- [ ] Artefact JAR téléchargé et testé

### Questions du TP
- **Q : Gain de temps avec le cache ?** R : [Tes mesures] ex: "80 secondes (53%)"
- **Q : Couverture Line ?** R : ~60.5%
- **Q : Couverture Branch ?** R : ~63.0%

---

## 🚀 Exercice 12 : Pipeline V4 - Multi-stages (20 min)

### Objectif
Pipeline production avec Build et Déploiement Recette.

### Partie A : Créer l'environnement

1. **Créer l'environnement Recette**
   - URL : https://dev.azure.com/AbdessamadElkhal/TP-DevOps/_environments
   - Clique sur **"New environment"**
   - Name : **recette**
   - Description : "Environnement de recette RoomBook API"
   - Resource : **None**
   - Create

2. **Configurer l'approbation manuelle**
   - Ouvre l'environnement **"recette"**
   - Menu **"⋮"** → **"Approvals and checks"**
   - **"+"** → **"Approvals"**
   - Approvers : **Ajoute-toi**
   - Minimum : **1**
   - ✅ Allow approvers to approve their own runs
   - Save

### Partie B : Déployer le pipeline V4

1. **Mettre à jour le pipeline**

```bash
cd /Volumes/DQ1/TP-DevOps/roombook-api
git checkout main
git pull origin main
cp docs/pipelines/azure-pipelines-v4.yml azure-pipelines.yml
git add azure-pipelines.yml
git commit -m "feat: Update to Pipeline V4 - Multi-stages with deployment"
git push origin main
```

2. **Observer l'exécution**

**Stage Build** :
- ✅ Cache Maven
- ✅ Compilation
- ✅ 11 tests
- ✅ Couverture publiée
- ✅ Artefact publié

**Stage DeployRecette** :
- ⏸️ **Waiting for approval**
- Statut : En attente

3. **Approuver le déploiement**
   - Clique sur **"Review"**
   - Commentaire : "Déploiement approuvé pour tests"
   - **Approve**

Le stage DeployRecette s'exécute alors :
- ✅ Télécharge l'artefact
- ✅ Exécute le JAR
- ✅ Affiche la sortie de l'application

4. **Vérifier l'historique**
   - Accède à : https://dev.azure.com/AbdessamadElkhal/TP-DevOps/_environments
   - Ouvre **"recette"**
   - Onglet **"Deployments"**
   - Tu vois l'historique avec date, commit, résultat

### Partie C : Tester avec une PR

1. **Créer une PR de test**

```bash
git checkout -b test/multi-stages
echo "# Test stages" >> README.md
git add README.md
git commit -m "docs: Test multi-stages behavior"
git push -u origin test/multi-stages
```

2. **Créer la PR vers main**
   - Crée la PR dans Azure DevOps

3. **Observer**
   - ✅ Stage **Build** s'exécute
   - ❌ Stage **DeployRecette** ne s'exécute PAS (condition sur main)

4. **Fusionner la PR**
   - Approuve et merge la PR

5. **Observer après fusion**
   - ✅ Stage **Build** s'exécute
   - ✅ Stage **DeployRecette** s'exécute (maintenant sur main)
   - ⏸️ Attend l'approbation

### Validation
- [ ] Environnement recette créé
- [ ] Approbation manuelle configurée
- [ ] Pipeline V4 déployé
- [ ] Stage Build s'exécute toujours
- [ ] Stage DeployRecette uniquement sur main
- [ ] Approbation testée et fonctionnelle
- [ ] Historique de déploiement visible

### Questions du TP
- **Q : Le stage Build s'exécute-t-il pour une PR ?** R : Oui
- **Q : Le stage DeployRecette s'exécute-t-il pour une PR ?** R : Non, uniquement sur main
- **Q : L'approbation manuelle fonctionne-t-elle ?** R : Oui

---

## 🐳 Exercice 13 : Docker (Bonus) (20 min)

### Objectif
Conteneuriser et publier sur Docker Hub.

### Partie A : Test local

```bash
cd /Volumes/DQ1/TP-DevOps/roombook-api

# Build l'image
docker build -t roombook-api:latest .

# Tester
docker run --rm roombook-api:latest
```

**Résultat attendu** :
```
=== RoomBook API v1.0.0 ===
Système de réservation de salles
✓ Réservation acceptée : ...
```

### Partie B : Configurer Docker Hub

1. **Créer une Service Connection**
   - URL : https://dev.azure.com/AbdessamadElkhal/TP-DevOps/_settings/adminservices
   - **"New service connection"**
   - Type : **Docker Registry**
   - Registry type : **Docker Hub**
   - Docker ID : [ton_username_dockerhub]
   - Docker Password : [ton_mot_de_passe]
   - Service connection name : **dockerhub-connexion**
   - ✅ Grant access to all pipelines
   - Save

### Partie C : Ajouter le stage Docker

1. **Créer le pipeline Docker**

Crée `azure-pipelines-docker.yml` avec le contenu suivant (remplace `[TON_USERNAME]`) :

```yaml
trigger:
  - main

variables:
  MAVEN_CACHE_FOLDER: $(Pipeline.Workspace)/.m2/repository
  MAVEN_OPTS: '-Dmaven.repo.local=$(MAVEN_CACHE_FOLDER)'
  DOCKER_IMAGE_NAME: '[TON_USERNAME]/roombook-api'

stages:
- stage: Build
  displayName: 'Build & Test'
  jobs:
  - job: BuildJob
    pool:
      vmImage: 'ubuntu-latest'
    steps:
    - task: Cache@2
      inputs:
        key: 'maven | "$(Agent.OS)" | **/pom.xml'
        path: $(MAVEN_CACHE_FOLDER)
    - task: Maven@4
      inputs:
        mavenPomFile: 'pom.xml'
        goals: 'clean verify'
        options: '-B -ntp $(MAVEN_OPTS)'
        publishJUnitResults: true
        javaHomeOption: 'JDKVersion'
        jdkVersionOption: '1.17'

- stage: Image
  displayName: 'Build & Push Docker Image'
  dependsOn: Build
  condition: and(succeeded(), eq(variables['Build.SourceBranch'], 'refs/heads/main'))
  jobs:
  - job: DockerBuild
    pool:
      vmImage: 'ubuntu-latest'
    steps:
    - task: Docker@2
      displayName: 'Build and Push'
      inputs:
        containerRegistry: 'dockerhub-connexion'
        repository: '$(DOCKER_IMAGE_NAME)'
        command: 'buildAndPush'
        Dockerfile: '**/Dockerfile'
        tags: |
          $(Build.BuildId)
          latest
```

2. **Pousser le nouveau pipeline**

```bash
git add azure-pipelines-docker.yml
git commit -m "feat: Add Docker stage to pipeline"
git push origin main
```

3. **Mettre à jour le pipeline dans Azure DevOps**
   - Édite ton pipeline
   - Change le YAML path : `/azure-pipelines-docker.yml`
   - Save and run

### Partie D : Vérifier sur Docker Hub

1. **Accède à Docker Hub**
   - https://hub.docker.com/r/[TON_USERNAME]/roombook-api

2. **Vérifie**
   - 2 tags : `latest` et `[numero_build]`
   - Image présente

3. **Teste l'image publiée**

```bash
docker pull [TON_USERNAME]/roombook-api:latest
docker run --rm [TON_USERNAME]/roombook-api:latest
```

### Validation
- [ ] Image buildée localement
- [ ] Service connection Docker Hub créée
- [ ] Stage Docker ajouté au pipeline
- [ ] Image publiée sur Docker Hub
- [ ] 2 tags présents (latest + BuildId)
- [ ] Image téléchargeable et exécutable

---

## 🎉 TP Terminé !

### Checklist complète

#### Azure DevOps ✅
- [ ] Code pushé sur Azure Repos
- [ ] Pipeline V1 (welcome)
- [ ] Pipeline V2 (build + tests)
- [ ] Protection de main testée
- [ ] Pipeline V3 (cache + artefacts)
- [ ] Pipeline V4 (multi-stages)
- [ ] Environnement recette
- [ ] Image Docker sur Docker Hub

#### Documentation
- [ ] Rapport complété avec réponses
- [ ] Captures d'écran des pipelines
- [ ] Temps mesurés (cache)

---

**Félicitations !** 🎊

N'oublie pas de :
1. Compléter `docs/RAPPORT_TP.md` avec tes réponses
2. Ajouter tes captures d'écran dans `docs/preuves/`
3. Révoquer ton PAT après le TP : https://dev.azure.com/AbdessamadElkhal/_usersSettings/tokens
