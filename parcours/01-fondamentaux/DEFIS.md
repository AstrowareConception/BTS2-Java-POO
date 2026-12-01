# Le cabinet des curiosités — 12 défis + Java

**Facultatif.** Choisir un défi après le socle. Le but est de s'amuser avec le raisonnement, puis d'en faire une méthode réutilisable dans une classe CuriositesUtils (même package javalab). Chaque défi : prédire, écrire un contrat, coder, tester les cas fournis et deux cas personnels. Ne pas lire des solutions externes avant d'avoir tracé un exemple.

| Niveau | Défi | Notions |
|---|---|---|
| 1 | 01–04 | conditions, boucles, chaînes |
| 2 | 05–08 | méthodes, tableaux, bornes |
| 3 | 09–12 | recherche, simulation, récursivité (extension) |

## 01 — Le tour de magie 1089

Prendre un entier à trois chiffres dont les chiffres extrêmes diffèrent d'au moins 2 (ex. 532). Inverser les chiffres (235), soustraire le plus petit du plus grand (297), inverser sur exactement trois chiffres (792), additionner (1089). Écrire inverserTroisChiffres(int n) et tour1089(int n). Les zéros à gauche comptent dans l'inversion. Refuser les entrées hors contrat. Vérifier 532, 942 et 123 (écart 2) ; refuser 515 et 121. Trouver au moins dix entrées, pas de valeur 1089 codée en dur.

## 02 — Le nombre de Kaprekar

Sur quatre chiffres décimaux, avec au moins deux chiffres différents, trier les chiffres par ordre croissant et décroissant, soustraire les deux nombres, répéter. Les zéros initiaux sont significatifs. Par exemple 3524 → 3087 → 8352 → 6174 ; 6174 est un point fixe. Méthode kaprekarEtapes(int n) pour 0..9999 hors quatre chiffres identiques ; compter les transformations jusqu'à 6174, départ 6174 → 0. Limite de 20 étapes, -1 si non atteint. Refuser 1111 et 0. Réutiliser copieTriee ou un tri écrit par vous.

## 03 — La machine à nombres parfaits

Un entier parfait positif est égal à la somme de ses diviseurs positifs strictement inférieurs à lui. 6 = 1+2+3. Implémenter estParfait(int n) sur 1..100000 (1 n'est pas parfait). 6, 28, 496 vrais ; 12 faux. Afficher tous les parfaits ≤10000. Défi supplémentaire : exploiter les paires de diviseurs et comparer le nombre de divisions.

## 04 — Écrire un message secret… qui ne sécurise rien

Chiffrer par décalage de César, uniquement lettres ASCII A–Z/a–z, conserver casse, chiffres et ponctuation. Décalage 0..25 ; déchiffrer en utilisant le décalage inverse. "Zèbre!", +1 → "Aècsf!" ; "Az-9", +1 → "Ba-9". Refuser un texte null. Préciser que c'est un jeu historique, pas un chiffrement moderne sûr. Vérifier le retour au texte original pour plusieurs décalages.

## 05 — Les ISBN de BookTrack

Un ISBN-13 contient 13 chiffres. Les douze premiers reçoivent alternativement les poids 1 et 3 ; le chiffre de contrôle est celui qui rend la somme totale multiple de 10. Écrire estISBN13(String code) qui accepte seulement 13 chiffres ASCII (pas de tirets, pas de conversion en int). "9780306406157" valide ; "9780306406158" invalide ; "0000000000000" satisfait la somme mais n'est pas un ISBN attribué : la méthode ne vérifie que le format et la somme de contrôle. Null/longueur incorrecte → false. Réutilisation facultative dans une fiche Livre future, jamais comme id d'exemplaire.

## 06 — L'ordinateur qui compte en binaire

Écrire versBinaire(int n) pour 0..65535 en répétant la division par deux. 0 → "0", 13 → "1101", 255 → "11111111". Écrire depuisBinaire(String s) pour 1..16 chiffres 0/1 ; "00101" → 5 ; "102" refus. Ne pas utiliser Integer.toBinaryString ni parseInt(s,2) pour l'algorithme ; comparer ensuite avec ces méthodes standard comme oracle. Tester l'aller-retour.

## 07 — Une minuscule compression

Coder une suite de lettres ASCII majuscules par blocs (lettre puis nombre de répétitions). "AAABBCCCCA" → "A3B2C4A1", vide → vide, "AAAAAAAAAAAA" → "A12". Écrire aussi une décompression de ce format ; refuser nombre nul, lettre absente, valeur mal formée ou résultat dépassant 10 000 caractères. Ne pas prétendre que le résultat est toujours plus court. Défi : vérifier aller-retour sur dix entrées.

## 08 — Le code du distributeur

Utiliser l'algorithme de Luhn pour une chaîne de chiffres fictive : partir de la droite, doubler un chiffre sur deux en commençant par l'avant-dernier, soustraire 9 si le double dépasse 9 ; la somme doit être multiple de 10. "79927398713" valide, "79927398714" faux. Restreindre à 2..20 chiffres ASCII ; null ou caractère non numérique → false. Il s'agit d'une somme de contrôle, pas d'une validation d'une carte réelle ni d'un mécanisme de sécurité. N'utiliser que ces chaînes de test fictives.

## 09 — Un million de questions, combien de comparaisons ?

Créer un tableau trié d'entiers pairs 0,2,4… et comparer recherche linéaire et dichotomie pour trouver une valeur. Définir l'indice retourné, -1 si absent ; compter les comparaisons sur un tableau de 1024 valeurs, rechercher 0, 2046 et 1001. La dichotomie doit rétrécir une zone de recherche ; ne pas prétendre qu'un chronométrage unique prouve la complexité. Défi : doublons, renvoyer le premier indice.

## 10 — Trois portes, un choix

Simuler le jeu de Monty Hall : un prix derrière une porte, choix uniforme du joueur, présentateur connaissant le prix qui ouvre une autre porte perdante (choix aléatoire si deux possibles), comparaison rester/changer sur le **même tirage**. Utiliser Random avec une graine fixée pour reproduire une expérience (graine 42, 10000 manches). Les deux stratégies doivent être complémentaires à chaque manche ; le taux de changement doit être proche de 2/3 sur un grand nombre de manches, pas exactement fixé. Justifier les règles et ne pas coder le résultat théorique.

## 11 — Le jardin de Conway

Sur une grille finie, extérieur considéré mort, chaque cellule vivante survit avec 2 ou 3 voisins ; une morte naît avec exactement 3. Les autres meurent/restent mortes. Écrire prochaineGeneration(boolean[][] grille) en produisant une nouvelle grille rectangulaire ; ne pas modifier l'ancienne pendant le calcul. Tester sur une grille 5×5 le bloc 2×2 stable et trois cellules horizontales qui deviennent verticales puis reviennent. Extension JavaFX après cours 03 : afficher les cases, bouton Étape ; pas de boucle bloquante.

## 12 — Le labyrinthe impossible

Grille 2D rectangulaire de caractères : # mur, . libre, S départ unique, E sortie unique. Déterminer si E est atteignable par déplacements orthogonaux. Version récursive facultative : cas de base, limites, visite mémorisée ; une cellule ne doit pas être visitée indéfiniment. Tester S.E (accessible) et S#E (impossible), puis un labyrinthe avec boucle. Limiter la grille à 20×20 dans la première version ; une grande grille peut nécessiter un parcours itératif. Ne pas introduire ce sujet avant de maîtriser méthodes et tableaux.

[Retour au support 01](README.md) · [Laboratoire](../laboratoire/README.md)
