# Fiche de manipulation HTTP — starter 2027

Ces commandes ciblent **uniquement localhost**. Démarrer le backend et PostgreSQL avant de les exécuter. Utiliser curl.exe dans PowerShell si curl désigne un alias. Les comptes sont ceux du README du starter, fictifs, avec mot de passe saisi à l'invite (pas dans un script, ni dans Git).

```sh
curl -i http://localhost:8080/api/health
curl -i http://localhost:8080/api/assets
curl -i -u user "http://localhost:8080/api/assets?search=dune&page=0&size=1"
curl -i -u user http://localhost:8080/api/assets/999999
```

-i affiche les en-têtes de réponse et le corps. Vérifiez que l'identifiant 999999 est absent de votre base de test avant d'utiliser cet exemple. Pour afficher les détails de requête dans un outil de développement, ne publiez pas de trace contenant Authorization.

Créer un petit fichier image de test fictif nommé demo.png dans le dossier courant (aucune donnée personnelle) avant les commandes ci-dessous. Le nom de champ multipart est file, le champ texte title. Ne pas exécuter plusieurs fois les créations autorisées sans vérifier les effets.

```sh
curl -i -u user -F "title=Demo" -F "file=@demo.png" http://localhost:8080/api/assets
curl -i -u contrib -F "title=Demo" -F "file=@demo.png" http://localhost:8080/api/assets
```

Pour la création, conserver l'id renvoyé et remplacer 7 par cette valeur dans la commande suivante. Ne pas afficher un fichier binaire dans le terminal ; utiliser -o pour le récupérer dans un dossier d'essai.

```sh
curl -i -u user http://localhost:8080/api/assets/7
curl -u user -o demo-recu.png -w "HTTP %{http_code}\n" http://localhost:8080/api/assets/7/content
```

| Cas | Attendu starter | Obtenu (à compléter) | Preuve |
|---|---|---|---|
| Santé sans identité | succès | | |
| Liste anonyme | 401 | | |
| Liste USER | 200, JSON paginé | | |
| GET id absent | 404 | | |
| POST USER | 403 | | |
| POST CONTRIBUTOR fichier valide | 201 | | |
| GET contenu autorisé | 200, octets | | |
| Backend arrêté | erreur réseau, pas un statut HTTP | | |

Pour les endpoints projet non implémentés, la première tâche est de décrire le contrat, pas d'inventer une route ou son statut. Le vrai résultat doit être observé.

Ne pas publier le serveur HTTP Basic de démonstration ni ses comptes sur Internet. En fin de séance, arrêter uniquement les services de l'atelier, sans supprimer leurs volumes de données sauf sur une instance jetable explicitement prévue.
