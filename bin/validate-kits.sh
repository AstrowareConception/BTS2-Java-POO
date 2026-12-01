#!/usr/bin/env bash
# Compile les surcouches contre un modèle à signatures seulement.
# Ne fournit aucun corrigé et ne valide pas les comportements étudiants.
set -euo pipefail
root_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$root_dir"
command -v mvn >/dev/null || { echo "Maven requis." >&2; exit 1; }
tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT
k2="$root_dir/parcours/02-poo-collections-tests/kit"
k3="$root_dir/parcours/03-javafx/kit"
k4="$root_dir/parcours/04-jdbc-sqlite/kit"
mkdir -p "$tmp/src/main/java/booktrack/model" "$tmp/src/main/java/booktrack/service" "$tmp/src/test/java"
cp "$k2/pom.xml" "$tmp/pom.xml"
cp -R "$k2/src/test/java/." "$tmp/src/test/java/"
cp -R parcours/01-fondamentaux/starter/src/javalab "$tmp/src/main/java/"
cat >"$tmp/src/main/java/booktrack/model/Livre.java" <<'EOF'
package booktrack.model;
public class Livre {
    public Livre(String titre,String auteur){ throw todo(); }
    public Livre(Long id,String titre,String auteur,boolean lu){ throw todo(); }
    public Long getId(){ throw todo(); }
    public String getTitre(){ throw todo(); }
    public String getAuteur(){ throw todo(); }
    public boolean isLu(){ throw todo(); }
    public void marquerLu(){ throw todo(); }
    public void marquerNonLu(){ throw todo(); }
    public void renommer(String titre){ throw todo(); }
    public void modifier(String titre,String auteur,boolean lu){ throw todo(); }
    private static UnsupportedOperationException todo(){ return new UnsupportedOperationException("Signature de contrôle uniquement"); }
}
EOF
cat >"$tmp/src/main/java/booktrack/service/Bibliotheque.java" <<'EOF'
package booktrack.service;
import java.util.List;
import booktrack.model.Livre;
public class Bibliotheque {
    public void ajouter(Livre l){throw todo();}
    public List<Livre> getLivres(){throw todo();}
    public int nombreDeLivres(){throw todo();}
    public int compterLivresLus(){throw todo();}
    public Livre trouverParTitre(String t){throw todo();}
    public boolean retirerParTitre(String t){throw todo();}
    private static UnsupportedOperationException todo(){return new UnsupportedOperationException("Signature de contrôle uniquement");}
}
EOF
mvn -B -f "$tmp/pom.xml" -DskipTests test-compile
echo "Kit 02 : signatures et tests compilés (non exécutés)."
cp "$k3/pom.xml" "$tmp/pom.xml"
cp -R "$k3/src/main/." "$tmp/src/main/"
cp -R "$k3/src/test/java/." "$tmp/src/test/java/"
mvn -B -f "$tmp/pom.xml" -DskipTests clean test-compile
echo "Kit 03 : surcouche et tests compilés (pas de lancement graphique)."
cp -R "$k4/src/main/java/." "$tmp/src/main/java/"
cp -R "$k4/src/test/java/." "$tmp/src/test/java/"
python3 - "$tmp/pom.xml" <<'PY'
import sys
from pathlib import Path
p=Path(sys.argv[1])
s=p.read_text(encoding="utf-8").replace("</dependencies>","<dependency><groupId>org.xerial</groupId><artifactId>sqlite-jdbc</artifactId><version>3.54.1.0</version></dependency></dependencies>",1)
p.write_text(s,encoding="utf-8")
PY
mvn -B -f "$tmp/pom.xml" -DskipTests clean test-compile
echo "Kit 04 : contrat JDBC et tests compilés (pas de CRUD exécuté)."
