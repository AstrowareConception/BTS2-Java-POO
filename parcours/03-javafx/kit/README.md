# Kit JavaFX à fusionner avec votre projet V2

Il ne s'agit pas d'un projet autonome : il contient uniquement ce qu'il faut ajouter/remplacer. Vos sources JavaLab, Livre, Bibliotheque, Main console et les tests V2 restent dans le dépôt étudiant.

1. Assurez-vous que mvn test réussit sur V2.
2. Fusionnez le POM fourni avec votre POM (conservez les dépendances personnelles justifiées). Le POM contient JUnit, JavaFX controls/fxml, les plugins compiler, Surefire et JavaFX.
3. Copiez src/main/java/booktrack/ui/{App,MainFx,BibliothequeController}.java et src/main/resources/booktrack/ui/. Adaptez les packages si vous avez fait un autre choix.
4. Le contrôleur présente une maquette, pas le comportement attendu : les gestionnaires TODO et la synchronisation sont à compléter.
5. Pour l'atelier 5, ajoutez le test LivreModificationTest après avoir annoncé les nouvelles signatures dans Livre.

```sh
mvn -DskipTests compile
mvn javafx:run
mvn test
```

Le projet est non modulaire. Ne créez pas module-info.java pour ce kit. FXML charge booktrack.ui.BibliothequeController ; loader.load() précède setBibliotheque. Les méthodes et champs privés liés à FXML sont annotés @FXML.

Le point d'entrée de packaging futur sera booktrack.ui.MainFx, qui ne dérive pas de Application. Le main de console V2 reste distinct. Versions JDK 27 / JavaFX 27.0.1, telles que dans le cours ; vérifiez leur disponibilité dans votre environnement avant une séance. Si le formateur choisit un autre couple validé, modifiez les propriétés de façon cohérente et consignez ce choix.
