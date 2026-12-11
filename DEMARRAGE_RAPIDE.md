# 🚀 Démarrage Rapide - TP CI/CD

## ✅ État actuel : PRÊT POUR AZURE DEVOPS

Tout est préparé localement. Il ne reste plus qu'à pousser vers Azure DevOps et suivre les guides.

---

## 📦 Ce qui est déjà fait

✅ **Exercices 1-6** : Terminés à 100%
- Java 17, Maven 3.9.9, Git configurés
- 11 tests unitaires (100% de réussite)
- Couverture JaCoCo (~55%)
- Maven Wrapper fonctionnel
- 6 commits Git prêts

✅ **Préparation complète**
- 4 versions de pipelines Azure (V1-V4)
- Workflow GitHub Actions
- Dockerfile multi-stage
- Documentation exhaustive
- Scripts de sécurité pour le PAT

---

## 🎯 Prochaines étapes (dans l'ordre)

### 1️⃣ Push vers Azure DevOps (MAINTENANT)

**Dans ton terminal où `AZURE_DEVOPS_PAT` est configuré :**

```bash
cd /Volumes/DQ1/TP-DevOps/roombook-api
git push -u origin main
```

Credentials quand Git demande :
- **Username** : [Ton PAT]
- **Password** : [Entrée]

**Vérification** : Accède à https://dev.azure.com/AbdessamadElkhal/TP-DevOps/_git/roombook-api  
Tu dois voir 6 commits et tous les fichiers.

### 2️⃣ Exercices 8-13 (1h30)

Suis le guide pas-à-pas :  
📖 **`docs/GUIDE_EXERCICES_8_13.md`**

**Résumé rapide** :

| Exercice | Durée | Action principale |
|----------|-------|-------------------|
| 8 | 5 min | Créer pipeline V1 dans Azure DevOps |
| 9 | 10 min | Mettre à jour vers V2 (tests) |
| 10 | 20 min | Protéger main + tester avec bug |
| 11 | 15 min | V3 avec cache + artefacts |
| 12 | 20 min | V4 multi-stages + approbation |
| 13 | 20 min | Docker Hub (bonus) |

### 3️⃣ Finalisation

- Compléter `docs/RAPPORT_TP.md` avec tes réponses
- Ajouter captures d'écran dans `docs/preuves/`
- Révoquer ton PAT si plus nécessaire

---

## 📚 Documentation disponible

| Fichier | Contenu |
|---------|---------|
| **GUIDE_EXERCICES_8_13.md** | 🎯 Guide complet étape par étape (COMMENCE ICI) |
| **INSTRUCTIONS_PUSH.md** | 📤 Comment pousser vers Azure DevOps |
| **RAPPORT_TP.md** | 📝 Rapport avec toutes les questions du prof |
| **TP_PROGRESS.md** | 📊 Suivi détaillé de progression |
| **STATUT_FINAL.md** | ✅ Tableau récapitulatif complet |
| **COMMANDES.md** | 💻 Référence de toutes les commandes |

---

## 🔧 Pipelines prêts

```
docs/pipelines/
├── azure-pipelines-v1.yml  # Welcome message
├── azure-pipelines-v2.yml  # Build + Tests
├── azure-pipelines-v3.yml  # Cache + Artefacts
└── azure-pipelines-v4.yml  # Multi-stages + Déploiement
```

Le fichier `azure-pipelines.yml` à la racine est déjà configuré pour V1.

---

## 🛡️ Sécurité

✅ **Aucun secret versionné**
- PAT stocké uniquement dans ta variable d'environnement
- .gitignore protège les fichiers sensibles
- Scripts utilisent des variables sécurisées

⚠️ **Après le TP** :
```bash
# Supprimer la variable d'environnement
unset AZURE_DEVOPS_PAT

# Révoquer le PAT sur Azure DevOps
# https://dev.azure.com/AbdessamadElkhal/_usersSettings/tokens
```

---

## 🆘 Aide rapide

### Problème de push

```bash
# Vérifier le remote
git remote -v

# Reconfigurer si nécessaire
./scripts/setup-azure-remote.sh
```

### Pipeline ne se déclenche pas

1. Vérifie que tu es sur la branche `main`
2. Vérifie le trigger dans le YAML : `trigger: - main`
3. Force un nouveau commit : `git commit --allow-empty -m "trigger" && git push`

### Tests échouent

```bash
# Relancer les tests localement
./mvnw clean test

# Vérifier Java 17
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
java -version
```

---

## 📊 Métriques du projet

| Métrique | Valeur |
|----------|--------|
| Tests | 11/11 ✅ |
| Couverture Instructions | 54.8% |
| Couverture Branches | 63.0% |
| Classes | 5 |
| Lignes de code | ~350 |
| Commits prêts | 6 |
| Taille JAR | 8.2 KB |

---

## ✅ Checklist finale

### Avant de commencer
- [x] Java 17 installé et configuré
- [x] Maven Wrapper fonctionnel (./mvnw)
- [x] 11 tests passent localement
- [x] Git remote configuré vers Azure DevOps
- [x] PAT créé et configuré (AZURE_DEVOPS_PAT)
- [x] 6 commits prêts à pousser

### À faire maintenant
- [ ] **Push vers Azure DevOps** (`git push -u origin main`)
- [ ] Exercice 8 : Pipeline V1
- [ ] Exercice 9 : Pipeline V2 + Tests
- [ ] Exercice 10 : Protection main + Bug test
- [ ] Exercice 11 : Pipeline V3 + Cache
- [ ] Exercice 12 : Pipeline V4 + Multi-stages
- [ ] Exercice 13 : Docker Hub (bonus)

### Après le TP
- [ ] Compléter le rapport avec tes réponses
- [ ] Ajouter les captures d'écran
- [ ] Vérifier que tous les pipelines sont verts
- [ ] Révoquer le PAT
- [ ] Supprimer AZURE_DEVOPS_PAT

---

## 🎓 Bon travail !

Tu as maintenant :
- ✅ Un projet Java complet et testé
- ✅ Une documentation exhaustive
- ✅ Tous les pipelines prêts à déployer
- ✅ Un guide pas-à-pas pour chaque exercice

**Il ne reste que 1h30 de travail guidé pour terminer le TP à 100% !**

---

**Commence maintenant** :
1. Push le code : `git push -u origin main`
2. Ouvre `docs/GUIDE_EXERCICES_8_13.md`
3. Suis les étapes dans l'ordre

Bonne chance ! 🚀
