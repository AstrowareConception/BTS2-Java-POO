# 02 — BookTrack V2 : une application qui résiste aux erreurs

**Support : Cours_Java_02_V2_Interactif (118 diapositives).**  
**13 h indicatives · conserver le dépôt et la boîte à outils du cours 01.**

Le client nous signale des anomalies : un même livre apparaît deux fois parce que la même instance a été ajoutée, un appelant a vidé la liste interne, deux livres de même titre sont confondus. Le but de cette série est de faire évoluer l'application, non de fabriquer une autre application.

[Contrat métier V2–V4](../CONTRAT_BOOKTRACK.md) · [Kit Maven et JUnit](kit/) · [Recette](../RECETTE_BOOKTRACK.md)

## Atelier 1 — Deux livres identiques… vraiment ? (90 min)

**Cours : chap. 1, diapos 3–18.**

- Reprendre Livre de V1. Faire un commit de transition : le parcours commun adopte le modèle réduit Livre(titre,auteur), lu. Le nombre de pages reste dans le tag V1 ; ne détruisez pas des données réelles. En V2, les noms de méthodes canoniques sont marquerLu et marquerNonLu. Renommez tous les appelants et tests ensemble ; vous pouvez temporairement conserver les anciens noms comme délégation, puis les retirer. Les pages peuvent être conservées en extension si propagées jusqu'à la V4.
- Créer a et b par deux new avec les mêmes valeurs, c=a. Marquer c lu. Prédire a.isLu(), b.isLu(), a==c, a==b avant d'exécuter.
- Redessiner le schéma mémoire quand c est réaffectée à b.
- Ne pas redéfinir equals/hashCode dans le socle : l'identité par référence suffit pour ce jalon. Dans une classe d'essai indépendante, comparer une égalité par valeur à l'identité par référence.

**Attendu :** true, false, true, false pour le premier scénario.  
**Preuve :** code et schéma, tag V1 intact, commit d'adaptation.  
**Défi + :** expliquer pourquoi un champ mutable dans hashCode peut rendre un objet introuvable dans un HashSet. Réservé à la découverte ; pas nécessaire à BookTrack.

## Atelier 2 — La bibliothèque qu'on ne peut plus vider (120 min)

**Cours : chap. 2, diapos 19–37.**

- Formaliser les invariants : titre et auteur non nuls/non blancs, lu initialement false. Refuser les entrées invalides par IllegalArgumentException, normaliser les textes.
- Déclarer la collection private final List<Livre>. Reproduire sur une copie de travail le défaut getLivres().clear() lorsque getLivres retourne la liste interne. Corriger avec List.copyOf.
- Interdire l'ajout de null et de la même instance deux fois ; accepter deux objets distincts qui ont le même titre. Utiliser contains avec l'égalité par défaut (ne pas redéfinir equals dans le socle).
- Tester la liste retournée : tentative de clear rejetée, taille interne inchangée ; muter l'état d'un Livre partagé pour constater qu'il ne s'agit pas d'une copie profonde.
- Dessiner un diagramme de classes avec association Bibliotheque 1 → 0..* Livre ; expliquer pourquoi le cycle de vie d'un Livre ne justifie pas une composition UML obligatoire. Ajouter une séquence de création.

**Preuve :** scénario d'attaque avant/après, contrat, diagramme et tests.  
**Défi + :** CinéDesk : modéliser Film/Séance/Salle et l'interdiction de chevauchement sur papier ; réinvestissement UML de l'ancien atelier 02-03, sans imposer de hiérarchie complexe.

## Atelier 3 — Le marché des collections (120 min)

**Cours : chap. 3, diapos 38–53.**

- Créer trouverParTitre(String titre), qui retourne le premier titre égal sans tenir compte de la casse, null si absent (null en entrée refusé explicitement).
- Écrire retirerParTitre(String titre) : retire uniquement la première occurrence, true si retirée. Ce contrat sert aux exercices ; le menu peut garder la sélection numérotée. Ajouter retirer(Livre choisi) par identité pour le futur écran.
- Réutiliser TexteUtils.contientSansCasse pour une recherche par fragment qui retourne une nouvelle liste, sans modifier l'ordre du catalogue. Ne pas confondre les deux contrats.
- Écrire nombreDeLivres, compterLivresLus et compterNonLus. Démontrer trois livres dont deux Dune, un lu, un non lu. Tester casse, vide, titre absent et doublons.
- Provoquer get(0) sur une liste vide, puis expliquer l'indice invalide. Comparer List.of et ArrayList.

**Preuve :** jeux d'essai avec sorties exactes, invariants maintenus.  
**Défis + :** choisir List/Set/Map pour une file de lecture, genres uniques et recherche par identifiant ; écrire un tri sur copie, comparer boucle et stream seulement après le socle. Les défis génériques avancés ne sont pas requis.

