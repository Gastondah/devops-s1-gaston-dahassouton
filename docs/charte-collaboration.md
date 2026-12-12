# Charte de collaboration Git

## 1. Objectif

Cette charte définit les règles de travail collaboratif applicables au projet DevOps S1. Elle vise à garantir une gestion claire des modifications, un historique compréhensible et une intégration maîtrisée des contributions.

## 2. Convention de nommage des branches

Les branches doivent être nommées selon leur objectif :

- `main` : branche principale contenant les versions validées du projet.
- `feature/nom-fonctionnalite` : développement d'une nouvelle fonctionnalité.
- `fix/nom-correction` : correction d'une anomalie.
- `docs/nom-documentation` : modification de la documentation.

Les noms doivent être courts, explicites et écrits en minuscules.

## 3. Règles de commits

Chaque commit doit correspondre à une modification cohérente et limitée.

Les messages doivent être explicites et commencer par un verbe à l'infinitif.

Exemples :
- `Ajouter la présentation du projet`
- `Documenter les règles de collaboration`
- `Corriger la structure de la documentation`

Il faut éviter les messages vagues comme « modification », « test » ou « mise à jour ».

## 4. Critères de revue

Avant toute fusion dans `main`, les modifications doivent être examinées.

La revue doit vérifier :
- La conformité du changement avec l'objectif annoncé.
- La lisibilité et la cohérence des fichiers.
- L'absence de fichiers inutiles ou de secrets.
- La qualité des messages de commits.
- L'absence de régression connue.

Les observations doivent être prises en compte avant la fusion.

## 5. Traitement des conflits

En cas de conflit :
1. Identifier les fichiers concernés avec `git status`.
2. Ouvrir les fichiers et examiner les modifications concurrentes.
3. Conserver les changements pertinents et supprimer les marqueurs de conflit.
4. Vérifier le contenu corrigé.
5. Ajouter les fichiers résolus avec `git add`.
6. Terminer l'opération Git en cours et vérifier l'historique.

En cas de doute, demander l'avis d'un autre contributeur avant de valider la résolution.

## 6. Definition of Done (DoD)

Une tâche est considérée comme terminée lorsque :
- Les modifications répondent à l'objectif défini.
- Les fichiers sont correctement organisés.
- Les changements ont été vérifiés.
- Les commits possèdent des messages explicites.
- La revue a été réalisée.
- La fusion dans `main` est effectuée.
- Les preuves nécessaires sont disponibles.

## 7. Principe général

Chaque contributeur est responsable de la qualité de ses modifications. La communication, la revue mutuelle et la synchronisation régulière sont essentielles pour assurer une collaboration efficace.

## 8. Sécurité et protection des données

- Ne jamais publier de mot de passe, token ou clé API.
- Ne pas intégrer de données personnelles inutiles.
- Vérifier les fichiers avant chaque publication.
- Utiliser un fichier `.gitignore` pour exclure les fichiers temporaires et sensibles.
