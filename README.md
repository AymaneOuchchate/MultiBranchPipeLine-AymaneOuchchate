# TP Multibranch Pipeline

**Étudiant : Aymane Ouchchate**  
**Dépôt : [MultiBranchPipeLine-AymaneOuchchate](https://github.com/AymaneOuchchate/MultiBranchPipeLine-AymaneOuchchate)**

Ce projet illustre un job Jenkins **Multibranch Pipeline** : un scan Git découvre
les branches contenant un `Jenkinsfile` et crée un sous-job indépendant par branche.
Les étapes compilent une calculatrice Java, exécutent ses tests JUnit, construisent
un JAR et le lancent. Seule `main` archive le livrable et sa provenance.

## Branches

| Branche | Rôle | Tests réussis | Livraison Jenkins |
| --- | --- | ---: | --- |
| `main` | Version stable | 12 | JAR et provenance archivés |
| `develop` | Intégration | 12 | Étape ignorée volontairement |
| `feature/moyenne` | Ajout du calcul de moyenne et de ses tests | 16 | Étape ignorée volontairement |

La fonctionnalité moyenne reste sur sa branche pour démontrer que chaque sous-job
construit réellement sa propre version du code. Aucun déploiement en production
n'est réalisé : « Livrer main » correspond à l'archivage d'un artefact Jenkins.

## Compilation locale

Prérequis : JDK 21, Maven 3.9 ou supérieur et Git. Java et Maven doivent être
accessibles dans le `PATH`, y compris pour le compte qui exécute l'agent Jenkins.

```sh
mvn -B -ntp clean verify
java -jar target/multibranch-pipeline-1.0.0.jar
```

Les commandes fonctionnent sur chaque branche. Le premier build nécessite un accès
à Maven Central. Docker et une base de données ne sont pas nécessaires.

## Jenkinsfile

`Checkout → Contexte → Compiler → Tests → JAR → Executer → Livrer main`

- `checkout scm` récupère la révision de la branche découverte par Jenkins.
- `env.BRANCH_NAME` identifie la branche courante dans les journaux.
- `when { branch 'main' }` réserve l'archivage à la branche stable.
- Les rapports XML JUnit sont publiés même en cas d'échec des tests ; leur absence
  est une erreur. Un échec arrête les étapes suivantes.
- Les commandes `sh` ou `bat` sont sélectionnées selon le système de l'agent.
- Les builds concurrents d'une même branche sont désactivés. La durée maximale
  est de 15 minutes et les dix derniers builds sont conservés par branche.

## Configurer Jenkins depuis GitHub

1. Installer les plugins **Pipeline**, **Pipeline: Multibranch**, **Git** et **JUnit**.
   Ajouter **Pipeline: Stage View** pour visualiser les étapes.
2. Créer un élément **Multibranch Pipeline** nommé `MultiBranchPipeLine-AymaneOuchchate`.
3. Dans **Branch Sources**, choisir **Git** et renseigner :
   `https://github.com/AymaneOuchchate/MultiBranchPipeLine-AymaneOuchchate.git`.
4. Activer le comportement **Discover branches**. Conserver le chemin `Jenkinsfile`.
5. Enregistrer, puis lancer **Scan Multibranch Pipeline Now**.
6. Vérifier les sous-jobs `main`, `develop` et `feature/moyenne` et leurs résultats.
7. Pour découvrir les nouvelles branches ultérieurement, relancer le scan ou
   configurer une réindexation périodique, par exemple toutes les 15 minutes.

Un agent local lié uniquement à `127.0.0.1` n'est pas joignable par les webhooks
GitHub. Le TP utilise un scan manuel ; aucun webhook ni validation de pull request
n'est revendiqué. Le support des pull requests nécessite une source adaptée,
par exemple le plugin GitHub Branch Source.

## Captures et rapport

Validation réelle le **2 décembre 2026** sous **Jenkins 2.580.2** : les builds
**n° 2** de `main`, `develop` et `feature/moyenne` sont tous en **SUCCESS**.
Les sources ont été récupérées directement depuis **GitHub par HTTPS**.
Les trois branches totalisent **40 tests réussis**, sans échec ni test ignoré
(12 + 12 + 16 ; il s'agit d'exécutions par branche, pas de 40 tests distincts).

Les commits, durées, résultats JUnit et statuts de chaque étape sont conservés
dans [les preuves d'exécution](docs/preuves-execution.json).
Les captures correspondent à ces builds ; les commits ultérieurs ajoutent
uniquement les preuves et la documentation, sans modifier le code ni le Jenkinsfile.

### Trois branches découvertes

![Trois sous-jobs Multibranch réussis](docs/captures/01-branches-success.jpg)

### Pipeline main et livraison

![Toutes les étapes main réussissent](docs/captures/02-main-pipeline.jpg)

### Branche feature et condition de livraison

La case blanche de **Livrer main** indique une étape ignorée volontairement.
Elle ne constitue pas un échec du build.

![Livraison ignorée sur la branche feature](docs/captures/03-feature-pipeline.jpg)

### Tests de la branche feature

![Les seize tests de feature réussissent](docs/captures/04-feature-tests.jpg)

### Scan GitHub et artefacts

![Indexation des trois branches depuis GitHub](docs/captures/05-scan-github.jpg)

![JAR et fichier de provenance archivés sur main](docs/captures/06-main-artefacts.jpg)

Le petit rapport est disponible au
[format Word avec les captures](Rapport_MultiBranchPipeline_AymaneOuchchate.docx)
et au [format Markdown](RAPPORT.md).

## Remise

Déposer le lien du dépôt GitHub et le rapport Word dans le devoir Google Classroom
avant la date limite communiquée par l'enseignant.

## Références

- [Jenkins — Multibranch Pipeline](https://www.jenkins.io/doc/book/pipeline/multibranch/)
- [Jenkins — syntaxe déclarative et conditions de branche](https://www.jenkins.io/doc/book/pipeline/syntax/)
