# Kit à intégrer au projet BookTrack V1

Ce dossier ne contient volontairement ni Livre ni Bibliotheque : vos classes V1 sont la base du cours. Copiez le pom.xml à la racine de votre dépôt étudiant ; déplacez vos sources dans src/main/java ; copiez le dossier src/test/java dans le vôtre.

Packages imposés pour les tests : booktrack.model.Livre, booktrack.service.Bibliotheque. Le modèle V2 est décrit dans le [contrat](../../CONTRAT_BOOKTRACK.md). Les tests sont actifs et peuvent être rouges : implémentez progressivement, sans modifier les assertions pour masquer un défaut.

```sh
mvn -Dtest=LivreTest test
mvn -Dtest=BibliothequeTest test
mvn test
```

JDK 27 de référence. Les tests n'exigent pas d'API propre à 27. Les versions Maven/JUnit reprennent le kit du cours interactif ; ne remplacez pas le pom du starter Spring Boot (support 06) par celui-ci.
