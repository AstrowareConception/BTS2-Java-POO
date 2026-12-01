# 05 — BookTrack V5 : le logiciel quitte votre ordinateur

**Support : Cours_Java_05_V2_Interactif (110 diapositives).**  
**8 h indicatives · départ : tag booktrack-v4.**

Le logiciel marche sur votre machine. Mais le client n'a ni IntelliJ ni votre JDK configuré. Votre rôle change : vous êtes l'équipe de livraison et devez prouver qu'un autre utilisateur peut utiliser BookTrack sans votre aide.

[Protocole packaging](PACKAGING.md) · [Recette commune](../RECETTE_BOOKTRACK.md) · [Contrat](../CONTRAT_BOOKTRACK.md)

## Atelier 1 — « Ça marche chez moi » (60 min)

**Cours : chap. 1, diapos 4–12.**

Échangez un clone propre de V4 avec un binôme. Le testeur n'a pas le droit de demander d'aide pendant les dix premières minutes. Il suit seulement le README. Relevez au moins trois problèmes possibles : chemin de ressource, version Java, emplacement SQLite, dépendance absente, information manquante.

**Travail :** lister le code source, ressources, JAR, données utilisateur et logs ; indiquer ce que le client doit recevoir. Établir un tableau constat/risque/correction. Distinguer une recette réussie d'une capture isolée.  
**Défi + :** rédiger un ticket qu'une autre personne peut reproduire.

## Atelier 2 — L'usine Maven (60 min)

**Cours : chap. 2, diapos 13–26.**

- Sur copie propre sans target, relever java -version et mvn -version ; exécuter mvn clean verify, puis identifier target/classes, rapports Surefire et JAR.
- Expliquer validate, compile, test, package, verify et clean. Une phase de build n'est pas un test de l'interface graphique.
- Créer un test volontairement faux dans une branche de travail. Observer l'échec du build, puis corriger et relancer.
- Consigner les versions du POM. Ne pas utiliser -DskipTests comme preuve de qualité. Ajouter une CI Maven (exemple du dépôt historique à adapter au nouveau JDK) si le dépôt étudiant l'autorise.

**Preuve :** commande, rapport, commit et résultat avant/après.  
**Défi + :** comparer le JAR à une archive ZIP et retrouver le FXML embarqué.

## Atelier 3 — L'expérience des données survivantes (75 min)

**Cours : chap. 3, diapos 27–39.**

- Centralisez user.home/BibliothequeBTS pour le fichier livres.db et les préférences, hors répertoire d'installation. Dans la recette, utilisez un dossier utilisateur de test ou une option de chemin de test clairement définie.
- Lire/écrire app.properties en UTF-8 : theme=clair/sombre. Si le fichier est absent ou le thème inconnu, choisir clair. Ne stocker aucun mot de passe.
- Charger les vues/styles via getResource, pas depuis src. Préparer une écriture dans un fichier temporaire, puis remplacement ; REPLACE_EXISTING seul ne garantit pas l'atomicité.
- Fermer BookTrack, sauvegarder la base d'essai de façon cohérente (pas de copie d'un fichier actif avec WAL), reconstruire le programme et relancer. Livres et préférence conservés.
- Documenter une restauration sur un dossier séparé ; ne pas écraser la vraie base pour un test.

**Preuve :** dossier utilisateur de test, deux ouvertures, valeur invalide traitée.  
**Défi + :** identifier les conventions propres à Windows/macOS/Linux pour des données applicatives.

## Atelier 4 — L'équipe assurance qualité (90 min)

**Cours : chap. 4–5, diapos 40–62.**

Le binôme testeur reçoit la recette sans le code. Exécutez douze cas (six nominaux, six défavorables). Ajoutez deux tests JUnit et un test SQLite isolé. Reproduisez un défaut, corrigez puis rejouez le test.

- Simuler un stockage inaccessible et une lecture lente dans un environnement jetable ; ne pas provoquer une vraie saturation du disque.
- Task pour la lecture coûteuse ; setOnSucceeded/setOnFailed sur le thread JavaFX. Désactiver les actions pendant une écriture, réactiver sur succès ou échec.
- Un message utilisateur dit ce qui a échoué et ce qui peut être fait ; un log technique donne la cause sans données sensibles. Ne pas déclarer « Enregistré » avant confirmation.
- Vérifier que le double clic ne déclenche pas deux créations pendant une opération en cours.

**Preuve :** recette, logs anonymisés, capture interface réactive, test de non-régression.  
**Défi + :** concevoir un test de restauration et une simulation d'échec de rafraîchissement après écriture confirmée.

## Atelier 5 — Le packaging sans magie (120 min)

**Cours : chap. 6, diapos 64–83.**

- Suivre le [protocole packaging](PACKAGING.md) : build Maven, JAR et dépendances, runtime JavaFX, image applicative jpackage.
- Distinguer JAR, runtime jlink, app-image et installateur natif. Commencer par app-image, pas par un .msi. Le format, les JMODS et l'architecture doivent correspondre au poste cible.
- La classe de lancement MainFx n'étend pas Application. Vérifier la commande sans IntelliJ puis faire tester le résultat sur un autre poste compatible. Ne promettre aucune compatibilité non testée.
- Documenter les commandes réellement utilisées, les modules et les erreurs rencontrées.

**Preuve :** image applicative ou, si l'environnement bloque, procédure reproductible + diagnostic précis + test du build (ce dernier n'est pas une validation du package).  
**Défi + :** construire un installateur natif sur l'OS concerné avec les outils requis, puis tester installation/désinstallation sur une copie de travail.

## Atelier 6 — Release 1.0.0 et livraison au client (75 min)

**Cours : chap. 7–8, diapos 84–110.**

- Finaliser README, guide utilisateur, procédure de build, sauvegarde/restauration, fiche de version et limites connues.
- Choisir une version cohérente (1.0.0), modifier le POM et les informations du logiciel, puis rejouer les tests. Tag booktrack-v5 après recette ; identifier le commit de la release.
- Faire tester le logiciel à un binôme sur un autre poste compatible ; simuler une évolution courte demandée par le client (filtre non lus, confirmation ou règle de validation).
- Montrer le besoin, l'impact, le test avant/après et les fichiers modifiés. Ce mini oral n'est pas la durée ni la procédure officielle de l'épreuve du BTS.

**Preuve :** dossier de livraison, recette remplie, lien vers commit, démonstration de conservation des données.  
**Défi + :** préparer une release candidate, une mise à jour additive et une procédure de retour arrière.

[Précédent](../04-jdbc-sqlite/README.md) · [Suite : changer d'architecture](../06-spring-rest-jpa/README.md) · [Accueil](../../README.md)
