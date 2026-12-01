# 04 — BookTrack V4 : les livres qui survivent au redémarrage

**Support : Cours_Java_04_V2_Interactif (110 diapositives).**  
**12 h indicatives · départ : tag booktrack-v3.**

Le client vient de fermer BookTrack : toutes ses nouveautés ont disparu. C'est l'incident déclencheur du cours. Vous conserverez le même écran et le même modèle, mais remplacerez la source de données éphémère par un vrai stockage.

[Kit JDBC à intégrer](kit/) · [Contrat BookTrack](../CONTRAT_BOOKTRACK.md) · [Recette](../RECETTE_BOOKTRACK.md)

```mermaid
flowchart LR
    A["FXML / UI"] --> B["Contrôleur"]
    B --> C["LivreRepository"]
    C --> D["SqliteLivreRepository"]
    D --> E[("livres.db")]
    D --> F["Livre chargé / résultat / erreur"]
    F --> B
```

## Atelier 1 — Les livres disparus (90 min)

**Cours : chap. 1–2, diapos 4–30.**

- Ajoutez un livre en V3, fermez puis relancez. Constatez l'absence du nouveau livre. Dessinez le trajet attendu avec SQLite.
- Distinguez base, SGBD, SQL, API JDBC et pilote. Ajoutez la dépendance org.xerial:sqlite-jdbc indiquée dans le kit ; créez une classe de démonstration avec main.
- Ouvrez une connexion jdbc:sqlite::memory:, exécutez SELECT 1, lisez rs.next puis getInt. Fermez Connection, Statement, ResultSet avec try-with-resources.
- Comparez deux connexions mémoire distinctes : créer une table dans la première, fermer, puis constater son absence dans la seconde. Un fichier permanent doit au contraire être réutilisé.
- Créez un fichier de test dans un dossier temporaire, hors ressources et target. Pour les données finales, retenir user.home/BibliothequeBTS/livres.db (voir support 05).

**Preuve :** deux expériences avant/après, chemin affiché en développement, première connexion.  
**Défi + :** déclencher « No suitable driver » sur une expérience sans dépendance, diagnostiquer et restaurer le POM.

## Atelier 2 — Un coffre-fort pour les données (90 min)

**Cours : chap. 3, diapos 31–43.**

- Modéliser livres(id, titre, auteur, lu) ; justifier clé technique, TEXT/INTEGER, NOT NULL, CHECK et mode STRICT.
- Créer le schéma avec CREATE TABLE IF NOT EXISTS, à partir de kit/schema.sql, puis implémenter initialiser() dans le repository. Le SQL statique peut être exécuté via Statement. Une base neuve doit démarrer vide ; ne pas créer trois doublons à chaque lancement.
- Tester dans un outil SQLite : 2 livres valides de même titre, titre vide, titre SQL NULL, lu=5, id déjà pris. Les contraintes rejettent des entrées simples incohérentes, mais trim SQLite ne reproduit pas toutes les règles Unicode de String.isBlank/strip : le modèle Java reste responsable.
- Faire un MLD et un tableau de correspondance Java/JDBC/SQLite.
- Ajouter Long id à Livre, null pour un nouveau livre, positif pour une restauration ; conserver le constructeur V2. Une création retourne un identifiant ; ne changez pas arbitrairement l'id de l'objet initial.

**Preuve :** schéma, refus observés et base de test isolée.  
**Défi + :** transposer le modèle CinéDesk film/réalisateur/critique avec clés étrangères, jointure et index ; expliquer pourquoi CREATE TABLE IF NOT EXISTS n'est pas une migration.

## Atelier 3 — Le parcours d'une ligne SQL (120 min)

**Cours : chap. 4, diapos 44–58.**

Complétez tous() et trouver(long id) dans SqliteLivreRepository. Le SQL de tous sélectionne explicitement les quatre colonnes ORDER BY id DESC. Un mapper privé transforme une ligne en Livre(id,titre,auteur,lu==1). Retournez une List<Livre> indépendante des ressources JDBC ; zéro résultat = liste vide ou null pour trouver.

- Prédisez le curseur avant le premier rs.next(), après le premier, après le dernier.
- Réalisez une recherche WHERE id = ? avec setLong(1,id). JDBC numérote les paramètres à partir de 1.
- Insérez des lignes de test avec un outil SQL, relisez dans la console, puis fermez la connexion et exploitez les objets.
- Le contrôleur ne reçoit jamais ResultSet ; il ne sait pas comment SQLite transforme une ligne en objet.

