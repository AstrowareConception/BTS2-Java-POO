# Traçabilité de la refonte — 30 anciens ateliers, 36 nouveaux

L'ancienne édition utilisait CinéDesk et cinq séries autonomes. Le nouveau parcours suit les six supports interactifs et le modèle BookTrack. Les anciens énoncés et starters sont **conservés sans suppression** : [archive CinéDesk](../exercices/README.md). Ils sont utiles pour changer de contexte ou aller plus loin, mais les contrats métier ne sont pas interchangeables.

| Ancien atelier | Nouvelle activité | Traitement |
|---|---|---|
| 01-1 Autopsie de programmes | [S01-1](../parcours/01-fondamentaux/README.md) | 6 défauts, prédiction et diagnostic conservés |
| 01-2 Billetterie | S01-2 | tarifs en centimes, frontières conservées ; réutilisation JavaLab |
| 01-3 Menus | S01-4/6 | Scanner robuste, EOF, sélection BookTrack |
| 01-4 Musée des algorithmes | S01-3/4 + défis | Fibonacci, premiers, PGCD/Syracuse ; crible/dichotomie en bonus |
| 01-5 Statistiques catalogue | S01-4/5/6 | tableaux, chaînes, tri sur copie, pages et passage aux objets |
| 01-6 Récursivité et console | S01-4/6 + défis | récursivité/labyrinthe facultatifs ; projet console BookTrack |
| 02-1 Objets et identité | [S02-1](../parcours/02-poo-collections-tests/README.md) | références ; equals/hashCode en découverte optionnelle |
| 02-2 Encapsulation/invariants | S01-5, S02-2 | invariants Livre plutôt que Movie ; règles CinéDesk conservées pour transfert |
| 02-3 UML | S02-2 et S04-02 | association, séquence, modèle données ; salles/séances en bonus |
| 02-4 Polymorphisme | S02-4 | Descriptible ; PricingPolicy en bonus |
| 02-5 God Object | S02-6 | refactorisation de Main et séparation responsabilités |
| 02-6 Domaine CinéDesk | S02-6 + défis | domaine BookTrack, tests ; Director/Review/objets-valeurs en extension |
| 03-1 Collections | S02-3 | List/ArrayList obligatoires ; Set/Map/HashSet en bonus |
| 03-2 Génériques/lambdas/streams | S02-3/4 + défis | génériques, interfaces ; streams et Result<T> en prolongement ancien |
| 03-3 CSV/fichiers/dates | S02-5 + S05-3 | import/export avancé facultatif, fichier de préférences dans le socle |
| 03-4 TDD | S02-5 | tests AAA, rouge/vert ; recommandations et paramétrés en extension |
| 03-5 Maintenance | S02-6, S03-5, S05-4 | tickets, filtre, non-régression et revue |
| 03-6 Noyau industrialisé | S02-6, S05-2/4 | cœur testé, Maven et CI ; seuils 20/30 tests anciens non imposés au socle |
| 04-1 UX | [S03-2](../parcours/03-javafx/README.md) | deux maquettes, test utilisateur, redimensionnement |
| 04-2 FXML/contrôleurs | S03-3/4/5 | ListView au lieu de TableView, filtre, injection après load |
| 04-3 Modèle relationnel | [S04-2/3](../parcours/04-jdbc-sqlite/README.md) | schéma livres ; jointures/index CinéDesk en extension |
| 04-4 Repository/transaction | S04-4/5 | CRUD id, paramètres, clé, rollback |
| 04-5 Tests/packaging | S04-6, [S05-4/5](../parcours/05-livraison/README.md) | réouverture, sauvegarde et recette native séparées |
| 04-6 CinéDesk Desktop | S03-6, S04-6, S05-6 | trois jalons BookTrack, exigences avancées en extension |
| 05-1 Contrat REST | [S06-1](../parcours/06-spring-rest-jpa/README.md) | ressources /api/assets réelles, contrat et idempotence |
| 05-2 API Spring Boot | S06-2/3 | lecture et évolution du véritable starter ; ancien starter API Movie facultatif |
| 05-3 Validation/erreurs/pagination | S06-3/4/6 | cas défavorables, taille de page, titre, statuts ; CRUD complet en évolution |
| 05-4 Client JavaFX | S06-4 | HttpClient asynchrone, timeout, état visuel, panne |
| 05-5 Sécurité/tests/déploiement | S06-5/6, S05-6 | rôles, fichiers, CI ; production TLS et déploiement approfondis au projet |
| 05-6 Changement/soutenance | S06-6, S05-6 | évolution courte, test, preuves et restitution formative |

**Décisions explicites :** la nouvelle série 03 est consacrée à JavaFX seul ; JDBC a sa propre série 04 ; la livraison a sa série 05 ; Spring Boot utilise le starter du projet 2027. Les exercices avancés de l'archive restent disponibles, mais les anciens quotas et technologies ne sont plus des prérequis obligatoires.

Chaque nouveau README indique les chapitres et plages de diapositives du support révisé. Voir le [contrat cumulatif](../parcours/CONTRAT_BOOKTRACK.md) pour les changements de signature entre V1, V2, V3 et V4. Les durées et le niveau des défis sont des choix pédagogiques, ajustables par l'enseignant.
