# Environnement — deux cibles, plus l'archive

| Périmètre | JDK | JavaFX | Maven / dépendances |
|---|---|---|---|
| Supports desktop 01 à 05 | 27 | 27.0.1 à partir du support 03 | POM des kits, SQLite JDBC 3.54.1.0, JUnit 6.1.3 |
| Starter du projet intensif (support 06) | 25 LTS | 26 | POM parent et Docker Compose du dépôt de projet |
| Ancienne édition CinéDesk | 21 LTS | version de son POM | agrégateur historique racine |
| Contrôle JavaLab autonome | 21 ou supérieur | aucune | javac/java, Python 3 pour la validation du dépôt |

Les versions 27/27.0.1/6.1.3/3.54.1.0 sont celles des supports et des kits pédagogiques révisés, pas une affirmation de compatibilité vérifiée sur tous les postes. Vérifier téléchargement et disponibilité avant la séance. Si un couple stable alternatif est retenu par le formateur, fixer toutes les versions compatibles dans le POM, tester et documenter. Ne pas mettre à jour le starter 2027 en même temps.

## Vérifier

```sh
java -version
javac -version
mvn -version
git --version
```

Java et javac doivent correspondre à la cible. Maven annonce son propre JDK : vérifier JAVA_HOME, Project SDK, Maven Runner. IntelliJ et Scene Builder peuvent être configurés séparément. Prévoir un outil d'inspection SQLite, Docker/Compose et curl pour le support 06. Tous les fichiers sont UTF-8.

## Démarrer selon votre support

- 01 : [starter JavaLab](../parcours/01-fondamentaux/starter/README.md) ; aucun Maven nécessaire.
- 02 : [kit Maven/JUnit](../parcours/02-poo-collections-tests/kit/README.md), à fusionner avec votre projet.
- 03 : [kit JavaFX](../parcours/03-javafx/kit/README.md), mvn javafx:run depuis votre projet.
- 04 : [kit JDBC](../parcours/04-jdbc-sqlite/kit/README.md) ; fichier de test temporaire.
- 05 : [fiche jpackage](../parcours/05-livraison/PACKAGING.md), à vérifier sur l'OS cible.
- 06 : [starter 2027](https://github.com/AstrowareConception/BTS-SIO-Java-Projet-2027/blob/main/starter-kit/README.md) (JDK 25), trois processus.

## Dépannage

| Symptôme | Vérifier |
|---|---|
| release version non supportée | ligne Java version de mvn -version |
| JavaFX runtime missing | plugin, mainClass, JDK et dépendances ; ne pas lancer un JAR incomplet |
| Location is not set | ressource classpath et nom réel du FXML |
| No suitable driver | pilote Xerial, Maven et package |
| SQLite no such table | fichier réellement ouvert et initialisation |
| API ne démarre pas | DB, ports, logs, JDK du starter |
| Tests rouges | différencier compilation/dépendance et TODO attendu ; ne pas désactiver pour masquer |

Ne commitez aucun secret, jeton, base utilisateur, certificat privé ni fichier .env réel. Utilisez des données fictives. Les expérimentations destructrices se font dans des copies jetables.
