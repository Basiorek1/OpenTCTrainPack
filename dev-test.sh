#!/bin/bash
cd "$(dirname "$0")"

[ -f webhook.txt ] || { echo "Brak webhook.txt"; exit 1; }
WEBHOOK=$(head -n1 webhook.txt | tr -d '\r\n ')

if [ "$1" != "-s" ]; then
  echo "=== Buduje moda ==="
  ./gradlew build || { echo "BUILD NIE WYSZEDL"; exit 1; }
fi

SRC=$(ls build/addon/OpenTCTrainPack-*.jar 2>/dev/null | head -n1)
[ -n "$SRC" ] || { echo "Nie znalazlem jara w build/addon"; exit 1; }

DATA=$(stat -f %Sm -t '%Y-%m-%d' "$SRC")
DZIEN=$(stat -f %Sm -t '%d.%m.%Y' "$SRC")
GODZ=$(stat -f %Sm -t '%H:%M' "$SRC")

C=$(grep -c "^$DATA" wyslane.txt 2>/dev/null)
NN=$(printf %02d $(( ${C:-0} + 1 )))

OUT="${TMPDIR:-/tmp}/OpenTCTrainPack-$DATA-$NN.jar"
cp "$SRC" "$OUT"

SIZE=$(wc -c < "$OUT" | tr -d ' ')
[ "$SIZE" -le 9500000 ] || { rm -f "$OUT"; echo "Plik ma $SIZE B - za duzy na Discorda"; exit 1; }

echo "=== Wysylam: $DZIEN $GODZ - Build testowy #$NN ==="
curl -sS --fail -F "payload_json={\"content\":\"$DZIEN $GODZ\\n**Build testowy #$NN**\"}" -F "file=@$OUT" "$WEBHOOK" >/dev/null
WYNIK=$?
rm -f "$OUT"
[ $WYNIK -eq 0 ] || { echo "WYSYLANIE NIE WYSZLO"; exit 1; }

echo "$DATA $NN $GODZ" >> wyslane.txt
echo "Gotowe: $DZIEN $GODZ - Build testowy #$NN"