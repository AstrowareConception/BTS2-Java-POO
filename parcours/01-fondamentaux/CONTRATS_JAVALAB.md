# Contrats de JavaLab — votre première bibliothèque de code

Chaque signature est stable : les exercices suivants et les vérifications s'appuient dessus. Les corps restent à programmer. Les classes appartiennent au package javalab. Les méthodes sont public static (une opération qui ne dépend pas d'un objet particulier). On parle en Java de méthodes, même quand elles jouent le rôle d'une fonction.

| Classe | Signature | Contrat et exemples |
|---|---|---|
| MathUtils | int tarifCinemaCentimes(int age, boolean etudiant, int heure) | âge ≥0 ; heure 0..23 ; priorité enfant, puis étudiant, matin -200 ; 13,true,11 → 550 |
| MathUtils | int nombreRayons(int livres, int capacite) | 0..100000 livres, capacité 1..100000 ; 7,2 → 4 ; 0,3 → 0 |
| MathUtils | int tempsLectureMinutes(int pages, int pagesParHeure) | 0..100000 pages ; 1..1000 pages/h ; arrondi supérieur ; 1,120 → 1 |
| MathUtils | String formatDuree(int minutes) | minutes ≥0 ; heures et minutes sur deux chiffres pour les minutes ; 142 → "2 h 22", 60 → "1 h 00", 5 → "0 h 05" |
| MathUtils | boolean estPremier(int n) | tout int ; n<2 → false ; 49 → false ; 97 → true |
| MathUtils | int fibonacci(int n) | 0..46, F(0)=0, F(1)=1 ; F(46)=1836311903 ; hors domaine refus |
| MathUtils | int pgcd(int a, int b) | non négatifs et pas tous deux zéro ; 0,8 → 8 |
| MathUtils | int syracuseEtapes(int depart) | départ 1..1000, long pour les calculs ; maximum 1000 transformations ; -1 si limite/débordement ; 6 → 8 |
| TexteUtils | String normaliserRecherche(String texte) | non null ; strip + casse basse avec Locale.ROOT ; "" autorisé ; "  DUNE " → "dune" |
| TexteUtils | boolean contientSansCasse(String texte, String recherche) | non null ; normalisation des deux ; fragment vide → true (filtre désactivé) |
| TexteUtils | boolean estPalindrome(String texte) | non null ; ignore la casse et les espaces ASCII ; texte vide après normalisation → true ; accents/ponctuation significatifs |
| TableauUtils | long somme(int[] valeurs) | non null ; somme vide=0 ; entrée inchangée |
| TableauUtils | double moyenne(int[] valeurs) | non null, non vide ; division décimale, pas entière |
| TableauUtils | int[] copieTriee(int[] valeurs) | non null ; nouvelle référence, ordre croissant, entrée inchangée, vide autorisé |
| ConsoleUtils | Integer lireEntierBorne(Scanner scanner, int min, int max) | scanner non null ; min≤max ; répète jusqu'à un entier dans l'intervalle ; null sur EOF ; ne ferme pas le scanner |
| ConsoleUtils | String lireTexteNonVide(Scanner scanner) | scanner non null ; répète jusqu'à un texte non blanc ; strip ; null sur EOF ; ne ferme pas le scanner |

Les arguments contraires à un contrat sont refusés par IllegalArgumentException. Pour estPremier, un entier négatif est une entrée valide dont le résultat est false. Pour la saisie, une entrée utilisateur incorrecte n'est pas une exception sortant de la méthode : la lecture recommence. Les messages exacts de ConsoleUtils sont libres ; ils doivent être utiles.

## Réemploi

| Méthode | Dans BookTrack | Plus tard |
|---|---|---|
| tempsLectureMinutes, formatDuree | estimation affichée de lecture | champ calculé facultatif |
| normaliserRecherche, contientSansCasse | recherche par fragment | FilteredList JavaFX |
| somme, moyenne | statistiques de pages, bonus V1 | rapport de statistiques si pages conservées |
| lireEntierBorne, lireTexteNonVide | menu | outil console uniquement, jamais dans JavaFX |
| estPremier, fibonacci, pgcd, syracuseEtapes, tarifCinemaCentimes | laboratoire culturel séparé | tests et entraînements de non-régression |

Un utilitaire générique n'a pas vocation à contenir une règle métier de Livre. La méthode marquerCommeLu appartient au Livre, pas à MathUtils.

## Exécuter des expériences en ligne

[Visualiser les références et les boucles avec Python Tutor](https://pythontutor.com/java.html). Les exercices se font dans votre projet : ne collez pas un projet complet ou de données personnelles dans un service externe. Le visualiseur n'est pas une JVM locale complète.

## Lancer le starter

Depuis le dossier starter : ouvrir src dans IntelliJ comme racine de sources, ou utiliser les commandes du [README de lancement](starter/README.md). Le harnais Java standard n'est pas JUnit ; il prépare le cours 02.
