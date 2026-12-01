# 01 — Java : construisez votre propre boîte à outils

**Support : Java_01_Bases_POO_V3_Interactif (141 diapositives).**  
**12 h de socle indicatives · défis facultatifs hors budget · travail individuel et échanges en binôme.**

Vous ne repartez pas de zéro à chaque exercice. Votre premier produit est **JavaLab**, une petite bibliothèque de méthodes réutilisables. Votre deuxième est **BookTrack V1**, une bibliothèque de livres en console qui utilise réellement JavaLab.

```mermaid
flowchart LR
    A["Petits programmes"] --> B["JavaLab : méthodes réutilisables"]
    B --> C["Livre + Bibliotheque"]
    C --> D["BookTrack console"]
    D --> E["Cours 02 : fiabilité et tests"]
```

[Contrats JavaLab et jeux d'essai](CONTRATS_JAVALAB.md) · [12 défis facultatifs](DEFIS.md) · [Expériences interactives](../laboratoire/README.md) · [Dossier de départ](starter/) · [Fiche de recette V1](../RECETTE_BOOKTRACK.md)

> Ne lisez pas le squelette comme un corrigé. Les méthodes marquées TODO sont à écrire. Avant le chapitre 4, travaillez dans de petits main indépendants, puis extrayez les méthodes. Les interfaces, JUnit, JavaFX et SQL ne sont pas requis ici.

## Atelier 1 — Laboratoire d'incidents (60 min)

**Cours : chap. 1, diapos 8–23 ; débogage repris aux diapos 123–131.**  
**Objectif :** comprendre le compilateur, les types, la JVM et le lancement.

Le laboratoire d'une exposition informatique a reçu six fragments défectueux. Dans des fichiers séparés, prédisez le symptôme puis reproduisez, réparez et expliquez : point-virgule manquant, nom de variable de casse différente, variable locale non initialisée, division entière 7/2 donnant 3 alors qu'une étagère par tranche de deux livres en nécessite quatre, comparaison de deux chaînes construites séparément avec ==, accès à un tableau d'un élément à l'indice 1. Les deux derniers sont des découvertes guidées, à reprendre après les chapitres 2 et 4.

- Lancez un Hello Java dans IntelliJ puis par javac/java ; relevez le JDK utilisé.
- Une fois chaque défaut reproduit, corrigez-le sans changer le résultat fonctionnel. Pour l'indice, posez un breakpoint et observez le tableau.
- Créez votre dépôt étudiant et votre journal. Ne laissez pas les fragments volontairement non compilables parmi les sources actives.

**Preuve :** six lignes « prédiction / symptôme réel / cause / correction », avec une capture du débogueur.  
**Défi + :** échangez une septième erreur mystère.  
**Checkpoint :** je sais distinguer compilation, exception d'exécution et résultat faux. Les fragments sont regroupés dans la [fiche d'incidents](INCIDENTS.md).

## Atelier 2 — Billetterie Lumière et rayon impossible (90 min)

**Cours : chap. 2–3, diapos 24–48.**  
**Objectif :** types, constantes, division, conversions, conditions et tableau de décision.

Vous développez deux calculateurs. D'abord le cinéma du quartier : tarif normal 1200 centimes ; moins de 14 ans 750 ; à partir de 14 ans, étudiant 960 ; matin (heure de 0 à 11 inclus) encore 200 centimes de réduction. Un seul profil s'applique ; refuser âge négatif ou heure hors 0–23. Afficher un ticket lisible et ne jamais utiliser un double pour représenter le prix en centimes.

Puis BookTrack : estimer le nombre de rayons nécessaires (capacité strictement positive), et le temps de lecture en minutes arrondi au supérieur (pages non négatives, vitesse entière positive en pages/heure). Utilisez des entrées bornées de 0 à 100 000 pages et 1 à 1000 pages/heure pour rester dans les entiers de l'exercice.

