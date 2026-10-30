# AutoLoc — Atelier 5 (Spring MVC & SpringDoc)

Projet basé sur votre archive Atelier 4, complété pour l'Atelier 5.

## Ajouts réalisés
- Dépendance `springdoc-openapi-starter-webmvc-ui` version `3.0.0` (Spring Boot 4.x).
- `OpenApiConfig` avec titre, description et version.
- Annotations `@Tag`, `@Operation`, `@ApiResponse(s)` sur les contrôleurs `Agence`, `Client`, `Vehicule`.
- Protection Jackson sur des collections inverses des entités afin de limiter les cycles JSON.
- Collection Postman et environnement local préconfigurés.

## Démarrage
1. Installer Java 17+ (utiliser la version compatible avec votre Spring Boot) et Maven.
2. Démarrer MySQL et vérifier les identifiants dans `src/main/resources/application.properties` :
   - base : `autoloc_db`
   - utilisateur : `root`
   - mot de passe : vide par défaut (à adapter à votre poste).
3. Ouvrir le dossier `AutoLoc-Atelier5-Ready` dans IntelliJ comme projet Maven.
4. Lancer `tn.esprit.autoloc.AutolocApiApplication` ou exécuter `mvn spring-boot:run`.

## URLs après démarrage
- Swagger UI : http://localhost:8080/api/swagger-ui.html
- OpenAPI JSON : http://localhost:8080/api/v3/api-docs
- Agences : http://localhost:8080/api/agences
- Clients : http://localhost:8080/api/clients
- Véhicules : http://localhost:8080/api/vehicules

Si le port 8080 est occupé (Oracle `TNSLSNR.EXE` par exemple), démarrer avec `--server.port=8081` et utiliser `http://localhost:8081/api/...`.

## Profil de vérification H2
Le profil par défaut reste MySQL. Pour tester sans MySQL :
`.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=h2"`

## Postman
Importer ces deux fichiers depuis `postman/` :
- `AutoLoc-Atelier5.postman_collection.json`
- `AutoLoc-Local.postman_environment.json`

Sélectionner l'environnement **AutoLoc - Local**. Lancer les requêtes dans chaque dossier dans l'ordre : POST, GET par ID, PUT, DELETE; GET liste et GET 404 peuvent être lancés à tout moment. Les POST mémorisent les identifiants renvoyés dans l'environnement.

**Important pour Vehicule :** le corps de création référence l'agence via `{"idAgence": {{agenceId}}}`. Exécutez d'abord le dossier **Agences → POST - Créer** : la variable `agenceId` est automatiquement renseignée. Les champs JSON d'identification sont `idAgence`, `idClient` et `idVehicule`.

Les requêtes d'exemple utilisent des données de démonstration : adaptez-les si une immatriculation, un e-mail ou un numéro de permis existe déjà dans votre base.

## Captures à remettre
Les captures réelles doivent être prises après lancement sur votre machine :
1. Swagger UI montrant les groupes Agences, Clients et Véhicules.
2. Pour chaque ressource, captures Postman des réponses GET 200, POST 201, PUT 200, DELETE 204, GET d'un ID inexistant 404 et d'une validation 400.
3. Garder visibles l'URL et le statut HTTP dans les captures.

Les captures ne sont pas préfabriquées : elles doivent montrer les résultats de votre exécution réelle locale.
