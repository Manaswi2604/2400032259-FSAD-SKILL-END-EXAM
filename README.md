# Transport API - Spring Boot FSAD Exam Project

## Package
`com.klef.fsad.exam`

## Database
`fsadendexam`

## Operations
- POST: Add Transport
- DELETE: Delete Transport by ID

## MySQL Setup
Open MySQL Workbench and run:

```sql
CREATE DATABASE fsadendexam;
USE fsadendexam;
SHOW TABLES;
```

Default username/password in `application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=root
```

Change password if your MySQL password is different.

## Run Project

```bash
mvn spring-boot:run
```

Or open in IntelliJ and run:

`TransportApiApplication.java`

## Postman Testing

### Add Transport
Method: `POST`

URL:

```text
http://localhost:8080/transport/add
```

Headers:

```text
Content-Type: application/json
```

Body → raw → JSON:

```json
{
  "transportId": 101,
  "name": "College Bus",
  "date": "2026-05-02",
  "status": "Active",
  "source": "Vijayawada",
  "destination": "KLU",
  "type": "Bus",
  "capacity": 50,
  "driverName": "Ravi"
}
```

### Delete Transport
Method: `DELETE`

URL:

```text
http://localhost:8080/transport/delete/101
```

## Important Exam Points
- Transport ID is manually provided.
- Transport ID is not auto-generated.
- Entity uses `@Id`, not `@GeneratedValue`.
- Repository extends `JpaRepository<Transport, Integer>`.
- Controller uses `@PostMapping` and `@DeleteMapping`.
