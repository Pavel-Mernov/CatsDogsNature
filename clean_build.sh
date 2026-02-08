#!/bin/sh
# Устраняет ошибку sourceSetPathMap / mergeDebugResources:
# очищает кэш сборки и пересобирает проект.
set -e
cd "$(dirname "$0")"
rm -rf app/build build .gradle
echo "Кэш очищен. Запускаю сборку..."
./gradlew clean assembleDebug
echo "Готово."
