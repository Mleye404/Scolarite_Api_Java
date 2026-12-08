# ScolariteApi — Exercice : génération automatique des étudiants

Cours Web Services — Master MILIA, École Polytechnique de Thiès
Réalisé par : **Mouhamadou Leye**


## Travail réalisé

| Question | Réalisation |
|---|---|
| 1. Paramètres en variables d'environnement | `NB_ETUDIANTS`, `TAUX_HOMMES` et `TAUX_SENEGALAIS` sont lues dans `application-dev.yaml` et injectées avec `@Value` |
| 2. Date de naissance | Générée aléatoirement pour un âge compris entre 22 et 35 ans |
| 3. Email | Format `premièreLettreDuPrénom.nom+id@ept.edu.sn` (ex. : `m.leye5@ept.edu.sn`), attribué après le premier `save` pour disposer de l'id |
| 4. Mot de passe | Chaîne aléatoire de 5 caractères (lettres et chiffres) |

## Fichiers modifiés

- `init/InitEtudiant.java` : logique de génération
- `entities/Etudiant.java` : ajout des champs `email` et `motDePasse`
- `resources/application-dev.yaml` : ajout du bloc `scolarite.tests`

## Lancement

Variables d'environnement à définir (IntelliJ → Run → Edit Configurations) :

```
DB_USER=...
DB_PWD=...
SCOLARITE_RUN_ENV=dev
NB_ETUDIANTS=100
TAUX_HOMMES=0.45
TAUX_SENEGALAIS=0.97
```

Puis lancer `ScolariteApiApplication`. Les étudiants générés s'affichent dans les logs.