**Preuve :** liste ordonnée et mapping de deux états lu/non lu ; résultat absent ; code de fermeture.  
**Défi + :** ajouter une recherche SQL triée et expliquer quand préférer une recherche en mémoire à une requête avec paramètres.

## Atelier 4 — Deux Dune et une apostrophe (150 min)

**Cours : chap. 5, diapos 59–72.**

Implémentez creer, mettreAJour et supprimer. Utilisez des PreparedStatement avec valeurs liées, pas de concaténation de saisies. Récupérez une clé générée selon le pilote/version (RETURN_GENERATED_KEYS comme dans le cours ; si non pris en charge, INSERT ... RETURNING id sur SQLite compatible, testé explicitement). Ne confondez pas nombre de lignes touchées et valeur de clé.

- Créer deux Dune ; IDs distincts. Modifier et supprimer le second par id ; le premier doit rester intact.
- Enregistrer "L'Étranger" puis un titre de test contenant des caractères SQL, par exemple "Titre'; --" : il reste une valeur, jamais une instruction. Test sur base jetable uniquement.
- Refuser un titre vide avant la requête ; tester un id absent et vérifier false. Relire l'état réel après écriture.
- Avant tout DELETE ou UPDATE, relire WHERE. Ne faites jamais d'expérience destructive sur votre vraie base.
- Copier les tests d'intégration du kit. Exécuter mvn -Dtest=LivreRepositoryTest test et ajouter un cas de test. Chaque test dispose d'un fichier temporaire distinct.

**Preuve :** tableau avant/après, IDs et résultats des tests.  
**Défi + :** détecter pourquoi UPDATE sans WHERE est dangereux ; faire uniquement une comparaison sur une table de test jetable et annuler.

## Atelier 5 — La transaction du bibliothécaire (120 min)

**Cours : chap. 6–7, diapos 73–96.**

- Branchez LivreRepository au contrôleur, après loader.load. Utilisez l'id du livre sélectionné, pas le titre ou la position. La V4 n'utilise plus Bibliotheque comme second stockage concurrent ; la liste visible se recharge après réussite.
- Pour apprendre la transaction, utilisez une base de test indépendante et une table audit(livre_id, action NOT NULL). Une création fictive doit écrire la ligne livre et l'audit. Provoquez le refus de l'audit avec action NULL. Avec auto-commit, le livre peut rester seul ; avec transaction sur la **même connexion**, rollback annule les deux opérations. Comparer les compteurs avant/après.
- Exécutez les instructions avec setAutoCommit(false), commit et rollback en cas d'échec. Ne pas faire la seconde écriture dans une autre connexion. Activer les clés étrangères sur chaque connexion et configurer busy_timeout avant transaction si nécessaire.
- Dans JavaFX, distinguez échec d'écriture et échec de relecture après écriture confirmée. Ne proposez pas de réinsérer aveuglément. Prévoir une Task pour la lecture lente et un message neutre, sans SQL brut dans la vue.

**Preuve :** deux scénarios transactionnels observés, UI cohérente ; action au clic expliquée.  
**Défi + :** utiliser deux connexions sur une base jetable pour observer un verrou, puis expliquer pourquoi busy_timeout ne garantit pas le succès. Pas de modification destructive.

## Atelier 6 — Le test des deux lancements (150 min)

**Cours : chap. 8, diapos 97–110.**

Finalisez BookTrack V4 : créer, lister, chercher, modifier, marquer lu/non lu, supprimer par id, redémarrer. Préparer la base utilisateur au premier lancement ; ne jamais supprimer la base à l'initialisation. Si le chemin est inaccessible, afficher un message et ne pas annoncer un succès fictif.

- Exécutez tests de V2/V3 et tests SQLite isolés ; vérifiez notamment réouverture du même fichier par deux instances de repository.
- Recette avec au moins deux titres identiques, auteur accentué, titre invalide et suppression annulée. Fermez réellement le processus puis relancez. Faites une sauvegarde cohérente d'une base d'essai fermée et testez sa restauration dans un répertoire séparé.
- Documentez schéma, emplacement et limites. Ne commitez ni fichier DB utilisateur ni journaux personnels.
- Tag booktrack-v4 une fois la recette réussie.

**Preuve :** test automatique, vidéo courte ou captures avant/après redémarrage et guide.  
**Défi + :** migration additive (par exemple nombrePages si vous l'avez conservé) : script versionné sur une copie de la base, test de conservation des données.

[Précédent](../03-javafx/README.md) · [Suite : livrer](../05-livraison/README.md) · [Accueil](../../README.md)
