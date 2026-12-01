# 03 — BookTrack V3 : votre première application graphique

**Support : Cours_Java_03_V2_Interactif (112 diapositives).**  
**10 h indicatives · départ : votre tag booktrack-v2, pas un nouveau modèle.**

Votre bibliothèque console fonctionne. Votre mission est de la rendre utilisable par quelqu'un qui ne sait pas programmer. Vous transformerez des actions de console en événements graphiques, sans recopier la logique du métier.

[Kit JavaFX à intégrer](kit/) · [Contrat commun](../CONTRAT_BOOKTRACK.md) · [Recette](../RECETTE_BOOKTRACK.md)

## Atelier 1 — La fenêtre qui répond (75 min)

**Cours : chap. 1–2, diapos 5–31.**

- Ouvrez votre projet V2 et lancez ses tests. Relevez JDK et Maven ; ajoutez JavaFX au POM selon le kit, avec les dépendances controls et fxml. Le parcours commun est non modulaire.
- Dans une classe d'expérience FirstWindow, créez un Stage, une Scene, un VBox, un Label et deux Button. Le premier bouton incrémente un compteur affiché ; le second remet à zéro. Ajoutez un bouton Quitter. Expliquez pourquoi le gestionnaire n'est exécuté qu'au clic.
- Lancez avec le plugin JavaFX : depuis le projet étudiant, mvn -Djavafx.mainClass=booktrack.ui.FirstWindow javafx:run (si le package est booktrack.ui). Redimensionnez et vérifiez que les contrôles ne se superposent pas.
- Faites volontairement échouer le nom de classe de démarrage, lisez le message et corrigez.

**Preuve :** capture de fenêtre et commande de lancement ; modèle V2 encore vert.  
**Défi + :** compteur de clics limité à 10 avec état désactivé ; ne bloquez pas le thread avec une boucle d'attente.  
**Checkpoint :** je sais distinguer fenêtre, scène, nœud et événement.

## Atelier 2 — Le concours de maquettes (75 min)

**Cours : chap. 3, diapos 32–45.**

Un lecteur pressé veut rechercher « Dune », corriger le titre d'une fiche, voir son état et supprimer un exemplaire sans ambiguïté. Dessinez deux maquettes, faites-les essayer sur papier à un binôme, puis choisissez la plus claire.

```mermaid
flowchart TB
    S["Stage : fenêtre BookTrack"] --> C["Scene"]
    C --> B["BorderPane"]
    B --> T["Top : titre + recherche"]
    B --> L["Left : ListView de livres"]
    B --> F["Center : formulaire et CheckBox"]
    B --> D["Bottom : actions + statut"]
```

- Construisez le layout en Java (pas encore FXML), en combinant BorderPane, VBox, HBox et éventuellement GridPane.
- Prévoir le cas liste vide, résultat absent, sélection, message de succès et erreur. Aucun bouton uniquement symbolique sans libellé accessible.
- Testez 640×420, 900×560, fenêtre agrandie et clavier seul. Les dimensions sont des scénarios, pas une obligation de taille fixe.

**Preuve :** maquettes annotées, avis du binôme, trois captures.  
**Défi + :** comparer une version à coordonnées absolues avec une version utilisant des conteneurs. Expliquer le redimensionnement.

## Atelier 3 — FXML : le mystère du bouton silencieux (90 min)

**Cours : chap. 4, diapos 46–60.**

- Reproduisez une petite fenêtre en Scene Builder et chargez-la depuis les ressources via FXMLLoader. Comparez au fichier FXML minimal du kit ; un fichier FXML est une description de vue, pas le métier.
- Puis intégrez le kit BookTrack (App, MainFx, contrôleur, FXML, CSS). Le contrôleur contient des points TODO. Les identifiants fx:id et méthodes onAction doivent correspondre.
- Déclenchez sur une branche locale trois pannes : mauvais chemin de ressource, fx:id incohérent, onAction introuvable. Pour chaque panne : diagnostic et réparation. Ne laissez pas ces défauts actifs.
- Repérez quand initialize est appelé ; il est exécuté par loader.load, avant setBibliotheque. Il ne doit pas appeler le service avant injection. Gardez une seule méthode initialize.

