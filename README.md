# BTS SIO SLAM 2 — Java : du premier algorithme au logiciel livré

**Édition 2026/2027 — exercices alignés sur les six supports interactifs Java (01 V3, 02 à 06 V2).**

Bienvenue dans un parcours de **36 ateliers progressifs (64 h indicatives)**, avec des défis facultatifs, des expériences à prédire, des tests publics, des schémas et des incidents à résoudre. Vous construisez votre propre projet : chaque étape conserve le travail de la précédente.

## Votre mission

```mermaid
flowchart LR
    A["01 · JavaLab + BookTrack V1<br/>Console"] --> B["02 · BookTrack V2<br/>POO + JUnit"]
    B --> C["03 · BookTrack V3<br/>JavaFX + FXML"]
    C --> D["04 · BookTrack V4<br/>SQLite + JDBC"]
    D --> E["05 · BookTrack V5<br/>Livraison"]
    E --> F["06 · Starter 2027<br/>Spring Boot + REST + JPA"]
```

JavaLab est votre boîte à outils de méthodes Java réutilisables. BookTrack est votre bibliothèque personnelle : un vrai produit qui évolue du menu console jusqu'à une application graphique, persistante et distribuable. Le cours 06 transfère ces acquis vers le véritable starter du projet intensif de février 2027 ; ce n'est pas une migration directe de BookTrack.

## Choisir le support que vous suivez

| Support | Exercices | Durée indicative | Jalon |
|---|---|---:|---|
| 01 — Bases et premiers objets | [JavaLab et BookTrack V1](parcours/01-fondamentaux/README.md) | 12 h | Boîte à outils et menu console |
| 02 — POO, collections, tests | [BookTrack V2](parcours/02-poo-collections-tests/README.md) | 13 h | Modèle fiable et tests |
| 03 — JavaFX | [BookTrack V3](parcours/03-javafx/README.md) | 10 h | Fenêtre graphique |
| 04 — JDBC et SQLite | [BookTrack V4](parcours/04-jdbc-sqlite/README.md) | 12 h | Données persistantes |
| 05 — Maven, livraison | [BookTrack V5](parcours/05-livraison/README.md) | 8 h | Application livrable |
| 06 — Spring Boot, REST, JPA | [Passerelle projet 2027](parcours/06-spring-rest-jpa/README.md) | 9 h | Tranche client-serveur démontrée |
| | **Total indicatif** | **64 h** | |

[Défis et curiosités algorithmiques](parcours/01-fondamentaux/DEFIS.md) · [Laboratoire interactif](parcours/laboratoire/README.md) · [Contrat commun BookTrack](parcours/CONTRAT_BOOKTRACK.md) · [Recette cumulative](parcours/RECETTE_BOOKTRACK.md)

Les défis + sont des approfondissements facultatifs, à choisir selon votre rythme. Les notions au-delà du cours (récursivité, streams, CSV avancé, stratégies complexes…) ne bloquent pas le jalon principal.

## Démarrer dès maintenant

1. Télécharger ou cloner ce dépôt de ressources. Créer un dépôt **étudiant distinct**. Le cours 01 démarre sans Maven : copier le dossier [starter JavaLab](parcours/01-fondamentaux/starter/) dans ce dépôt et suivre son README.
2. Vérifier JDK, IDE et Git avec le [guide environnement](docs/ENVIRONNEMENT.md). La référence des supports desktop est JDK 27 ; le starter Spring Boot 2027 reste JDK 25 LTS. Les contrôles Java standard du dépôt peuvent aussi tourner sur JDK 21.
3. Construire les méthodes TODO de JavaLab. Les vérifications initiales sont volontairement rouges ; ne pas modifier les tests pour masquer un défaut.
4. Conserver les packages et le code d'un cours au suivant. Les kits des cours 02–04 sont des **fichiers à intégrer** dans votre projet, pas des solutions ni des projets complets indépendants.
5. Commencer chaque atelier par une prédiction, un exemple et un cas limite. Faire des commits courts et taguer les jalons validés booktrack-v1 à booktrack-v5 dans votre propre dépôt.

## Guide et preuves

- [Méthode de travail](docs/METHODE.md)
- [Plan des 64 heures](docs/PARCOURS_64H.md)
- [Guide enseignant et différenciation](docs/GUIDE_ENSEIGNANT.md)
- [Correspondance des 30 anciens ateliers avec la nouvelle édition](docs/CORRESPONDANCE_V1_V2.md)
- [Compétences du BTS](docs/COMPETENCES_BTS.md)
- [Journal de bord étudiant](docs/JOURNAL_DE_BORD.md)
- [Références](docs/REFERENCES.md)

## Validation du dépôt de ressources

```sh
bash bin/validate-parcours.sh
```

Ce contrôle vérifie la structure, les liens locaux, les XML/FXML, les durées, la compilation du starter JavaLab et les expériences autonomes. Il distingue le squelette volontairement incomplet d'une solution étudiant validée. Pour valider les kits Maven avec les signatures métier attendues, utiliser aussi bash bin/validate-kits.sh avec JDK 27 et accès aux dépendances Maven.

**Attention :** la racine pom.xml et bin/test-series.sh appartiennent à l'ancienne édition CinéDesk. Ils restent disponibles pour compatibilité historique et ne construisent pas votre nouveau BookTrack. Pour BookTrack, exécuter Maven à la racine de **votre propre projet** à partir du cours 02.

## Ancienne édition

Les 30 ateliers CinéDesk (septembre 2026) et leurs starters restent accessibles dans [exercices/](exercices/), comme banque de transfert ou approfondissement. Ils sont repérés comme archives et ne constituent plus le parcours à suivre en premier. Leur JDK 21, leurs packages et leurs tests ne doivent pas être mélangés avec BookTrack.

Le référentiel RNCP40792 guide les compétences visées ; les ateliers constituent des entraînements et des preuves possibles, pas une certification automatique ni un substitut à l'environnement technologique ou aux réalisations exigées par les textes applicables.
