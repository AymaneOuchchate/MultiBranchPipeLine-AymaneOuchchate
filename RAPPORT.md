# Rapport du TP Multibranch Pipeline

**Étudiant : Aymane Ouchchate**  
**Date : 2 décembre 2026**  
**Dépôt : [MultiBranchPipeLine-AymaneOuchchate](https://github.com/AymaneOuchchate/MultiBranchPipeLine-AymaneOuchchate)**

## Objectif

Mettre en place un seul job Jenkins Multibranch qui découvre les branches GitHub
contenant un Jenkinsfile, crée un sous-job par branche et valide chaque version
indépendamment. La source configurée est Git, accessible en HTTPS depuis Jenkins.

## Projet et branches

L'application est une calculatrice Java 21 construite avec Maven 3.9.12 et testée
avec JUnit 5. `main` contient la version stable, `develop` représente l'intégration
et `feature/moyenne` ajoute la moyenne de plusieurs entiers ainsi que quatre tests.
Les tests couvrent aussi la division par zéro et les dépassements de capacité.

## Pipeline

Les étapes sont **Checkout**, **Contexte**, **Compiler**, **Tests**, **JAR**,
**Executer** et **Livrer main**. La variable `BRANCH_NAME` identifie la branche.
`checkout scm` récupère la révision associée au sous-job ; son identifiant est
conservé explicitement pour le fichier de provenance.

Les tests publient leurs rapports JUnit, y compris en cas d'échec. Une erreur
empêche l'exécution des étapes suivantes. Après les tests, Maven construit le JAR
sans relancer la suite, puis Java exécute une démonstration de l'application.
La condition `when { branch 'main' }` réserve l'archivage à la branche stable.
Il s'agit d'une livraison d'artefacts Jenkins, sans déploiement en production.

## Résultats vérifiés

Les builds **n° 2** du **2 décembre 2026** ont été exécutés dans **Jenkins 2.580.2**
après un scan du dépôt GitHub :

| Branche | Résultat | Tests réussis | Livraison |
| --- | --- | ---: | --- |
| main | SUCCESS | 12 | JAR et provenance archivés |
| develop | SUCCESS | 12 | Étape ignorée |
| feature/moyenne | SUCCESS | 16 | Étape ignorée |

Les trois builds ne présentent aucun échec de test ni test ignoré. Le fichier
de provenance de main indique correctement le commit construit. Les autres
branches ne publient aucun artefact. Les révisions et statuts de chaque étape
sont enregistrés dans [docs/preuves-execution.json](docs/preuves-execution.json).

Les six captures du README montrent les trois branches, les étapes de main et
feature, les 16 tests de feature, le scan GitHub et les artefacts de main.
Le [rapport Word](Rapport_MultiBranchPipeline_AymaneOuchchate.docx) reprend les
explications et les principales captures.

## Reproduction et limites

Créer un job **Multibranch Pipeline**, ajouter une source Git avec l'URL du dépôt,
activer **Discover branches**, conserver `Jenkinsfile`, puis lancer le scan.
Les prérequis et commandes locales sont détaillés dans le README.
Le TP utilise un scan manuel ; aucun webhook ni validation de pull request n'est
configuré. Une réindexation périodique peut être ajoutée ultérieurement.

## Conclusion et remise

La validation indépendante des branches et la livraison conditionnelle sur main
fonctionnent. Le code, le Jenkinsfile, les captures et le rapport sont publiés
dans le dépôt demandé. Le lien est à déposer dans Google Classroom avant la
date limite communiquée par l'enseignant ; la remise Classroom n'est pas réalisée.