**Preuve :** fenêtre chargée, trois tickets d'erreur, diagramme du chargement.  
**Défi + :** expliquer la différence entre fx:id, id CSS et styleClass ; ajouter une feuille de style sans logique métier.

## Atelier 4 — Les événements et le livre sélectionné (120 min)

**Cours : chap. 5, diapos 61–72.**

- Peuplez la bibliothèque mémoire avec Dune, Solaris et un deuxième Dune distinct. Affichez ListView<Livre> via ObservableList.
- Ajoutez un listener sur selectedItemProperty : une sélection remplit les champs, null les vide. Désactivez Modifier/Supprimer sans sélection.
- Reliez les boutons Ajouter, Modifier, Supprimer à des méthodes @FXML. Les méthodes appellent Bibliotheque ; elles ne manipulent pas directement sa liste privée.
- La suppression vise l'instance sélectionnée, pas le premier livre dont le titre ressemble. Demandez confirmation par Alert et ne supprimez rien si elle est annulée.
- Pour chaque action, dessinez le trajet « événement → contrôleur → métier → affichage ».

**Preuve :** deux titres identiques, supprimer le deuxième ne supprime pas le premier ; aucune exception à la désélection.  
**Défi + :** tester l'usage clavier, et comparer handler d'action et listener de propriété. TableView en extension, ListView dans le socle.

## Atelier 5 — Formulaires, filtres et bugs d'affichage (120 min)

**Cours : chap. 6–7, diapos 73–97.**

- Faire évoluer Livre V2 : titre et auteur modifiables uniquement via des méthodes métier validées. modifier(titre,auteur,lu) valide les deux textes **avant** de changer l'état. Ajouter renommer(titre). Copier le test LivreModificationTest fourni ; les anciens tests doivent rester verts.
- Refusez un titre/auteur blanc dans le formulaire et le modèle ; la case « Déjà lu » doit modifier l'état du livre créé ou édité. En cas d'échec, conservez la saisie.
- Reliez rechercheField à une FilteredList et réutilisez TexteUtils.contientSansCasse. Filtre vide = tous les titres. Ne modifiez pas la liste métier pour filtrer.
- Reproduisez un bug : filtrer "dune", renommer Dune en Solaris. refresh seul change éventuellement le libellé, mais ne garantit pas la réévaluation du prédicat. Recalculer le filtre via une nouvelle synchronisation ou un nouveau prédicat.
- Affichez succès/erreur textuels (la couleur ne suffit pas) et préservez autant que possible la sélection.

**Preuve :** test d'édition atomique, cas invalide, état coché, filtre avant/après, captures.  
**Défi + :** recherche par titre OU auteur, insensible à la casse ; comparaison accentuée documentée (ne pas imposer de suppression d'accents dans la V3).

## Atelier 6 — Démonstration à un vrai utilisateur (120 min)

**Cours : chap. 8, diapos 98–112.**

Finalisez BookTrack V3 : liste, recherche, création, modification, suppression avec confirmation, état lu/non lu, messages et état vide. Aucune base SQL. Une fermeture et réouverture revient aux données de démonstration ; c'est un défaut volontaire qui motivera le prochain support.

- Faites tester six cas nominaux et six cas défavorables par un autre étudiant.
- Le testeur doit pouvoir lancer avec le README et utiliser l'écran sans consigne orale. Relevez une hésitation ergonomique et un défaut reproductible.
- Réparez, rejouez les tests de V2 et V3, puis taguez booktrack-v3.
- En 60 secondes, montrez une règle métier qui fonctionne à la fois avec la console et le formulaire.

**Preuve :** README, capture de l'application, fiche recette, correctif versionné.  
**Défi + :** compteur visuel des livres à lire, filtre sur l'état, mode clair/sombre sans ajouter de dépendance complexe.

[Précédent](../02-poo-collections-tests/README.md) · [Suite : SQLite](../04-jdbc-sqlite/README.md) · [Accueil](../../README.md)
