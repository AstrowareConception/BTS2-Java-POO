# JavaLab — starter étudiant

Ce dossier est un squelette, pas un corrigé. Copiez-le dans votre propre dépôt (par exemple booktrack), ne modifiez pas le dépôt de cours. Le JDK de référence du support 01 est 27 ; aucune API spécifique à cette version n'est nécessaire ici. Les sources utilisent le package javalab.

## Exécuter sans Maven

À partir de ce dossier, sous Windows CMD, PowerShell ou un shell Unix :

```text
mkdir out
javac -encoding UTF-8 -d out src/javalab/MathUtils.java src/javalab/TexteUtils.java src/javalab/TableauUtils.java src/javalab/ConsoleUtils.java src/javalab/Verification.java
java -cp out javalab.Verification math
java -cp out javalab.Verification texte
java -cp out javalab.Verification tableau
java -cp out javalab.Verification console
java -cp out javalab.Verification tout
```

Le starter compile. Au début, les cas échouent volontairement parce que les méthodes lèvent UnsupportedOperationException. Ce n'est pas une panne. Corrigez un groupe à la fois. Ne changez pas les tests pour les faire réussir.

Dans IntelliJ, marquez src comme Sources Root, ouvrez Verification, lancez main avec un argument de programme (math, texte, tableau, console ou tout).

## Réutiliser

Conservez src/javalab. À l'atelier 5 ajoutez src/booktrack/model/Livre.java, src/booktrack/service/Bibliotheque.java, src/booktrack/ui/Main.java ; compilez aussi ces fichiers ou lancez Main depuis IntelliJ. JavaLab doit rester indépendant de booktrack. Au cours 02, vous déplacerez les packages vers src/main/java sans perdre les commits.

Le test console utilise des Scanner en mémoire : aucune saisie manuelle nécessaire lors des vérifications. Le groupe console doit terminer même à EOF.
