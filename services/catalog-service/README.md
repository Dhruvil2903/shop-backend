# Catalog service

Shows the products of the shoe shop. It owns the product data,
no other service reads its database.

## API
| Call | Answer |
|---|---|
| `GET /api/v1/products?category=trail&page=0&size=24` | One page of products |
| `GET /api/v1/products/{id}` | One product, or 404 |

The full contract: [catalog.yaml](../../contracts/api/catalog.yaml)

## Run it
From the top folder, with Docker open:

```bash
docker compose up -d --wait
./mvnw spring-boot:run -pl services/catalog-service -Dspring-boot.run.profiles=local
```

## Test it
```bash
./mvnw verify -pl services/catalog-service
```

## Good to know
- Flyway creates the tables, Hibernate only checks them.
- The tests use a real PostgreSQL in Docker, not H2.