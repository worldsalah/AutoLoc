# API AutoLoc — Notes Atelier 5

## A. Endpoints REST exposés

Le contexte global est `/api` (`server.servlet.context-path=/api`). Les mappings des contrôleurs ne contiennent donc pas `/api`.

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs attendues |
|---|---|---|---|---|
| AgenceController | GET `/api/agences` | `IAgenceService.findAll()` | 200 | — |
| AgenceController | GET `/api/agences/{id}` | `IAgenceService.findById(id)` | 200 | 404 |
| AgenceController | POST `/api/agences` | `IAgenceService.create()` | 201 | 400 |
| AgenceController | PUT `/api/agences/{id}` | `IAgenceService.update()` | 200 | 400, 404 |
| AgenceController | DELETE `/api/agences/{id}` | `IAgenceService.deleteById()` | 204 | 404 |
| ClientController | GET `/api/clients` | `IClientService.findAll()` | 200 | — |
| ClientController | GET `/api/clients/{id}` | `IClientService.findById(id)` | 200 | 404 |
| ClientController | POST `/api/clients` | `IClientService.create()` | 201 | 400 |
| ClientController | PUT `/api/clients/{id}` | `IClientService.update()` | 200 | 400, 404 |
| ClientController | DELETE `/api/clients/{id}` | `IClientService.deleteById()` | 204 | 404 |
| VehiculeController | GET `/api/vehicules` | `IVehiculeService.findAll()` | 200 | — |
| VehiculeController | GET `/api/vehicules/{id}` | `IVehiculeService.findById(id)` | 200 | 404 |
| VehiculeController | POST `/api/vehicules` | `IVehiculeService.create()` | 201 | 400, 404 (agence) |
| VehiculeController | PUT `/api/vehicules/{id}` | `IVehiculeService.update()` | 200 | 400, 404 |
| VehiculeController | DELETE `/api/vehicules/{id}` | `IVehiculeService.deleteById()` | 204 | 404 |

## B. Validation métier

Les validations existantes des services sont conservées et utilisées par les contrôleurs :

- **Agence** : nom, ville et adresse obligatoires.
- **Client** : nom, prénom, email, numéro de permis et date d'inscription obligatoires.
- **Vehicule** : immatriculation, marque, modèle, catégorie, statut, tarif et agence obligatoires ; tarif non négatif ; l'agence référencée doit exister.

Toute règle violée lève `IllegalArgumentException`, transformée en **400** par `GlobalExceptionHandler`. Un identifiant absent lève `ResourceNotFoundException`, transformée en **404**.

## C. Sérialisation JSON et relations JPA

- `Vehicule.agence` est une relation `@ManyToOne` sérialisée dans les réponses ; l'agence est résolue en base dans `VehiculeServiceImpl` avant création/modification.
- Les collections inverses (`Agence.employes`, `Agence.vehicules`, `Client.reservations`, `Vehicule.maintenances`, `Vehicule.reservations`, `Vehicule.equipements`) portent `@JsonIgnore` afin d'éviter les boucles infinies et les erreurs de proxy Hibernate.
- `spring.jpa.open-in-view=true` est activé pour permettre le chargement des relations paresseuses pendant la sérialisation des réponses.
- Aucun DTO n'a été introduit : le projet existant expose directement les entités, comme en Atelier 4.

## D. Documentation OpenAPI

`OpenApiConfig` déclare le document `AutoLoc API` (version `1.0.0`). Les contrôleurs utilisent :

- `@Tag` pour les groupes **Véhicules**, **Clients**, **Agences** ;
- `@Operation` pour les résumés en français ;
- `@ApiResponses` / `@ApiResponse` pour les codes 200, 201, 204, 400 et 404 ;
- `@Parameter` pour documenter les `@PathVariable`.

URLs :

- Swagger UI : `http://localhost:8080/api/swagger-ui.html`
- OpenAPI JSON : `http://localhost:8080/api/v3/api-docs`

## E. Gestion globale des erreurs

Le `GlobalExceptionHandler` existant est réutilisé :

| Exception | Statut HTTP |
|---|---|
| `ResourceNotFoundException` | 404 |
| `IllegalArgumentException` | 400 |
| `HttpMessageNotReadableException` | 400 |
| `MethodArgumentTypeMismatchException` | 400 |
| `DataIntegrityViolationException` | 400 |
| Autre `Exception` | 500 |

## F. Réponses aux questions de l'atelier

1. `DispatcherServlet` reçoit les requêtes HTTP et les dirige vers la méthode de contrôleur correspondant au mapping Spring MVC.
2. Le contrôleur dépend de l'interface de service afin de respecter la séparation des couches et de réduire le couplage avec l'implémentation.
3. POST renvoie **201** pour signaler une création ; DELETE renvoie **204** sans corps. Une ressource absente est une erreur côté client (**404**) et non une erreur serveur (**500**).
4. Les contrôleurs ajoutés exposent le CRUD complet de Véhicule, Client et Agence. Les autres contrôleurs existants (Contrat, Employe, Equipement, Maintenance, Paiement, Reservation) sont conservés.
5. Exposer directement les entités JPA couple le contrat API au modèle de persistance et peut exposer des champs internes ou provoquer des cycles JSON. Des DTO pourraient séparer ces contrats dans une évolution future.

## G. Vérifications réalisées

Les tests HTTP réels ont été exécutés sur les 15 endpoints : GET liste, GET par identifiant, POST, PUT, DELETE, GET d'un identifiant inexistant (404) et POST invalide (400). Les tests ont été réalisés avec le profil H2 en mémoire car le mot de passe MySQL local n'était pas disponible. Les statuts observés correspondent aux codes documentés.