**Jeux d'essai :** 13 ans étudiant à 11 h → 550 ; 14 ans étudiant à 12 h → 960 ; adulte non étudiant à 11 h → 1000 ; 7 livres / 2 → 4 ; 0 / 3 → 0 ; 101 pages à 60 pages/h → 101 min.  
**Preuve :** tableau de décision, code, trois cas supplémentaires dont un refus.  
**Défi + :** modifier les seuils sans recopier une constante ; comparer les erreurs d'arrondi d'une somme de décimaux et d'une somme en centimes.  
**Checkpoint :** un calcul exact ne dépend pas d'un affichage joli.

## Atelier 3 — Cabinet des curiosités numériques (120 min)

**Cours : chap. 3, diapos 42–57.**  
**Objectif :** écrire et tracer des boucles, conditions et compteurs.

Vous êtes chargé d'informatiser des curiosités pour une exposition scientifique. Écrivez un petit main par expérience, puis conservez-le pour l'atelier 4.

1. **Nombres premiers :** tester si un entier est premier (0 et 1 ne le sont pas), puis afficher ceux de 2 à 100. Ne pas confondre nombre impair et premier.
2. **Suite de Fibonacci :** F(0)=0, F(1)=1 ; afficher jusqu'à F(20), puis calculer F(n) pour 0 ≤ n ≤ 46. Prédire les cinq premières valeurs.
3. **PGCD d'Euclide :** pour deux entiers positifs ou nuls, sauf (0,0), répéter le reste jusqu'à zéro. Tracer 84 et 30.
4. **Syracuse / Collatz :** partir d'un entier 1..1000, remplacer un pair par n/2 et un impair par 3n+1 ; compter les transformations pour atteindre 1, avec un maximum de 1000 transformations et des calculs en long. Renvoyer -1 si la limite est atteinte ou si la prochaine opération déborderait. Il s'agit d'une expérimentation bornée, pas d'une preuve de la conjecture générale.

**Jeux d'essai :** 2 et 97 premiers, 1 et 49 non ; F(10)=55 ; PGCD(84,30)=6 ; Syracuse(1)=0 et Syracuse(6)=8.  
**Preuve :** trace de quatre boucles, comparaison de deux stratégies pour les nombres premiers.  
**Défi + :** crible d'Ératosthène (25 premiers ≤100), compteur d'opérations plutôt que mesure de temps isolée ; rechercher les entiers parfaits (6, 28).  
**Checkpoint :** je sais expliquer la condition d'arrêt et l'évolution des variables.

## Atelier 4 — JavaLab : la boîte à outils que vous gardez (120 min)

**Cours : chap. 4, diapos 58–70.**  
**Objectif :** méthodes statiques, paramètres, retour, tableaux, chaînes et réutilisation.

Dans le starter, complétez progressivement MathUtils, TexteUtils, TableauUtils et ConsoleUtils conformément aux [contrats](CONTRATS_JAVALAB.md). Une méthode de calcul ne lit pas Scanner et n'affiche rien ; l'interface console appelle la méthode puis affiche son résultat.

- Extrayez les calculs des ateliers 2 et 3 : tarif en centimes, rayons, durée de lecture, Fibonacci, PGCD, premier, Syracuse.
- Écrivez formatDuree(142) → "2 h 22", normaliserRecherche, contientSansCasse et estPalindrome. Pour le palindrome, le socle ignore les espaces ordinaires et la casse ; les accents et la ponctuation restent significatifs. Ne modifiez pas le texte stocké.
- Écrivez somme, moyenne et copieTriee sur des tableaux d'entiers. Gérez explicitement le tableau vide ; le tri ne change pas l'original.
- Créez une lecture robuste d'entier borné et de texte non blanc. Utilisez nextLine, hasNextLine et la conversion ; en fin de flux, retournez null plutôt que boucler indéfiniment.
- Exécutez les groupes de vérifications fournis : math, texte, tableau, console. Ajoutez vos propres cas limites.

