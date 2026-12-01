# Guide enseignant — animer et différencier

## L'enjeu pédagogique

Le nouveau parcours suit les six PowerPoint interactifs, dans leur ordre. Les 36 ateliers servent à faire agir ; le nombre d'heures est une proposition, pas un programme à dérouler mécaniquement. Les anciens CinéDesk restent accessibles pour transfert, sans mélanger leurs règles et celles de BookTrack.

## Conduite proposée

1. **Accroche (3–5 min)** : lancer un incident visible, demander une prédiction individuelle.
2. **Apport bref** : lire les slides correspondantes, faire varier une donnée dans le [laboratoire](../parcours/laboratoire/README.md).
3. **Construction** : une petite fonctionnalité, un cas nominal et un cas limite.
4. **Revue croisée** : un étudiant ne doit pas être le seul à comprendre son code.
5. **Preuve** : démonstration de 60 secondes, test, commit, note de décision. En sortie, noter « acquis / à reprendre / défi » dans le journal.

### Adapter le rythme

- **Étudiant fragile :** fournir une seule signature, un tableau entrée/sortie, une trace partielle. Pour JavaLab, commencer par nombreRayons, tempsLectureMinutes, formatDuree, normaliserRecherche, contientSansCasse et les deux méthodes de saisie. Les curiosités (premiers, Fibonacci, PGCD, Syracuse), billetterie et tableaux peuvent être complétées ensuite, sans bloquer BookTrack.
- **Autonome :** tout le socle, tests et recette cumulative.
- **Rapide :** une variante du [cabinet des curiosités](../parcours/01-fondamentaux/DEFIS.md), ou un défi + lié à son jalon ; pas de framework supplémentaire avant la notion du cours.

Les méthodes TODO ne contiennent pas le corrigé. Les vérifications JavaLab sont publiques et prévues pour devenir vertes ; leur code technique (Runnable/lambda) est fourni comme harnais à utiliser, pas une notion à évaluer au support 01. JUnit débute au support 02. Les tests BookTrack sont actifs dès leur intégration et peuvent échouer au départ : ne pas confondre rouge pédagogique et échec d'installation. Préparer l'environnement JavaFX/JDBC sur les postes avant les séances ; les kits sont des surcouches à fusionner avec les sources des étudiants.

### Jalons à vérifier

| Sortie | Questions à poser | Preuve |
|---|---|---|
| 01 | Montrez deux appelants de la même méthode et une sélection hors bornes. | JavaLab + BookTrack V1 |
| 02 | Pourquoi deux Dune différents sont-ils autorisés ? | référence, test liste protégée |
| 03 | Que se passe-t-il si la sélection est null ? | formulaire, filtre, test |
| 04 | Quel id est modifié ? Que reste-t-il après redémarrage ? | SQL paramétré, test fichier |
| 05 | Un tiers peut-il lancer sans votre IDE ? | package, recette, guide |
| 06 | Où sont stockées règles, métadonnées et octets ? | HTTP, flux réel, droits |

## Évaluation formative (sur 20, barème interne proposé)

| Critère | Points | Indicateurs |
|---|---:|---|
| Analyse et contrats | 4 | besoin, cas limites, distinction erreurs |
| Fonctionnement et qualité | 6 | résultat conforme, séparation responsabilités, code lisible |
| Tests et diagnostic | 4 | preuves observables, non-régression |
| Réemploi / progression | 3 | JavaLab réutilisée, évolution sans repartir de zéro |
| Git, documentation, explication | 3 | commits cohérents, exécution expliquée |

Adapter à la séance ; ce barème ne se substitue à aucune grille officielle. Pour les étudiants déjà avancés, donner une évolution surprise courte plutôt que multiplier les fonctionnalités. Ne pas publier des corrections complètes sur un dépôt public destiné aux étudiants.

### Contrôle de l'édition

Vérifier JDK 27 et dépendances des cours desktop sur un poste, puis le starter 2027 avec JDK 25 sur un environnement distinct. Avant JavaFX, vérifier un vrai démarrage de fenêtre ; avant SQLite, une vraie connexion ; avant packaging, tester sur l'OS cible. Les contrôles automatisés de ce dépôt valident des ressources d'exercice, pas des logiciels étudiants terminés.
