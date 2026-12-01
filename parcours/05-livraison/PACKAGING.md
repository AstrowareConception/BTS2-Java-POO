# Fiche d'atelier — du JAR au logiciel exécutable

Cette procédure reprend l'approche non modulaire du support 05, adaptée aux packages du parcours. Elle est à **valider sur le système cible** ; ni les JMODS ni les dépendances natives ne sont universels. Ne pas considérer les commandes comme preuve d'un package déjà testé.

## A. Vérifier votre environnement

JDK 27 de référence et JavaFX JMODS 27.0.1 correspondant à l'OS et à l'architecture du JDK. Maven et les dépendances V4 (JavaFX, SQLite JDBC, transitives, JUnit en test). JAVA_HOME pointe vers le JDK sélectionné. Consulter [OpenJFX](https://openjfx.io/openjfx-docs/) et [jpackage](https://docs.oracle.com/en/java/javase/27/jpackage/).

```text
java -version
mvn -version
mvn clean verify
```

Vérifier le vrai nom du JAR dans target, le point d'entrée booktrack.ui.MainFx et l'existence de booktrack/ui/booktrack.fxml et styles.css dans le JAR. Le JAR ne contient pas les données utilisateur.

## B. Préparer l'input (exemple Windows PowerShell)

Se placer à la racine du projet étudiant. Les commandes suivantes supposent la version Maven 1.0.0 ; avant le tag, adapter le nom réel du JAR ou choisir un finalName explicite. Exécuter étape par étape et s'arrêter si une commande échoue.

```powershell
$inputDir = Join-Path (Get-Location) 'target\dist\input'
New-Item -ItemType Directory -Force $inputDir | Out-Null
Copy-Item 'target\booktrack-1.0.0.jar' $inputDir
mvn org.apache.maven.plugins:maven-dependency-plugin:3.8.1:copy-dependencies '-DincludeScope=runtime' '-DexcludeGroupIds=org.openjfx' "-DoutputDirectory=$inputDir"
```

JavaFX est fourni par le runtime construit avec les JMODS ; éviter de mélanger ses variantes natives dans input. Contrôler les JAR tiers et leurs transitives (notamment le pilote SQLite, éventuellement SLF4J selon version). Ne copier ni JUnit de test ni base utilisateur.

## C. Créer le runtime

Adapter C:\javafx-jmods-27.0.1 à votre emplacement. Utiliser un dossier de sortie neuf ; si vous reconstruisez, supprimer uniquement l'ancienne image générée après l'avoir identifiée. Ne pas effacer de données utilisateur.

```powershell
$fxMods = 'C:\javafx-jmods-27.0.1'
$modulePath = "$env:JAVA_HOME\jmods;$fxMods"
& "$env:JAVA_HOME\bin\jlink.exe" --module-path $modulePath --add-modules java.base,java.sql,java.logging,javafx.controls,javafx.fxml,jdk.unsupported --output target/runtime
& 'target\runtime\bin\java.exe' --list-modules
```

Cette liste de modules est un point de départ pour le projet du cours, à compléter selon les dépendances réelles. Un runtime personnalisé peut nécessiter d'autres modules.

## D. Créer l'image applicative

```powershell
& "$env:JAVA_HOME\bin\jpackage.exe" --type app-image --name BookTrack --input target/dist/input --main-jar booktrack-1.0.0.jar --main-class booktrack.ui.MainFx --runtime-image target/runtime --java-options '--add-modules=javafx.controls,javafx.fxml' --dest target/dist
```

Lancer l'exécutable BookTrack.exe situé dans target/dist/BookTrack. Si une dépendance n'est pas résolue, lire le diagnostic du lanceur (une construction de diagnostic avec console peut aider), examiner le fichier de configuration généré et le classpath effectif, puis adapter la distribution. Ne pas ajouter des DLL au hasard. Pour Linux/macOS, adapter chemins, séparateurs et exécutables et construire sur l'OS cible.

## E. Recette réelle

1. Fermer le projet de développement.
2. Lancer l'image sur une autre session ou machine compatible ; ajouter deux livres, dont un titre accentué.
3. Fermer et relancer : conserver les données ; modifier et supprimer l'un des deux.
4. Remplacer uniquement le package par une nouvelle version ; vérifier la conservation du dossier utilisateur.
5. Documenter JDK, OS, architecture, commandes, résultat, limites. Un build vert n'est pas une recette native.

Option : si un installateur est nécessaire, utiliser le type pris en charge sur l'OS (exe/msi, dmg/pkg, deb/rpm), après avoir validé app-image et installé les outils de packaging demandés.
