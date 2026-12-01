# 06 — Passerelle : une seule donnée, deux clients

**Support : Cours_Java_06_V2_Interactif (80 diapositives).**  
**9 h indicatives · préparer la semaine intensive, pas la remplacer.**

BookTrack V5 est un logiciel local. Le nouveau besoin est différent : partager un catalogue de médias entre plusieurs clients, avec droits et fichiers distants. Vous réinvestissez vos compétences dans le **starter officiel du projet 2027**, qui est fourni dans un autre dépôt.

**Dépôt à cloner :** [BTS-SIO-Java-Projet-2027](https://github.com/AstrowareConception/BTS-SIO-Java-Projet-2027).  
**À lire :** [starter-kit/README](https://github.com/AstrowareConception/BTS-SIO-Java-Projet-2027/blob/main/starter-kit/README.md), [pont 25](https://github.com/AstrowareConception/BTS-SIO-Java-Projet-2027/blob/main/docs/25-pont-entre-les-cours-et-le-projet.md), [atelier 26](https://github.com/AstrowareConception/BTS-SIO-Java-Projet-2027/blob/main/docs/26-atelier-passerelle-spring-boot.md), [matrice 27](https://github.com/AstrowareConception/BTS-SIO-Java-Projet-2027/blob/main/docs/27-matrice-preparation-projet.md).

Pas de copie concurrente du starter dans ce dépôt. Les versions épinglées du projet au moment de la rédaction : JDK 25 LTS, JavaFX 26, Spring Boot 4.1.1, PostgreSQL 17 ; vérifier le README et la CI du dépôt de projet. Le JDK 27 des cours 01–05 n'est pas la cible du starter.

```mermaid
flowchart LR
    A["JavaFX : API client"] -->|"HTTP / JSON"| B["Security + Controller"]
    W["Admin Web : formulaire"] -->|"HTTP"| B
    B --> S["MediaAssetService"]
    S --> R["Spring Data JPA"]
    R --> P[("PostgreSQL")]
    S --> F["StorageService : fichiers"]
```

## Atelier 1 — Le contrat avant les annotations (75 min)

**Cours : chap. 1 et 4, diapos 7–14 et 34–42.**

En binôme, un étudiant joue le client JavaFX, l'autre le serveur. Décrire GET /api/assets, GET /api/assets/{id}, GET /api/assets/{id}/content et POST /api/assets multipart. Pour chaque : méthode, URI, entrée, statut nominal, réponse et deux cas défavorables. Les endpoints GET/POST existent dans le starter ; PUT/PATCH/DELETE sont des évolutions à concevoir, pas des routes déjà fournies.

- Comparer au contrat REST du cours PHP/Slim (transfert de concepts, pas de syntaxe).
- Réaliser un diagramme de séquence annoté. Aucun SQL, accès JPA ni mot de passe PostgreSQL dans JavaFX.
- Expliquer les niveaux de maturité de Richardson ; les méthodes/statuts cohérents sont attendus. Hypermédia en bonus.
- Comparer GET répété, PUT répété selon un contrat idempotent et POST répété (risque de doublon).

**Preuve :** contrat, deux JSON d'exemple et un échange oral.  
**Défi + :** concevoir une route de mise à jour d'un titre, avec statuts 400/404/409 selon des règles explicites et sans prétendre qu'elle existe déjà.

## Atelier 2 — Démarrer, observer, suivre une requête (90 min)

**Cours : chap. 2, diapos 15–25.**

Dans votre copie du dépôt de projet, dossier starter-kit : sélectionner JDK 25 pour le SDK, Maven Runner et JAVA_HOME. Démarrer PostgreSQL avec docker compose up -d. Dans un terminal, mvn -pl backend spring-boot:run. Dans un autre, exécuter les requêtes de [la fiche HTTP](HTTP_LOCAL.md) : santé, liste sans authentification, liste avec compte local USER.

- Ouvrir ApiAssetController.java, MediaAssetService.java et MediaAssetRepository.java ; placer un breakpoint dans list, observer search, suivre l'appel puis le mapping.
- Repérer @SpringBootApplication, @RestController, @Service et le constructeur qui reçoit les dépendances.
- Localiser le test de service ; expliquer pourquoi le métier reste du Java.

**Preuve :** sorties HTTP, capture du débogueur, tableau fichier/responsabilité.  
**Défi + :** expliquer ce que l'injection par constructeur rend testable sans lancer Spring ; ne pas réimplémenter son conteneur.

## Atelier 3 — JPA et le DTO qui ne raconte pas tout (90 min)

**Cours : chap. 3–4, diapos 26–42.**

- Retrouver MediaAsset (@Entity), id, title, storageKey, originalFilename, taille et SHA-256. Comparer la structure réellement exposée par AssetDto ; storageKey ne doit pas être publié.
- Déposer deux petits médias de démonstration (atelier 5 si non encore disponibles) ou utiliser les données fournies par le formateur. Lire la réponse paginée de GET /api/assets?search=...&page=0&size=1 ; examiner content et les métadonnées de pagination réellement renvoyées.
- Repérer findByTitleContainingIgnoreCase et @Transactional(readOnly=true) dans list. Faire la correspondance avec le repository JDBC du cours 04.
- Tester id absent avec un identifiant vérifié absent, par exemple 999999 sur une base neuve ; relever le statut réellement obtenu. Comparer à /v3/api-docs.
- Proposer un plafond de pagination et une validation de titre (≤180 caractères selon l'entité du starter). Le starter n'est pas déclaré production-ready ; tester la limite avant/après votre évolution.

**Preuve :** tableau Entité/DTO/JSON, requêtes et résultats.  
**Défi + :** simuler un besoin de tri par décennie dans CinéDesk historique ou une évolution de champ dans MediaAsset ; documenter le contrat et l'impact du schéma sans modifier le starter d'origine.

## Atelier 4 — Le client ne doit jamais se figer (90 min)

**Cours : chap. 5, diapos 43–52.**

Dans un troisième terminal depuis starter-kit, lancer mvn -pl javafx-client javafx:run. Le backend et la base sont déjà démarrés. Repérer ApiClient, HttpClient, sendAsync, Gson et Platform.runLater dans MediaClientApp.

- Afficher la liste, un filtre et un état vide. Arrêter le backend (sur votre environnement de cours uniquement), observer puis rétablir la connexion.
- Dans votre copie de travail, ajouter des délais raisonnables via HttpClient.Builder.connectTimeout et HttpRequest.Builder.timeout ; les distinguer. Traiter les futures en échec.
- Vérifier le statut avant JSON ; distinguer 401/403/404/5xx d'un problème réseau. Ne pas montrer le corps d'erreur brut ni un en-tête Authorization dans l'interface.
- Afficher chargement, succès, vide, erreur ; protéger le thread JavaFX. Ne pas réessayer automatiquement une écriture d'issue incertaine.

**Preuve :** succès, panne et retour au service ; fenêtre réactive, diff et recette.  
**Défi + :** cache de dernière consultation marqué « potentiellement périmé » ; expliquer les risques de données obsolètes.

## Atelier 5 — Qui peut déposer un média ? (90 min)

**Cours : chap. 6–7, diapos 53–69.**

- Suivre SecurityConfig et @PreAuthorize du contrôleur : API HTTP Basic stateless de démonstration, admin Web par formulaire/session ; ne pas confondre authentification et autorisation. HTTP Basic encode un secret, ne le chiffre pas ; utilisation locale uniquement. L'exposition distante exige une stratégie réelle (HTTPS, secrets, droits, politique CSRF adaptée notamment aux clients navigateur).
- Rejouer la matrice HTTP locale : anonyme GET → 401, USER GET → 200, USER POST multipart → 403, CONTRIBUTOR POST valide → 201. Les comptes sont fictifs et documentés dans le starter, ne jamais mettre de vrais identifiants dans Git.
- Déposer un petit fichier fictif via /admin ou multipart. Repérer ligne PostgreSQL et octets stockés côté serveur. Télécharger via l'API/JavaFX, jamais par chemin disque du serveur.
- Dessiner le cas où storage.store réussit, mais repository.save ou commit échoue. Une transaction JPA n'annule pas l'écriture fichier ; proposer une stratégie de compensation, de contrôle de taille, de type réel et de nom de stockage. Ne pas introduire de fichiers dangereux dans la démonstration.

**Preuve :** quatre statuts observés, trajet de fichier, limites du starter (rôles ≠ autorisations par propriétaire).  
**Défi + :** tester une règle de propriété dans une extension locale ; la masquer dans l'UI n'est pas une protection.

## Atelier 6 — Le jury technique de 60 secondes (105 min)

**Cours : chap. 8, diapos 70–80.**

- Exécuter mvn verify dans starter-kit, lire MediaAssetServiceTest ; ajouter dans votre copie un test de titre invalide ou un autre cas distinct des tests existants. Prouver qu'aucun repository ni stockage n'est appelé quand la validation refuse. Compléter la recette HTTP et la démonstration JavaFX.
- Démontrer une tranche verticale : admin → stockage + PostgreSQL → API → JavaFX. Expliquer les fichiers, le contrat JSON, la sécurité, le thread et la différence avec BookTrack.
- Tirer au sort un changement circonscrit : filtre par statut, borne de taille de page, titre trop long, message 403, statut vide, test de validation. Décrire besoin/impact, écrire un test, implémenter et rejouer. Un seul changement obligatoire.
- Restitution formative : 2 min architecture, 3 min démonstration et panne, 2 min évolution/test, 1 min limites. Cette durée est un exercice, pas une définition officielle de l'épreuve.
- Reporter les preuves dans le journal ; préparer les trois sujets du projet (MediaVault, EduMedia, StudioFlow) selon le dépôt de projet. Ne rendez pas le starter inchangé comme réalisation personnelle.

**Preuve :** mini-recette, commit, test, explication orale.  
**Défi + :** consulter les ateliers JUnit/Mockito, JaCoCo, CI et analyse de qualité du dépôt de projet ; étudier migration, validation d'upload et mise en production sécurisée avec le formateur.

[Précédent](../05-livraison/README.md) · [Accueil](../../README.md)
