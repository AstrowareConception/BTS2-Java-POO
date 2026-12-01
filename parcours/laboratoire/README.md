# Laboratoire — prédire, visualiser, modifier

Exemples autonomes, indépendants du projet. Les liens Python Tutor contiennent le code prérempli ; cliquez après votre prédiction. Ils utilisent le format Java 25 du visualiseur retenu pour les supports ; si un service en ligne change ou est indisponible, le fichier Main.java local reste la référence. Les expériences 09/10 sont explicitement des simulations Java pur, pas JavaFX ni Spring. Les programmes JavaFX/JDBC/JUnit et les vrais appels HTTP se font dans les kits et projets locaux.

## Division entière : un rayon manquant

**Atelier 01-2.** Pourquoi le résultat est-il 3 plutôt que 4 ? Changez une valeur, puis proposez une formule générale.

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20livres%3D7%2C%20capacite%3D2%3B%0A%20%20%20%20%20%20%20%20System.out.println%28livres%2Fcapacite%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28livres%25capacite%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](01-division/Main.java)

## Trace : somme partielle

**Atelier 01-3.** Prédisez trois valeurs. Modifiez la borne sans changer l'initialisation.

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20total%3D0%3B%0A%20%20%20%20%20%20%20%20for%28int%20i%3D1%3Bi%3C%3D3%3Bi%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20total%2B%3Di%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20System.out.println%28total%29%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](02-boucle/Main.java)

## Les chaînes ne se modifient pas

**Atelier 01-4.** Qu'affichent les deux lignes ? Affectez le résultat de toLowerCase puis rejouez.

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20String%20titre%3D%22DUNE%22%3B%0A%20%20%20%20%20%20%20%20titre.toLowerCase%28java.util.Locale.ROOT%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28titre%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28titre.toLowerCase%28java.util.Locale.ROOT%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](03-texte/Main.java)

## Deux objets, trois variables

**Atelier 01-5 / 02-1.** Dessinez les références avant de visualiser. Réaffectez c à b et comparez.

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=class%20Livre%20%7B%0A%20%20%20%20boolean%20lu%3B%0A%7D%0Apublic%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Livre%20a%3Dnew%20Livre%28%29%2C%20b%3Dnew%20Livre%28%29%2C%20c%3Da%3B%0A%20%20%20%20%20%20%20%20c.lu%3Dtrue%3B%0A%20%20%20%20%20%20%20%20System.out.println%28a.lu%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28b.lu%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28a%3D%3Dc%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28a%3D%3Db%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](04-reference/Main.java)

## Liste protégée, objet partagé

**Atelier 02-2.** Prédisez le comportement de la copie et de l'état de l'objet. Ne confondez pas copie de liste et copie profonde.

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=import%20java.util.ArrayList%3B%0Aimport%20java.util.List%3B%0Aclass%20Livre%20%7B%20boolean%20lu%3B%20%7D%0Apublic%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Livre%20livre%3Dnew%20Livre%28%29%3B%0A%20%20%20%20%20%20%20%20List%3CLivre%3E%20origine%3Dnew%20ArrayList%3C%3E%28%29%3B%0A%20%20%20%20%20%20%20%20origine.add%28livre%29%3B%0A%20%20%20%20%20%20%20%20List%3CLivre%3E%20vue%3DList.copyOf%28origine%29%3B%0A%20%20%20%20%20%20%20%20vue.get%280%29.lu%3Dtrue%3B%0A%20%20%20%20%20%20%20%20System.out.println%28origine.get%280%29.lu%29%3B%0A%20%20%20%20%20%20%20%20origine.clear%28%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28vue.size%28%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](05-liste/Main.java)

## Indice ou numéro de catalogue ?

**Atelier 02-3.** La liste de trois titres possède quels indices ? Pourquoi le numéro affiché doit-il être converti ?

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=import%20java.util.ArrayList%3B%0Aimport%20java.util.List%3B%0Apublic%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20List%3CString%3E%20titres%3Dnew%20ArrayList%3C%3E%28%29%3B%0A%20%20%20%20%20%20%20%20titres.add%28%22Dune%22%29%3B%0A%20%20%20%20%20%20%20%20titres.add%28%22Solaris%22%29%3B%0A%20%20%20%20%20%20%20%20titres.add%28%22Dune%22%29%3B%0A%20%20%20%20%20%20%20%20int%20numero%3D2%3B%0A%20%20%20%20%20%20%20%20System.out.println%28titres.get%28numero%29%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28titres.get%28numero-1%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](06-indice/Main.java)

## Un contrat, plusieurs comportements

**Atelier 02-4.** Pourquoi les deux appels à la même méthode produisent-ils des résultats différents ?

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=interface%20Signal%20%7B%20String%20message%28%29%3B%20%7D%0Aclass%20Vert%20implements%20Signal%20%7B%20public%20String%20message%28%29%7B%20return%20%22Passer%22%3B%20%7D%20%7D%0Aclass%20Rouge%20implements%20Signal%20%7B%20public%20String%20message%28%29%7B%20return%20%22Arr%C3%AAt%22%3B%20%7D%20%7D%0Apublic%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Signal%5B%5D%20signaux%3D%7Bnew%20Vert%28%29%2Cnew%20Rouge%28%29%7D%3B%0A%20%20%20%20%20%20%20%20for%28Signal%20s%3Asignaux%29%20System.out.println%28s.message%28%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](07-polymorphisme/Main.java)

## Après une saisie invalide

**Atelier 02-5.** Prédisez quelles lignes sont atteintes. Remplacez abc par 42.

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20try%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20int%20n%3DInteger.parseInt%28%22abc%22%29%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20System.out.println%28n%29%3B%0A%20%20%20%20%20%20%20%20%7D%20catch%28NumberFormatException%20e%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20System.out.println%28%22Saisie%20invalide%22%29%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28%22Menu%20disponible%22%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](08-exception/Main.java)

## Un événement sans interface graphique

**Atelier 03-1.** Ce n'est pas JavaFX : l'expérience représente seulement l'enregistrement puis l'appel d'un comportement.

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Runnable%20clic%3D%28%29-%3ESystem.out.println%28%22Action%20ex%C3%A9cut%C3%A9e%22%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28%22Enregistr%C3%A9%22%29%3B%0A%20%20%20%20%20%20%20%20clic.run%28%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](09-callback/Main.java)

## Statut avant contenu (simulation)

**Atelier 06-4.** Ce n'est pas une requête HTTP réelle : choisissez différents statuts et discutez le message. Le véritable exercice utilise le starter.

[Ouvrir le code prérempli / visualiser](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Main%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20statut%3D403%3B%0A%20%20%20%20%20%20%20%20if%28statut%3E%3D200%20%26%26%20statut%3C300%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20System.out.println%28%22Lire%20le%20contenu%22%29%3B%0A%20%20%20%20%20%20%20%20%7D%20else%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20System.out.println%28%22Ne%20pas%20interpr%C3%A9ter%20comme%20un%20succ%C3%A8s%20%3A%20%22%2Bstatut%29%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java25) · [Main.java](10-statut/Main.java)

Pour rejouer localement : ouvrir un dossier d'expérience à la fois (toutes les classes Main sont indépendantes), puis javac -encoding UTF-8 Main.java et java Main. Ne pas compiler ces dix dossiers ensemble. Ne pas utiliser de données personnelles dans un outil externe.

[Retour au parcours](../../README.md)
