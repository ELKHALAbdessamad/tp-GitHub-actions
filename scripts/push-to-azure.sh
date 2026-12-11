#!/bin/bash
# Script de push vers Azure DevOps avec authentification PAT

set -e

echo "📤 Push vers Azure DevOps"
echo "========================="
echo ""

# Vérifier que le PAT est configuré
if [ -z "$AZURE_DEVOPS_PAT" ]; then
    echo "❌ Erreur : Variable AZURE_DEVOPS_PAT non configurée"
    echo ""
    echo "Pour configurer le PAT de manière sécurisée :"
    echo "  read -rs \"AZURE_DEVOPS_PAT?Colle ton PAT : \""
    echo "  export AZURE_DEVOPS_PAT"
    echo ""
    exit 1
fi

# Variables
ORG="AbdessamadElkhal"
PROJECT="TP-DevOps"
REPO="roombook-api"

# URL avec PAT (ne sera jamais affichée ni loggée)
REPO_URL_WITH_PAT="https://${AZURE_DEVOPS_PAT}@dev.azure.com/${ORG}/${PROJECT}/_git/${REPO}"

# Branche à pousser
BRANCH="${1:-main}"

echo "Branche : ${BRANCH}"
echo "Destination : Azure DevOps (${ORG}/${PROJECT}/${REPO})"
echo ""

# Push avec l'URL contenant le PAT
git push "${REPO_URL_WITH_PAT}" "${BRANCH}"

echo ""
echo "✅ Push réussi !"
