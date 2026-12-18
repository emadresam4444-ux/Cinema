# Cinema backend

A beginner-friendly Spring Boot REST API for movies, halls, showtimes, and tickets. The application uses PostgreSQL and validates its JPA mappings against the database schema.

## How to run and test

1. Create a PostgreSQL database named `cinema`. Open the supplied `schema.sql` in pgAdmin, select that database, and run the script once. It creates the four tables and adds sample movies, halls, showtimes, and two tickets for seats C7 and C8 at the first showtime.
2. Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables, or edit the defaults in `src/main/resources/application.properties`.
3. Start the application with `mvn spring-boot:run`. The database schema must already exist and match the entity mappings.
4. Use the UUIDs returned by the API when referring to movies, halls, showtimes, or tickets. The sample UUIDs are listed in `schema.sql`.

The app listens on `http://localhost:8080`. `spring.jpa.hibernate.ddl-auto=validate` makes Hibernate fail at startup when the existing tables do not match the mappings. `spring.jpa.open-in-view=false` keeps lazy database access inside service transactions.

IDs are UUIDs rather than sequential numbers. UUIDs are identifiers, not authorization: they do not replace authentication or access-control checks.

### Special conflict examples

- **Showtime capacity:** Create a hall with 10 seats, then a future showtime in it. Book ten different seats (for example A1 through A10); the eleventh unique booking returns 409. Use the UUIDs returned by the create requests.
- **Cancellation/seat change after start:** The seeded showtimes are initially in the future. To test this, temporarily move the second seeded showtime into the past in pgAdmin:

  ```sql
  UPDATE showtimes
  SET starts_at = CURRENT_TIMESTAMP - INTERVAL '1 hour'
  WHERE id = 'da78a3f4-d720-41b8-ae41-aeeaf7b427aa';
  ```

  Book a ticket for that showtime and try to cancel or move the ticket. Restore its future start time afterward:

  ```sql
  UPDATE showtimes
  SET starts_at = CURRENT_TIMESTAMP + INTERVAL '31 days'
  WHERE id = 'da78a3f4-d720-41b8-ae41-aeeaf7b427aa';
  ```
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
