# Cinema backend

A beginner-friendly Spring Boot REST API for movies, halls, showtimes, and tickets. The application uses PostgreSQL and validates its JPA mappings against the existing database schema; it does not create or seed tables.

## How to run and test

1. Create a PostgreSQL database named `cinema`, then run `schema.sql` against it. From PowerShell, use `psql -U postgres -d cinema -f .\schema.sql`. The script creates the tables and sample rows; the application does not create or seed them automatically.
2. Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables, or edit the defaults in `src/main/resources/application.properties`.
3. Start the application with `mvn spring-boot:run`. The database schema must already exist and match the entity mappings.
4. Open `requests.http` in an IDE that supports HTTP Client requests and run the examples. The seed data provides IDs 1 and 2. A few conflict examples need extra setup described next to those requests.

The app listens on `http://localhost:8080`. `spring.jpa.hibernate.ddl-auto=validate` makes Hibernate fail at startup when the existing tables do not match the mappings. `spring.jpa.open-in-view=false` keeps lazy database access inside service transactions.

### Special conflict examples

- **Showtime capacity:** Create a hall with 10 seats, then a future showtime in it. Book ten different seats (for example A1 through A10); the eleventh unique booking returns 409. Replace the ID placeholders in `requests.http` with the IDs returned by the create requests.
- **Cancellation/seat change after start:** The seeded showtimes are in the future, so make showtime 2 past temporarily in pgAdmin using the SQL in `requests.http`, book a ticket for it, and try to cancel or move that ticket. Restore the seeded timestamp afterward.
- **Changing to a smaller hall:** Create a showtime, book more tickets than the target hall can hold, and update that showtime to the smaller hall; the update returns 409.

## Git plan

1. Project setup and datasource configuration — `chore: set up Spring Boot cinema project`
2. Entity mappings and database validation — `feat: map cinema entities to existing schema`
3. Movie CRUD — `feat: add movie CRUD endpoints`
4. Hall CRUD — `feat: add hall CRUD endpoints`
5. Showtime CRUD, available seats, and duplicate-time rule — `feat: add showtime management and availability`
6. Ticket booking and core business rules — `feat: add ticket booking and cancellation rules`
7. Ticket seat changes — `feat: add ticket seat change endpoint`
8. Movie showtimes and showtime tickets endpoints — `feat: add related cinema lookup endpoints`
9. Global error handling and delete-conflict checks — `feat: return clear API errors and delete conflicts`
10. HTTP request examples and run guide — `docs: add cinema API request examples`
