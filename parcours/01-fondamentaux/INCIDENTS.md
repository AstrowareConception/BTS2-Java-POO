# Laboratoire d'incidents — six fragments à réparer

Chaque fragment est indépendant. Créez un fichier Main.java distinct par incident. Copiez le fragment dans main, ajoutez les imports nécessaires, prédisez le symptôme. Les deux premiers et le troisième doivent être isolés car ils ne compilent pas. Ne recopiez pas les fragments volontairement incorrects dans votre projet final.

## 1 — Un ticket jamais affiché

```java
System.out.println("Bienvenue")
```
Attendu fonctionnel : le message s'affiche une fois.

## 2 — Java ne reconnaît pas le titre

```java
String titre = "Dune";
System.out.println(Titre);
```
Attendu : Dune.

## 3 — Le compteur fantôme

```java
int compteur;
System.out.println(compteur);
```
Attendu : zéro au démarrage.

## 4 — Une étagère en moins

```java
int livres = 7;
int capacite = 2;
int rayons = livres / capacite;
System.out.println(rayons);
```
Attendu : quatre rayons. Le code compile-t-il ? Le résultat est-il correct ? Tester aussi 0, 6 et 8 livres.

## 5 — Deux titres égaux qui ne le sont pas

```java
String a = new String("Dune");
String b = new String("Dune");
System.out.println(a == b);
```
Attendu fonctionnel : les textes sont identiques. Les références sont-elles identiques ? À reprendre lors de la découverte de String et des objets.

## 6 — Le livre hors du tableau

```java
String[] livres = {"Dune"};
System.out.println(livres[1]);
```
Attendu : afficher l'unique titre. Poser un breakpoint et examiner la longueur, les indices valides et la ligne incriminée.

## Rapport à remplir

| Incident | Prédiction | Symptôme observé | Cause | Correction | Cas vérifié |
|---|---|---|---|---|---|
| 1 | | | | | |
| 2 | | | | | |
| 3 | | | | | |
| 4 | | | | | |
| 5 | | | | | |
| 6 | | | | | |

[Expériences interactives](../laboratoire/README.md) · [Retour](README.md)
