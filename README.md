# eCommerce monolith

This Spring Boot backend runs the user, product, cart and order APIs in one Java application. All four share a PostgreSQL database. For the separate services, see [ecommerce-microservices](https://github.com/Aashish7262/ecommerce-microservices).

| Resource | API path |
| --- | --- |
| Users | `/api/users` |
| Products | `/api/products` |
| Cart | `/api/cart` |
| Orders | `/api/orders` |

## Run locally

1. Use Java 17 and PostgreSQL on `localhost:5432`. Create a database named `ecomdb` and grant the application user permission to create tables.
2. Set `POSTGRES_USER` and `POSTGRES_PASSWORD` in the environment of the Java process.
3. Run `./mvnw spring-boot:run` or `.\mvnw.cmd spring-boot:run` on Windows. The default HTTP port is 8080.

The optional Compose file starts PostgreSQL and pgAdmin. It expects an existing Docker network and volume both named `postgres`, plus `PGADMIN_DEFAULT_EMAIL` and `PGADMIN_DEFAULT_PASSWORD` alongside the database variables. Create `ecomdb` separately. If the microservices stack already runs PostgreSQL on port 5432, use that instance or stop it before starting another.

Hibernate logs SQL parameter values at TRACE level in this development configuration. Use sample data and keep logs private.
