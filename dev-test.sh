#!/bin/bash
cd "$(dirname "$0")"

[ -f webhook.txt ] || { echo "Brak webhook.txt"; exit 1; }
WEBHOOK=$(head -n1 webhook.txt | tr -d '\r\n ')
DATA=$(date +%Y-%m-%d)

if [ "$1" != "-s" ]; then
  echo "=== Buduje moda ==="
  ./gradlew build || { echo "BUILD NIE WYSZEDL"; exit 1; }
fi

SRC=$(ls build/addon/OpenTCTrainPack-*.jar 2>/dev/null | head -n1)
[ -n "$SRC" ] || { echo "Nie znalazlem jara w build/addon"; exit 1; }

mkdir -p wydania
N=1
while [ -f "wydania/OpenTCTrainPack-$DATA-$(printf %02d $N).jar" ]; do N=$((N+1)); done
TAG="$DATA-$(printf %02d $N)"
OUT="wydania/OpenTCTrainPack-$TAG.jar"
cp "$SRC" "$OUT"

SIZE=$(wc -c < "$OUT" | tr -d ' ')
[ "$SIZE" -le 9500000 ] || { echo "Plik ma $SIZE B - za duzy na Discorda"; exit 1; }

echo "=== Wysylam $TAG na Discorda ==="
curl -sS --fail -F "payload_json={\"content\":\"Build testowy **$TAG**\"}" -F "file=@$OUT" "$WEBHOOK" >/dev/null \
  || { echo "WYSYLANIE NIE WYSZLO"; exit 1; }

echo "Gotowe: $TAG wyslany."