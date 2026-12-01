# Kit à intégrer — BookTrack V4

Copiez les fichiers sous src/main/java/booktrack/repository et src/test/java dans le projet V3. Les sources Livre et l'UI restent les vôtres. Ajoutez à dependencies du POM V3 :

```xml
<dependency>
  <groupId>org.xerial</groupId>
  <artifactId>sqlite-jdbc</artifactId>
  <version>3.54.1.0</version>
</dependency>
```

Le pilote et les versions correspondent aux exemples du support 04. Le POM V3 conserve controls, fxml et JUnit. Ajouter le constructeur Livre(Long id,String titre,String auteur,boolean lu) et getId() (Long), conformément au [contrat](../../CONTRAT_BOOKTRACK.md). Les méthodes TODO du repository ne sont pas des réponses ; écrire leur SQL et leur mapping.

Copiez schema.sql sous src/main/resources/booktrack/db/schema.sql si vous souhaitez charger la ressource ; ou utilisez le text block du cours. Ne chargez pas ce fichier avec un chemin src/main/resources dépendant du dossier de lancement.

```sh
mvn -Dtest=LivreRepositoryTest test
mvn test
mvn javafx:run
```

Le test JUnit commence rouge tant que initialiser et les opérations CRUD ne sont pas réalisées. Il utilise un fichier dans @TempDir, et non :memory:, car le repository ouvre une connexion par opération. Les erreurs attendues ne sont pas des échecs de l'environnement de travail. Ne lancez pas la recette sur les données personnelles.
