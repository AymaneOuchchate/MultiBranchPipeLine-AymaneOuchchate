# Captures Jenkins Multibranch

Captures réelles du **2 décembre 2026**, sous **Jenkins 2.580.2**.
Les trois sous-jobs ont exécuté leur **build n° 2** après récupération des sources
depuis GitHub. Les données associées se trouvent dans `../preuves-execution.json`.

| Capture | Preuve |
| --- | --- |
| 01-branches-success.jpg | Trois branches détectées et trois builds réussis |
| 02-main-pipeline.jpg | Toutes les étapes de main réussissent |
| 03-feature-pipeline.jpg | Livrer main est ignorée sur feature/moyenne |
| 04-feature-tests.jpg | 16 tests feature réussis |
| 05-scan-github.jpg | Scan du dépôt GitHub et détection des changements |
| 06-main-artefacts.jpg | JAR et provenance archivés uniquement sur main |

Les vues d'étapes montrent aussi les premiers builds réussis. Les preuves finales
correspondent à la ligne **n° 2**. La case blanche de livraison sur feature indique
une condition non satisfaite, pas un échec.
