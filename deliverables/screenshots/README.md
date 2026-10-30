# Captures du projet AutoLoc — Atelier 5

## Captures Swagger déjà générées (réelles)

Les fichiers suivants ont été capturés depuis l'application réellement démarrée avec Chrome headless :

- `swagger-ui.png` — page principale Swagger UI.
- `swagger-vehicules.png` — groupe Véhicules.
- `swagger-clients.png` — groupe Clients.
- `swagger-agences.png` — groupe Agences.

URL utilisée : `http://localhost:8081/api/swagger-ui/index.html` (port 8081 car le port 8080 était occupé par Oracle `TNSLSNR.EXE` sur ce poste).

## Captures Postman à prendre manuellement

Postman n'a pas pu être automatisé pour produire des captures d'écran authentiques. Les fichiers suivants doivent être capturés depuis l'interface Postman après import de la collection et de l'environnement :

- `postman-get-vehicules.png` — GET `/api/vehicules` avec statut 200.
- `postman-post-vehicules.png` — POST `/api/vehicules` avec statut 201 et corps JSON.
- `postman-put-vehicules.png` — PUT `/api/vehicules/{{vehiculeId}}` avec statut 200.
- `postman-delete-vehicules.png` — DELETE `/api/vehicules/{{vehiculeId}}` avec statut 204.
- `postman-get-clients.png` — GET `/api/clients` avec statut 200.
- `postman-post-clients.png` — POST `/api/clients` avec statut 201.
- `postman-get-agences.png` — GET `/api/agences` avec statut 200.
- `postman-post-agences.png` — POST `/api/agences` avec statut 201.
- `postman-error-404.png` — GET d'un identifiant inexistant avec statut 404.
- `postman-error-400.png` — POST invalide avec statut 400.

Conseils : garder visibles l'URL, la méthode, le corps de requête et les onglets **Body** / **Test Results** dans chaque capture.

## Preuve d'exécution automatisée

Le fichier `../newman-run.txt` contient la sortie complète de l'exécution de la collection Postman avec Newman : 21 requêtes, 21 tests, 21 assertions, 0 échec. Le fichier `../newman-report.json` contient le rapport JSON détaillé.
