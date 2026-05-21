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

## Swagger

- Gateway: `http://localhost:8080/swagger-ui.html`
- Catalog: `http://localhost:8081/swagger-ui.html`
- Loan: `http://localhost:8082/swagger-ui.html`

## Distributed impact demonstrated

- Inter-service call from `loan-service` to `catalog-service` using WebClient.
- Timeout on network call (`2s`) in `CatalogClient`.
- Contract dependency through REST endpoints (`/decrement` and `/increment`).
