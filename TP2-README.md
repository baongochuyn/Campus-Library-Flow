# Distributed Library

Structure:

- `api-gateway` (port 8080)
- `catalog-service` (port 8081)
- `loan-service` (port 8082)

## Run

From `demo` root:

```bash
./mvnw -f catalog-service/pom.xml clean compile
./mvnw -f loan-service/pom.xml clean compile
./mvnw -f api-gateway/pom.xml clean compile
```

In separate terminals:

```bash
cd catalog-service && ../mvnw spring-boot:run
cd loan-service && ../mvnw spring-boot:run
cd api-gateway && ../mvnw spring-boot:run
```

## API via Gateway

- `GET/POST/PUT/DELETE /api/v1/books/**`
- `POST /api/v1/loans`
- `PUT /api/v1/loans/{loanId}/return`
- `GET /api/v1/loans/students/{studentId}`

## Contrat interne

Ce contrat n'est pas exposé via le gateway ni documenté dans Swagger public. Il sert uniquement aux appels inter-services.

- `catalog-service` expose `GET /internal/books/{bookId}/availability`
- `catalog-service` expose `PUT /internal/books/{bookId}/decrement`
- `catalog-service` expose `PUT /internal/books/{bookId}/increment`
- `loan-service` appelle ces endpoints via Feign pour vérifier la disponibilité et mettre à jour le stock

Règles du contrat:

- `availability` retourne `available` et `stock`
- `decrement` est appelé après la création d'un prêt
- `increment` est appelé lors du retour d'un prêt
- Les endpoints internes restent séparés de l'API publique pour garder les responsabilités claires

## Swagger

- Gateway: `http://localhost:8080/swagger-ui.html`
- Catalog: `http://localhost:8081/swagger-ui.html`
- Loan: `http://localhost:8082/swagger-ui.html`

