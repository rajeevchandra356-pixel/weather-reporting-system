#!/bin/bash
# ============================================================
#  WeatherPulse - GitHub Push Script
#  Usage: bash scripts/push_to_github.sh
# ============================================================
set -e

REPO_NAME="weather-reporting-system"
GITHUB_USERNAME=""

if ! command -v git &> /dev/null; then
  echo "ERROR: git not installed."
  exit 1
fi

if [ -z "$GITHUB_USERNAME" ]; then
  read -rp "Enter your GitHub username: " GITHUB_USERNAME
fi

REMOTE_URL="https://github.com/${GITHUB_USERNAME}/${REPO_NAME}.git"

echo ""
echo "==========================================="
echo "  WeatherPulse -> GitHub Push"
echo "  Repo: $REMOTE_URL"
echo "==========================================="
echo ""

if [ ! -d ".git" ]; then
  echo "Initialising git repository..."
  git init
  git branch -M main
fi

if [ -z "$(git config user.name)" ]; then
  read -rp "Git username (for commits): " GIT_NAME
  git config user.name "$GIT_NAME"
fi

if [ -z "$(git config user.email)" ]; then
  read -rp "Git email: " GIT_EMAIL
  git config user.email "$GIT_EMAIL"
fi

echo "Staging files..."
git add .

COMMIT_MSG="feat: initial commit - Weather Reporting Management System

- Spring Boot backend with JWT authentication
- RESTful APIs: current weather, 7-day forecast, history
- Scheduled weather refresh every 30 minutes (Cron jobs)
- MySQL + Hibernate ORM with optimised queries
- Role-based access control (RBAC)
- Custom weather alerts per user (temp/humidity/wind)
- Favourite city management
- React.js frontend with useState/useEffect hooks
- Recharts for temperature trend visualisation
- Responsive dark-themed UI"

if git diff --cached --quiet; then
  echo "Nothing new to commit."
else
  git commit -m "$COMMIT_MSG"
  echo "Committed."
fi

if git remote get-url origin &> /dev/null; then
  git remote set-url origin "$REMOTE_URL"
else
  git remote add origin "$REMOTE_URL"
fi

echo ""
echo "Pushing to GitHub..."
echo "NOTE: Use a Personal Access Token (PAT) as password."
echo "Create one at: https://github.com/settings/tokens"
echo ""

git push -u origin main

echo ""
echo "Done! Visit: https://github.com/${GITHUB_USERNAME}/${REPO_NAME}"
echo ""
