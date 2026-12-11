#!/bin/bash
# Script de configuration du remote Azure DevOps

set -e

echo "🔧 Configuration du remote Azure DevOps"
echo "========================================"
echo ""

# Variables
ORG="AbdessamadElkhal"
PROJECT="TP-DevOps"
REPO="roombook-api"
REMOTE_NAME="origin"

# URL du dépôt (sans credentials)
REPO_URL="https://dev.azure.com/${ORG}/${PROJECT}/_git/${REPO}"

echo "Organisation : ${ORG}"
echo "Projet       : ${PROJECT}"
echo "Dépôt        : ${REPO}"
echo "URL          : ${REPO_URL}"
echo ""

# Vérifier si le remote existe déjà
if git remote | grep -q "^${REMOTE_NAME}$"; then
    echo "✅ Le remote '${REMOTE_NAME}' existe déjà"
    git remote -v
else
    # Ajouter le remote
    git remote add ${REMOTE_NAME} "${REPO_URL}"
    echo "✅ Remote '${REMOTE_NAME}' ajouté"
    git remote -v
fi

echo ""
echo "✅ Configuration terminée !"
