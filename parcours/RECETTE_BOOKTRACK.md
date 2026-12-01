# Recette cumulative — BookTrack V1 à V5

Ce document est un **modèle à remplir** par l'étudiant. Un scénario prévu n'est pas un test exécuté. Consigner version/commit, OS, JDK, date, testeur, résultat réel et preuve. Utiliser uniquement des données fictives. Rejouer les cas applicables après chaque changement ; les règles qui évoluent entre jalons sont signalées.

## V1 — console

| ID | Action / données | Attendu | Obtenu / preuve |
|---|---|---|---|
| V1-01 | Lister catalogue vide | message explicite | |
| V1-02 | Ajouter Dune, Herbert, 412 | créé non lu | |
| V1-03 | Titre blanc | refus | |
| V1-04 | Auteur blanc | refus (renforcement de ce parcours) | |
| V1-05 | Pages 0 puis -2 | refus | |
| V1-06 | Ajouter un second Dune | deux entrées | |
| V1-07 | Marquer numéro 2 | seul le second est lu | |
| V1-08 | Sélection 0 ou 99 | refus sans exception | |
| V1-09 | Saisie abc puis valeur valide | nouveau choix demandé | |
| V1-10 | EOF pendant saisie | sortie propre | |
| V1-11 | Afficher estimation de lecture | appelle MathUtils | |
| V1-12 | Quitter menu 0 | arrêt propre | |

## V2 — modèle testé

| ID | Action | Attendu | Obtenu / preuve |
|---|---|---|---|
| V2-01 | créer Livre(titre,auteur) | lu false | |
| V2-02 | titre/auteur null ou blanc | IllegalArgumentException | |
| V2-03 | marquerLu puis marquerNonLu | true puis false | |
| V2-04 | ajouter null ou même référence deux fois | refus, taille inchangée | |
| V2-05 | ajouter deux instances de même titre | accepté | |
| V2-06 | getLivres().clear() | refus, taille inchangée | |
| V2-07 | trouverParTitre("dune") | premier Dune (casse ignorée) | |
| V2-08 | retirerParTitre sur deux Dune | retire le premier uniquement | |
| V2-09 | titre absent | null/false selon opération | |
| V2-10 | compteur lu/non lu | exact, même après modification | |
| V2-11 | filtre par fragment vide | tous, ordre inchangé | |
| V2-12 | mvn test | tests pertinents verts | |

Le test des pages V1 ne s'applique plus au modèle réduit V2 ; conserver sa preuve dans le tag V1. Pour l'extension pages, ajouter les tests correspondants à chaque version.

## V3 à V5 — interface et stockage

| ID | À partir de | Action | Attendu | Obtenu / preuve |
|---|---|---|---|---|
| R-01 | V3 | démarrer, catalogue mémoire d'essai | écran prêt | |
| R-02 | V3 | ajouter un livre valide | visible, état de CheckBox respecté | |
| R-03 | V3 | modifier titre/auteur/lu | état réel correct | |
| R-04 | V3 | sélectionner deux Dune successivement | détails du bon objet | |
| R-05 | V3 | filtrer Dune puis renommer en Solaris | résultat filtré réévalué | |
| R-06 | V3 | supprimer en confirmant | bon objet retiré | |
| E-01 | V3 | titre/auteur blanc | refus, saisie conservée | |
| E-02 | V3 | aucune sélection | modifier/supprimer désactivés | |
| E-03 | V3 | annuler confirmation | aucune suppression | |
| E-04 | V3 | modifier titre valide + auteur invalide | aucune modification partielle | |
| E-05 | V3 | filtre sans résultat | état vide explicite | |
| E-06 | V3 | clavier et fenêtre réduite | interface exploitable | |
| P-01 | V4 | premier lancement base neuve | schéma créé, liste vide | |
| P-02 | V4 | deux titres identiques | IDs différents | |
| P-03 | V4 | apostrophe/accents | texte conservé | |
| P-04 | V4 | modifier/supprimer par id | seule la ligne cible change | |
| P-05 | V4 | fermer puis relancer | données conservées | |
| P-06 | V4 | id inconnu / chemin inaccessible | absence et panne distinguées | |
| P-07 | V4 | seconde écriture échoue (base jetable) | rollback sur même connexion | |
| P-08 | V4 | sauvegarde puis restauration isolée | catalogue identique | |
| L-01 | V5 | clone propre + mvn clean verify | build et tests reproductibles | |
| L-02 | V5 | lancer app-image sur poste compatible | sans IDE | |
| L-03 | V5 | préférence absente/invalide | valeur par défaut | |
| L-04 | V5 | mise à jour du package | données utilisateur intactes | |
| L-05 | V5 | opération artificiellement lente | fenêtre réactive, double clic contrôlé | |
| L-06 | V5 | écriture confirmée, relecture en échec | résultat partiel expliqué sans réinsertion automatique | |

## Passerelle 06

La recette client-serveur est distincte : utiliser la [fiche HTTP](06-spring-rest-jpa/HTTP_LOCAL.md) et le dépôt du projet 2027. Ne pas considérer l'app-image BookTrack comme le logiciel distribué final du projet intensif.

## Ticket d'anomalie

- Version, OS et JDK :
- Précondition et données :
- Étapes :
- Attendu / obtenu :
- Hypothèse puis preuve :
- Commit de correction et test de non-régression :
- Limites de validation :