**Preuve :** quatre classes, rapport de vérification et un petit menu JavaLab qui appelle les méthodes. Si vous avez besoin de plus de temps, privilégiez les méthodes réutilisées dans BookTrack (rayons, estimation, formatage, recherche et saisie) ; terminez les curiosités ensuite.  
**Défis + :** palindrome avec ponctuation/diacritiques, dichotomie sur tableau déjà trié (indice d'une occurrence ou -1), nombres d'Armstrong (153), récursivité (factorielle et Fibonacci sur petites bornes, cas de base explicite), labyrinthe sur grille avec visites mémorisées. Ces défis sont hors socle ; voir [anciens ateliers 01-04 et 01-06](../../exercices/serie-01-fondamentaux/README.md).  
**Checkpoint :** deux programmes différents appellent une même méthode au lieu de la recopier.

## Atelier 5 — Des fiches aux objets (150 min)

**Cours : chap. 5–6, diapos 71–110.**  
**Objectif :** classes, objets, références, constructeur et encapsulation.

Vos tableaux parallèles de titres, auteurs et pages ne possèdent plus la même taille. Modélisez un Livre et comparez la représentation procédurale à la représentation objet.

- Créez Livre dans le package booktrack.model, avec titre, auteur, nombrePages et lu privés. Le constructeur Livre(String titre, String auteur, int nombrePages) initialise lu à false. Refusez titre null/blanc, auteur null/blanc et nombrePages ≤0 ; normalisez les textes par strip. L'auteur obligatoire est un renforcement annoncé du socle V1, utile pour le passage en V2.
- Exposez getTitre, getAuteur, getNombrePages, isLu, marquerCommeLu et remettreALire. Aucun setter générique. Démontrer deux instances de même titre et une référence partagée.
- Réutilisez MathUtils.tempsLectureMinutes dans une présentation de fiche (pas dans la validation du modèle). Créez un affichage montrant l'état de lecture et les pages.
- Prédisez puis vérifiez : deux livres distincts Dune, une troisième variable pointant vers le premier, modification de l'état par cette dernière.

**Preuve :** schéma mémoire, deux refus et une transition lu/non lu ; capture de variables.  
**Défi + :** dessiner le diagramme de classes ; ajouter une règle de classification court/long à partir d'un seuil donné.  
**Checkpoint :** le modèle refuse une entrée invalide même sans menu.

## Atelier 6 — BookTrack V1, le premier vrai produit (180 min)

**Cours : chap. 7–8, diapos 111–141, notamment cahier des charges 133.**  
**Objectif :** assembler les objets et réutiliser JavaLab.

Créez Bibliotheque dans booktrack.service et Main dans booktrack.ui. La collection interne est privée et finale, de type List<Livre> avec ArrayList. Ajoutez des livres valides, refusez null. Le menu reprend le cours : 1 Ajouter (titre, auteur, pages de 1 à 100 000 dans la console), 2 Lister (numéros de 1 à n, état), 3 Marquer comme lu (numéro), 0 Quitter. Deux titres identiques sont autorisés. Un numéro affiché est une position, pas un identifiant persistant.

- Réutilisez ConsoleUtils pour la saisie et MathUtils pour l'estimation de lecture à une vitesse de 60 pages/h (ou afficher « estimation non disponible » si les pages sortent du contrat de JavaLab) ; TexteUtils pour une recherche bonus et TableauUtils pour des statistiques de pages. Aucun copier-coller des algorithmes JavaLab.
- Bibliotheque expose au minimum ajouter, une consultation permettant l'affichage sans mutation de la structure interne et marquerCommeLu(int numero) → boolean. Refusez les numéros hors bornes sans exception de parcours. Quittez proprement si le flux d'entrée se ferme.
- Exécutez la recette V1 : base vide, création, deux titres identiques, choix du second, choix 0 et hors bornes, pages invalides, saisie non numérique, EOF. Les cas 0/hors bornes concernent la sélection, pas le menu Quitter.
- Faites relire le programme par un binôme. Corrigez un défaut avec le débogueur.

**Livrable :** dépôt étudiant (JavaLab + BookTrack), README de lancement, 12 jeux d'essai, au moins six commits explicites, une preuve de réutilisation. Tag local booktrack-v1 après recette.  
**Défi + :** recherche par fragment sans casse, compter les non-lus, remettre un livre à lire, rapport texte en console. Export fichier et récursivité restent facultatifs.  
**Checkpoint :** je montre une V1 qui fonctionne et j'identifie ce que je vais conserver au cours 02.

[Suite : fiabiliser BookTrack](../02-poo-collections-tests/README.md) · [Retour au parcours](../../README.md)
