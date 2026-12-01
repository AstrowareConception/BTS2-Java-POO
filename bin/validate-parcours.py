#!/usr/bin/env python3
"""Vérifie les ressources pédagogiques, pas les solutions des étudiants."""
from pathlib import Path
from urllib.parse import unquote, urlsplit, parse_qs
import json
import re
import sys
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
SERIES = [
    ("01-fondamentaux", 720, 141),
    ("02-poo-collections-tests", 780, 118),
    ("03-javafx", 600, 112),
    ("04-jdbc-sqlite", 720, 110),
    ("05-livraison", 480, 110),
    ("06-spring-rest-jpa", 540, 80),
]
problems = []
ateliers = minutes = 0

def check(condition, message):
    if not condition:
        problems.append(message)

for name, duration, max_slide in SERIES:
    path = ROOT / "parcours" / name / "README.md"
    if not path.is_file():
        problems.append(f"Manquant : {path.relative_to(ROOT)}")
        continue
    text = path.read_text(encoding="utf-8")
    headings = re.findall(r"^## Atelier ([1-6]) — .+? \((\d+) min\)$", text, re.M)
    check([n for n, _ in headings] == list("123456"), f"{name} : 6 ateliers numérotés attendus")
    actual = sum(int(d) for _, d in headings)
    check(actual == duration, f"{name} : {actual} min au lieu de {duration}")
    ateliers += len(headings)
    minutes += actual
    for start, end in re.findall(r"(\d+)–(\d+)", "\n".join(line for line in text.splitlines() if line.startswith("**Cours :"))):
        check(1 <= int(start) <= int(end) <= max_slide, f"{name} : plage de diapositives invalide {start}–{end}")

check(ateliers == 36 and minutes == 3840, f"Attendu 36 ateliers / 3840 min, obtenu {ateliers} / {minutes}")
mapping = ROOT / "docs" / "CORRESPONDANCE_V1_V2.md"
check(len(re.findall(r"^\| 0[1-5]-[1-6] ", mapping.read_text(encoding="utf-8"), re.M)) == 30, "Correspondance historique incomplète")
challenges = ROOT / "parcours" / "01-fondamentaux" / "DEFIS.md"
check(len(re.findall(r"^## \d{2} — ", challenges.read_text(encoding="utf-8"), re.M)) == 12, "12 défis attendus")

markdown = [ROOT / "README.md", ROOT / "CONTRIBUTING.md"] + list((ROOT / "docs").glob("*.md")) + list((ROOT / "parcours").rglob("*.md")) + list((ROOT / "exercices").rglob("README.md"))
links = 0
for path in markdown:
    text = path.read_text(encoding="utf-8")
    # Ignore code fences (examples), external links, and local anchors.
    text = re.sub(r"```[\s\S]*?```", "", text)
    for target in re.findall(r"\[[^\]\n]+\]\(([^)\n]+)\)", text):
        url = urlsplit(target)
        if url.scheme or target.startswith("#"):
            continue
        if not url.path:
            continue
        links += 1
        check((path.parent / unquote(url.path)).exists(), f"Lien local manquant : {path.relative_to(ROOT)} → {target}")

xmls = list((ROOT / "parcours").rglob("pom.xml")) + list((ROOT / "parcours").rglob("*.fxml"))
for path in xmls:
    try:
        ET.parse(path)
    except ET.ParseError as exc:
        problems.append(f"XML invalide : {path.relative_to(ROOT)} : {exc}")
fxbase = ROOT / "parcours/03-javafx/kit/src/main"
fxml = ET.parse(fxbase / "resources/booktrack/ui/booktrack.fxml").getroot()
controller = (fxbase / "java/booktrack/ui/BibliothequeController.java").read_text(encoding="utf-8")
fx = "{http://javafx.com/fxml/1}"
check(fxml.attrib.get(fx+"controller") == "booktrack.ui.BibliothequeController", "Nom contrôleur FXML")
for node in fxml.iter():
    field = node.attrib.get(fx+"id")
    action = node.attrib.get("onAction")
    if field:
        check(re.search(r"\b" + re.escape(field) + r"\b", controller), f"fx:id absent : {field}")
    if action and action.startswith("#"):
        check(re.search(r"\bvoid\s+"+re.escape(action[1:])+r"\s*\(",controller),f"Handler absent : {action}")

lab = ROOT / "parcours" / "laboratoire"
manifest = json.loads((lab/"manifest.json").read_text(encoding="utf-8"))
check(len(manifest) == 10 and len({r["id"] for r in manifest}) == 10, "10 expériences uniques attendues")
for row in manifest:
    source = (lab/row["id"]/"Main.java").read_text(encoding="utf-8")
    params = parse_qs(urlsplit(row["url"]).fragment)
    check(params.get("code") == [source], f"Code de l'URL différent : {row['id']}")
    check(params.get("py") == ["java25"], f"Mode Java incorrect : {row['id']}")
    check(row["url"] in (lab/"README.md").read_text(encoding="utf-8"), f"URL non publiée : {row['id']}")

if problems:
    for problem in problems:
        print("ERREUR :", problem, file=sys.stderr)
    sys.exit(1)
print(f"Structure : {ateliers} ateliers / {minutes//60} h ; 30 correspondances ; 12 défis ; {links} liens locaux ; {len(xmls)} XML ; {len(manifest)} URL source conformes.")
