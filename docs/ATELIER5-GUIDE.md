# Guide Atelier 5 — AutoLoc API (Spring MVC & SpringDoc)

Ce guide décrit l'API REST du projet **AutoLoc** pour l'Atelier 5 : architecture, dépendances, contrôleurs, endpoints, documentation Swagger, tests Postman et procédure de démonstration.

## 1. Architecture du projet

```
src/main/java/tn/esprit/autoloc
├── AutolocApiApplication.java      Point d'entrée Spring Boot
├── domain/                         Entités JPA et énumérations
│   ├── Agence.java
│   ├── Client.java
│   ├── Vehicule.java
│   └── ...
├── repository/                     Interfaces Spring Data JPA
│   ├── IAgenceRepository.java
│   ├── IClientRepository.java
│   └── IVehiculeRepository.java
├── service/                        Interfaces et implémentations métier
│   ├── IAgenceService.java  / AgenceServiceImpl.java
│   ├── IClientService.java  / ClientServiceImpl.java
│   └── IVehiculeService.java / VehiculeServiceImpl.java
├── exception/
│   └── ResourceNotFoundException.java
└── web/controller/                 Couche REST
    ├── AgenceController.java
    ├── ClientController.java
    ├── VehiculeController.java
    ├── GlobalExceptionHandler.java
    └── OpenApiConfig.java
```

Règle respectée : les contrôleurs appellent uniquement les interfaces de service. Aucun contrôleur n'accède directement aux repositories.

## 2. Dépendance ajoutée

Dans `pom.xml` :

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>3.0.0</version>
</dependency>
```

Le projet utilise **Spring Boot 4.1.1** et **Java 17**. SpringDoc **3.x** est la branche compatible avec Spring Boot 4.x.

Une dépendance H2 (`scope runtime`) a également été ajoutée uniquement pour permettre un profil de vérification locale sans MySQL :

```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

Le profil par défaut reste MySQL.

## 3. Configuration

`src/main/resources/application.properties` :

```properties
server.servlet.context-path=/api

spring.datasource.url=jdbc:mysql://localhost:3306/autoloc_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.open-in-view=true
```

Le contexte `/api` est défini une seule fois. Les contrôleurs ne répètent donc pas `/api` dans leurs mappings.

Profil H2 de vérification (`application-h2.properties`) :

```properties
spring.datasource.url=jdbc:h2:mem:autoloc;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
```

## 4. Contrôleurs créés

| Contrôleur | Route de base | Service injecté | Tag Swagger |
|---|---|---|---|
| `VehiculeController` | `/vehicules` | `IVehiculeService` | Véhicules |
| `ClientController` | `/clients` | `IClientService` | Clients |
| `AgenceController` | `/agences` | `IAgenceService` | Agences |

Avec le contexte `/api`, les URL publiques sont `/api/vehicules`, `/api/clients` et `/api/agences`.

## 5. Endpoints CRUD

### Véhicules

| Méthode | URL | Succès | Erreurs |
|---|---|---|---|
| GET | `/api/vehicules` | 200 | — |
| GET | `/api/vehicules/{id}` | 200 | 404 |
| POST | `/api/vehicules` | 201 | 400 |
| PUT | `/api/vehicules/{id}` | 200 | 400, 404 |
| DELETE | `/api/vehicules/{id}` | 204 | 404 |

Corps de création / modification :

```json
{
  "immatriculation": "198-TUN-2026",
  "marque": "Toyota",
  "modele": "Yaris",
  "categorie": "CITADINE",
  "tarifJournalier": 120.0,
  "statut": "DISPONIBLE",
  "agence": { "idAgence": 1 }
}
```

### Clients

| Méthode | URL | Succès | Erreurs |
|---|---|---|---|
| GET | `/api/clients` | 200 | — |
| GET | `/api/clients/{id}` | 200 | 404 |
| POST | `/api/clients` | 201 | 400 |
| PUT | `/api/clients/{id}` | 200 | 400, 404 |
| DELETE | `/api/clients/{id}` | 204 | 404 |

Corps de création / modification :

```json
{
  "nom": "Ben Ali",
  "prenom": "Amine",
  "email": "amine.benali.demo@example.com",
  "telephone": "22111222",
  "numPermis": "TN-DEMO-2026-01",
  "dateInscription": "2026-10-23"
}
```

### Agences

| Méthode | URL | Succès | Erreurs |
|---|---|---|---|
| GET | `/api/agences` | 200 | — |
| GET | `/api/agences/{id}` | 200 | 404 |
| POST | `/api/agences` | 201 | 400 |
| PUT | `/api/agences/{id}` | 200 | 400, 404 |
| DELETE | `/api/agences/{id}` | 204 | 404 |

Corps de création / modification :

```json
{
  "nom": "Agence Centre",
  "ville": "Tunis",
  "adresse": "12 Avenue Habib Bourguiba",
  "telephone": "71222333"
}
```

## 6. Codes HTTP

| Code | Signification dans l'API |
|---|---|
| 200 OK | Lecture ou modification réussie |
| 201 CREATED | Ressource créée (POST) |
| 204 NO CONTENT | Suppression réussie, sans corps |
| 400 BAD REQUEST | Données invalides, JSON illisible ou contrainte métier violée |
| 404 NOT FOUND | Identifiant inexistant (`ResourceNotFoundException`) |
| 500 INTERNAL SERVER ERROR | Erreur inattendue |

