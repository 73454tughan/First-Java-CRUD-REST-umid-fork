# First Java CRUD REST

**Student ID:** 72995 (Umid Kalbizada)

A Spring Boot REST API. Data is held in memory and resets when the server restarts. Install Java 17 and Maven 3.9 or later. The statistics endpoint is added by Tughan in a pull request.

## Run the application

```bash
mvn spring-boot:run
```

The app starts on **http://localhost:8080**

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/customers | Get all customers |
| GET | /api/customers/{id} | Get customer by ID |
| POST | /api/customers | Create a new customer |
| PUT | /api/customers/{id} | Update a customer |
| DELETE | /api/customers/{id} | Delete a customer |
| GET | /api/customers?name=John | Filter by name |
| GET | /api/customers/statistics | Get statistics (partner endpoint) |
| GET | /api/info | Application information |

## Example requests

```bash
# Get all customers
curl http://localhost:8080/api/customers

# Get by ID
curl http://localhost:8080/api/customers/1

# Create
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Doe","email":"john@example.com"}'

# Update
curl -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Jane","lastName":"Doe","email":"jane@example.com"}'

# Delete
curl -X DELETE http://localhost:8080/api/customers/1

# Filter by name
curl http://localhost:8080/api/customers?name=John

# Statistics
curl http://localhost:8080/api/customers/statistics

# App info
curl http://localhost:8080/api/info
```

## Pull Requests

- Partner PR (Cihan → Umid repo): _LINK_HERE_
- My PR (Umid → Cihan repo): _LINK_HERE_