## Atelier 4 — Le polymorphisme, pas les if sur les types (120 min)

**Cours : chap. 4, diapos 54–67.**

L'exposition veut présenter aussi des magazines. Définissez Descriptible avec String decrire(). Faites implémenter ce contrat par Livre et Magazine, puis parcourir une List<Descriptible>. Une seule boucle, deux comportements, aucun instanceof.

- Expliquer interface, implémentation, redéfinition et surcharge.
- Écrire deux descriptions différentes. Provoquer une faute de signature et observer ce que signale @Override.
- Dessiner une réalisation d'interface UML. Sur une classe d'essai, créer Publication puis une spécialisation ; justifier si l'héritage apporte réellement quelque chose.
- Faire le lien oral avec un futur gestionnaire d'événements JavaFX. Magazine reste un exercice : pas d'obligation de le persister dans BookTrack.

**Preuve :** exécution avec au moins deux types et diagramme.  
**Défi + :** retrouver la billetterie du cours 01 sous forme de politiques tarifaires (PricingPolicy) standard/étudiant/festival ; la solution ne fait pas de switch sur les classes. Ne pas introduire Spring ni d'annotation.

## Atelier 5 — Le menu indestructible et les premiers vrais tests (150 min)

**Cours : chap. 5–6, diapos 68–94.**

- Réutiliser ConsoleUtils : simuler "abc", choix hors bornes, EOF, titre inconnu. Traiter précisément les erreurs de saisie et de contrat. Ne jamais afficher un succès après un refus. Lire une stack trace et remonter à la première ligne de votre code.
- Migrer le projet vers la structure Maven : copier le pom.xml de kit à la racine du projet étudiant ; déplacer src/javalab et src/booktrack dans src/main/java en gardant les packages ; déplacer Verification hors des sources actives ou le conserver comme outil à lancer manuellement.
- Copier les tests publics de kit/src/test/java vers src/test/java. Ils sont volontairement actifs : certains échouent tant que le modèle V2 n'est pas complet. Exécuter d'abord mvn -Dtest=LivreTest test ; puis BibliothequeTest.
- Écrire un test AAA pour chaque règle : livre neuf non lu, changement d'état, titre/auteur blanc, liste vide, même instance refusée, titres dupliqués acceptés, recherche absente, suppression d'un seul doublon. Provoquer une régression dans une branche de travail, observer rouge puis restaurer vert.
- Ajouter des tests de vos méthodes JavaLab. Les cas de Verification peuvent être transposés en JUnit, pas recopiés en valeurs codées dans les méthodes.

**Preuve :** rapport Maven, test rouge puis vert, au moins 3 tests supplémentaires, historique Git.  
**Défi + :** import/export CSV UTF-8 sur un petit jeu de données jetable, choix assumé entre sous-ensemble CSV sans séparateur dans les champs et bibliothèque spécialisée ; ne pas modifier la collection si une ligne est invalide. L'import avancé, dates et streams de l'ancien cours restent des prolongements.

## Atelier 6 — Sauvetage du God Object et recette BookTrack V2 (180 min)

**Cours : chap. 7–8, diapos 95–118.**

Le menu initial commence à tout faire. Faites une revue avant/après : calcul dans le menu, validation dispersée, affichage dans les méthodes métier, duplication des recherches.

- Déplacez vers model les invariants, vers service les opérations sur les livres, vers ui l'affichage/saisie ; JavaLab conserve les transformations générales. Aucun println dans le modèle.
- Conserver le menu V1, ajouter recherche et retrait sans ambiguïté (par numéro ou objet sélectionné ; documenter le retrait par titre premier résultat comme exercice séparé). Conserver le statut lu/non lu. Ne pas inventer d'accès SQL.
- Utiliser Maven et JUnit, ajouter au moins douze tests significatifs au total, dont cas limites et non-régression. Documenter les responsabilités et l'ordre du catalogue.
- Rejouer les cas de recette V2 ; échange de projet en binôme. Démontrer qu'un autre Main pourrait appeler le modèle sans interface.
- Tag booktrack-v2 après recette ; conserver une version du schéma UML.

**Preuve :** diagramme avant/après, build/test, README et ticket corrigé.  
**Défi + :** refactoriser une version CinéDesk avec exporteur par interface et repository mémoire ; créer CI pour le projet étudiant une fois les tests verts ; tests supplémentaires d'objets-valeurs seulement en autonomie.

[Précédent](../01-fondamentaux/README.md) · [Suite : JavaFX](../03-javafx/README.md) · [Accueil](../../README.md)