Le `GlobalExceptionHandler` existant a été conservé et complété pour renvoyer 400 sur un JSON mal formé, un paramètre de type invalide ou une violation d'intégrité.

## 7. Swagger / OpenAPI

Une fois l'application démarrée sur le port 8080 :

- Swagger UI : <http://localhost:8080/api/swagger-ui.html>
- Variante directe : <http://localhost:8080/api/swagger-ui/index.html>
- JSON OpenAPI : <http://localhost:8080/api/v3/api-docs>

La configuration `OpenApiConfig` déclare :

- Titre : **AutoLoc API**
- Description : **API REST de gestion de location de véhicules**
- Version : **1.0.0**

Les trois groupes sont visibles dans Swagger UI : **Véhicules**, **Clients**, **Agences**.

## 8. Démarrage dans IntelliJ IDEA

1. Ouvrir le dossier `AutoLoc-Atelier5-Ready` comme projet Maven.
2. Vérifier que le JDK du projet est **Java 17** (`File > Project Structure > Project SDK`).
3. Laisser IntelliJ importer les dépendances Maven.
4. Vérifier les identifiants MySQL dans `application.properties`.
5. Démarrer MySQL et créer la base si nécessaire (la propriété `createDatabaseIfNotExist=true` aide).
6. Lancer la classe `tn.esprit.autoloc.AutolocApiApplication`.
7. Attendre le message `Started AutolocApiApplication`.
8. Ouvrir <http://localhost:8080/api/swagger-ui.html>.

Si le port 8080 est occupé (par exemple par Oracle `TNSLSNR.EXE`), lancer avec :

```
--server.port=8081
```

et utiliser `http://localhost:8081/api/...` dans Postman.

## 9. Import de la collection Postman

1. Ouvrir Postman.
2. `Import` → `Files`.
3. Sélectionner `postman/AutoLoc-Atelier5.postman_collection.json`.
4. La collection **AutoLoc – Atelier 5** apparaît avec les dossiers **Agences**, **Clients** et **Vehicules**.

## 10. Import de l'environnement Postman

1. Dans Postman : `Import` → `Files`.
2. Sélectionner `postman/AutoLoc-Local.postman_environment.json`.
3. Sélectionner l'environnement **AutoLoc - Local** en haut à droite.
4. Vérifier la variable `baseUrl` : `http://localhost:8080` (ou `http://localhost:8081` si le port 8080 est occupé).

## 11. Ordre d'exécution pour la démonstration

1. **Agences → GET - Lister** (200, liste éventuellement vide).
2. **Agences → POST - Créer** (201, mémorise `agenceId`).
3. **Agences → GET - Consulter créé** (200).
4. **Agences → PUT - Modifier** (200).
5. **Clients → POST - Créer** (201, mémorise `clientId`).
6. **Clients → GET - Lister** (200).
7. **Clients → GET - Consulter créé** (200).
8. **Clients → PUT - Modifier** (200).
9. **Vehicules → POST - Créer** (201, mémorise `vehiculeId`, utilise `{{agenceId}}`).
10. **Vehicules → GET - Lister** (200).
11. **Vehicules → GET - Consulter créé** (200).
12. **Vehicules → PUT - Modifier** (200).
13. **GET - ID inexistant (404)** dans chaque dossier.
14. **POST - Validation 400** dans chaque dossier.
15. **DELETE** pour Véhicule, Client puis Agence (204), puis re-GET pour constater le 404.

## 12. Erreurs fréquentes et solutions

| Erreur | Cause probable | Solution |
|---|---|---|
| `Access denied for user 'root'@'localhost'` | Mot de passe MySQL différent du fichier de configuration | Renseigner le vrai mot de passe dans `spring.datasource.password` |
| `Port 8080 was already in use` | Oracle `TNSLSNR.EXE` ou une autre application écoute sur 8080 | Libérer le port ou démarrer avec `--server.port=8081` |
| `Table 'autoloc_db.xxx' doesn't exist` | Base non créée ou `ddl-auto` incorrect | Garder `spring.jpa.hibernate.ddl-auto=update`, vérifier l'URL JDBC |
| Swagger UI affiche une page blanche | URL sans le contexte `/api` | Utiliser `http://localhost:8080/api/swagger-ui.html` |
| 404 sur toutes les routes | Contexte `/api` oublié dans Postman | Vérifier que `baseUrl` ne contient pas `/api` et que les requêtes utilisent `{{baseUrl}}/api/...` |
| `Cannot deserialize value of type ...` | Type JSON incorrect (enum, date, nombre) | Utiliser les valeurs exactes : `CITADINE`, `DISPONIBLE`, date `AAAA-MM-JJ` |
| Violation de contrainte sur l'immatriculation ou l'email | Valeur unique déjà utilisée | Changer l'immatriculation, l'email ou le numéro de permis |
| `LazyInitializationException` | Relations non chargées hors session | `spring.jpa.open-in-view=true` est activé dans ce projet |

## 13. Vérification rapide sans MySQL

Pour une démonstration ou un test rapide, le profil H2 en mémoire peut être utilisé :

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=h2"
```

Les données sont alors perdues à l'arrêt. Le profil par défaut reste MySQL.
