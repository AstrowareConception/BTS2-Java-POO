# Contrat commun — BookTrack V1 à V5

Ce contrat arbitre explicitement les écarts entre les exemples des PowerPoint. Les packages booktrack.model, booktrack.service, booktrack.ui, booktrack.repository et javalab sont des conventions de ce dépôt ; adaptez les noms de packages des exemples des slides, pas leurs règles.

| Version | Modèle | Stockage | Interface |
|---|---|---|---|
| V1 | Livre(titre,auteur,nombrePages), isLu, marquerCommeLu, remettreALire | List<Livre> | console, sélection 1..n |
| V2 | Livre(titre,auteur), isLu, marquerLu, marquerNonLu | List<Livre> encapsulée | console + tests JUnit |
| V3 | V2 + renommer(String), modifier(String titre,String auteur,boolean lu) | même modèle mémoire | JavaFX/FXML + filtre |
| V4 | V3 + constructeur Livre(Long id,String titre,String auteur,boolean lu), getId() nullable si non persisté | SQLite + JDBC | JavaFX |
| V5 | V4 conservée | même base, données séparées de l'installation | package + recette |

La réduction des pages est **un choix pédagogique explicite** du support 02 (diapo 6). V1 est conservée dans un tag. Le modèle V1 accepte les pages strictement positives ; la console borne sa saisie à 100 000 pages pour les calculs JavaLab. Si vous retenez l'extension pages, adaptez tous les constructeurs, validations, formulaires, migrations, tests et mapping SQL ; le parcours commun n'exige pas cette extension. Pas de migration destructrice sur des données utilisateur.

## V2 : signatures attendues

- Livre(String titre,String auteur), getters getTitre/getAuteur, isLu, marquerLu, marquerNonLu. Titre/auteur obligatoires et strip ; pas de setter générique ; état lu initial false.
- Bibliotheque : void ajouter(Livre) (null et même instance refusés avec IllegalArgumentException), List<Livre> getLivres() (copie de structure non modifiable, références partagées), int nombreDeLivres(), int compterLivresLus(), int compterNonLus(), Livre trouverParTitre(String) (égalité sans casse, premier résultat, null si absent), boolean retirerParTitre(String) (première occurrence), List<Livre> rechercherParFragment(String) (recherche sans casse sur titre, vide = tous), boolean retirer(Livre) (instance sélectionnée, false si absente ou null). Titres identiques autorisés, aucune redéfinition equals/hashCode dans le socle. Les textes null sont refusés par IllegalArgumentException. Les opérations du menu utilisent une sélection numérotée ou l'instance, jamais un titre supposé unique.
- JavaLab : utilitaires indépendants, sans imports booktrack ; le modèle n'importe ni Scanner ni JavaFX.

## V3 : édition et filtre

Le titre et l'auteur deviennent modifiables au moyen d'opérations métier validées. modifier valide toutes les entrées avant d'affecter les champs : aucune modification partielle en cas de refus. renommer valide le titre seul. Utilisez le CheckBox pour isLu, puis marquerLu/marquerNonLu ou modifier. Le filtre ne supprime aucun livre métier. Après modification d'un objet non observable, recalculer la liste/filtre (pas seulement refresh). Effacer les champs à la désélection, traiter null et confirmer les suppressions.

## V4 : identifiant et repository

Long getId() renvoie null avant persistance, sinon un identifiant strictement positif. L'identifiant restauré ne change pas. creer retourne long ; relire la ligne construit un Livre chargé, pas d'id inventé côté UI. En V4 l'ordre de la liste complète est id décroissant conformément au SELECT du support. Deux lignes peuvent partager le titre ; modification et suppression utilisent id. Les méthodes de Livre conservent les validations. Une erreur de rafraîchissement après écriture confirmée n'est pas un échec d'écriture.

```java
public interface LivreRepository {
    java.util.List<booktrack.model.Livre> tous() throws java.sql.SQLException;
    booktrack.model.Livre trouver(long id) throws java.sql.SQLException;
    long creer(booktrack.model.Livre livre) throws java.sql.SQLException;
    boolean mettreAJour(long id, booktrack.model.Livre nouveau) throws java.sql.SQLException;
    boolean supprimer(long id) throws java.sql.SQLException;
}
```

SqliteLivreRepository fournit aussi initialiser(). Le contrôleur ne manipule ni Connection ni ResultSet. En V4, les opérations de stockage sont la source de vérité ; ne maintenez pas un second catalogue métier en mémoire qui pourrait diverger de SQLite.

## V6 / projet intensif

Le sixième cours **n'est pas une migration BookTrack** vers PostgreSQL. Il transfère les compétences vers le starter MediaAsset (JavaFX → REST → Spring Boot → JPA/PostgreSQL + fichiers) du [dépôt du projet 2027](https://github.com/AstrowareConception/BTS-SIO-Java-Projet-2027). Ce dépôt définit les sujets MediaVault/EduMedia/StudioFlow, ses versions et ses exigences. Ne connectez jamais JavaFX directement à PostgreSQL.
