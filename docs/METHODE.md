# Méthode de résolution et de débogage

## Avant le code

Reformuler le besoin, préciser entrées, sorties, règles, cas nominal et deux cas limites. Choisir la méthode à écrire et la preuve qui établira son résultat.

```mermaid
flowchart LR
    A["Comprendre"] --> B["Prédire"]
    B --> C["Coder peu"]
    C --> D["Exécuter"]
    D --> E["Observer"]
    E --> F["Corriger"]
    F --> D
    E --> G["Test + commit"]
```

Dans JavaLab, écrire un utilitaire indépendant, le tester puis l'appeler depuis un autre programme. Dans BookTrack, garder le modèle indépendant de l'interface et du stockage. Une signature partagée et un contrat explicite sont plus utiles qu'un copier-coller de code.

## Erreurs et tests

- Identifier compilation, exception d'exécution ou résultat faux.
- Lire la première cause et la première ligne de votre code ; reproduire avec le plus petit jeu d'essai.
- Débogueur : breakpoint, variables, Step Over, branches réelles ; une hypothèse à la fois.
- Support 01 : harnais Java standard et cas manuels ; les TODO provoquent volontairement des échecs.
- À partir du support 02 : JUnit, Arrange–Act–Assert, tests indépendants, nominal et cas limite. Le test doit échouer si la règle est violée. Ne pas supprimer l'assertion.
- Supports 03–05 : recette UI et stockage en plus du test automatique ; un build vert ne prouve pas une interface ou un package.
- Support 06 : distinguer statut HTTP, erreur réseau, résultat de base et accès aux fichiers.

## Réemploi et Git

Conserver le projet et les jalons. Un commit exprime une intention ; le tag identifie un état vérifié, pas une promesse. Créer une branche locale pour un incident ou une évolution, puis vérifier avant de fusionner. Ne pas publier de secrets, solutions intégrales dans le dépôt de cours ou bases utilisateur.

[Journal](JOURNAL_DE_BORD.md) · [Recette BookTrack](../parcours/RECETTE_BOOKTRACK.md) · [Retour](../README.md)
