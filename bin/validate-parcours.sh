#!/usr/bin/env bash
set -euo pipefail
root_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$root_dir"

python3 bin/validate-parcours.py
command -v javac >/dev/null || { echo "JDK requis pour le contrôle autonome." >&2; exit 1; }
command -v java >/dev/null || { echo "Java requis." >&2; exit 1; }

tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT
mkdir "$tmp/javalab"
javac -encoding UTF-8 -d "$tmp/javalab" parcours/01-fondamentaux/starter/src/javalab/*.java
echo "JavaLab : squelette compilé."
# Le harnais doit réellement détecter les TODO du starter public (et non être ignoré).
status=0
timeout 15s java -cp "$tmp/javalab" javalab.Verification tout >"$tmp/verification.log" 2>&1 || status=$?
if [[ "$status" != "1" ]] || ! grep -Fxq 'Résultat : 0/44' "$tmp/verification.log"; then
  cat "$tmp/verification.log" >&2
  echo "Le squelette doit échouer de manière contrôlée sur ses 44 vérifications." >&2
  exit 1
fi
echo "Harnais : 44 TODO détectés comme attendu (pas 44 solutions validées)."
python3 - "$tmp" <<'PY'
import json
from pathlib import Path
import subprocess
import sys
root=Path("parcours/laboratoire")
tmp=Path(sys.argv[1])
rows=json.loads((root/"manifest.json").read_text(encoding="utf-8"))
for row in rows:
    dest=tmp/row["id"]
    dest.mkdir()
    subprocess.run(["javac","-encoding","UTF-8","-d",str(dest),str(root/row["id"]/"Main.java")],check=True,timeout=30)
    actual=subprocess.run(["java","-cp",str(dest),"Main"],check=True,capture_output=True,text=True,encoding="utf-8",timeout=10).stdout.splitlines()
    if actual!=row["expected"]:
        raise SystemExit(f"{row['id']}: attendu {row['expected']!r}, obtenu {actual!r}")
    print("OK",row["id"])
print(f"{len(rows)}/{len(rows)} expériences exécutées et comparées à leur sortie attendue.")
PY
