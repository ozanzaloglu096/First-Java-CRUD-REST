# First-Java-CRUD-REST

**Student ID:** 79789  
**Author:** Ozan Zaloglu (Vistula University, Engineering of Artificial Intelligence)

A Spring Boot customer CRUD application with a **Vaadin web GUI** and a **REST API (JSON)**.
It extends my earlier [First Java CRUD](https://github.com/ozanzaloglu096/Firs-Java-CRUD) project.
The GUI and the REST API use the same `CustomerRepository` and the same H2 database,
so changes made through the API are visible in the GUI and the other way round.

## Technologies

- Java 21, Spring Boot 4, Spring Web MVC, Spring Data JPA
- H2 in-memory database (5 sample customers are loaded at startup)
- Vaadin (graphical user interface)
- Maven (Maven Wrapper included, so Maven does not need to be installed)

## Project structure

| File | Responsibility |
|---|---|
| `Customer.java` | JPA entity: `id`, `firstName`, `lastName`, `email` |
| `CustomerRepository.java` | Spring Data JPA repository (database access, name filtering) |
| `CustomerRestController.java` | REST endpoints under `/api/customers` |
| `InfoController.java` | `GET /api/info` |
| `CustomerStatisticsController.java` | `GET /api/customers/statistics` (added by my partner via Pull Request) |
| `ApiExceptionHandler.java` | Converts errors into JSON with the correct HTTP status |
| `MainView.java`, `CustomerEditor.java` | Vaadin GUI |
| `CrudWithVaadinApplication.java` | Application entry point, loads sample data |

## Running the application

Requirements: **Java 21** (JDK) installed.

```bash
git clone https://github.com/ozanzaloglu096/First-Java-CRUD-REST.git
cd First-Java-CRUD-REST
./mvnw spring-boot:run          # Windows: mvnw.cmd spring-boot:run
```

Then open:

- GUI: http://localhost:8080
- API: http://localhost:8080/api/customers
- Info: http://localhost:8080/api/info

The first start can take a few minutes because Maven and Vaadin download their dependencies.

## API endpoints

| Method | Endpoint | Description | Success | Errors |
|---|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 | |
| GET | `/api/customers?name=John` | Filter by first or last name (contains, case-insensitive) | 200 | |
| GET | `/api/customers/{id}` | Return one customer | 200 | 404, 400 (id not a number) |
| POST | `/api/customers` | Create a customer | 201 + `Location` header | 400 |
| PUT | `/api/customers/{id}` | Update a customer | 200 | 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204 | 404 |
| GET | `/api/customers/statistics` | Total number of customers (added by my partner via Pull Request) | 200 | |
| GET | `/api/info` | Student ID, application name and version (no authentication) | 200 | |

Validation rules for POST and PUT: `firstName` and `lastName` are required, and `email` must be a valid e-mail address.
Otherwise the API returns `400 Bad Request`.

Error response example (`GET /api/customers/999`):

```json
{
  "timestamp" : "2026-12-05T10:15:30.123",
  "status" : 404,
  "error" : "Not Found",
  "message" : "Customer with id 999 not found"
}
```

## Example requests (curl)

```bash
# all customers
curl -i http://localhost:8080/api/customers

# filter by name
curl -i "http://localhost:8080/api/customers?name=Bauer"

# one customer
curl -i http://localhost:8080/api/customers/1

# create (201 Created)
curl -i -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Smith","email":"john.smith@example.com"}'

# update (200 OK)
curl -i -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Jack","lastName":"Bauer","email":"jack.new@example.com"}'

# delete (204 No Content)
curl -i -X DELETE http://localhost:8080/api/customers/2

# error: not found (404)
curl -i http://localhost:8080/api/customers/999

# error: invalid data (400)
curl -i -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"","lastName":"Smith","email":"wrong"}'

# statistics and info
curl -i http://localhost:8080/api/customers/statistics
curl -i http://localhost:8080/api/info
```

The same requests are in [`requests.http`](requests.http) for the IntelliJ IDEA HTTP Client.

## Screenshots

All screenshots are in the [`doc`](doc) directory.

| File | Shows |
|---|---|
| [`01-application-running.jpg`](doc/01-application-running.jpg) | Application started locally (Spring Boot log) |
| [`02-get-all-customers.jpg`](doc/02-get-all-customers.jpg) | `GET /api/customers` → 200 |
| [`03-get-customer-by-id.jpg`](doc/03-get-customer-by-id.jpg) | `GET /api/customers/1` → 200 |
| [`04-filter-by-name.jpg`](doc/04-filter-by-name.jpg) | `GET /api/customers?name=Bauer` → 200 |
| [`05-post-create-customer.jpg`](doc/05-post-create-customer.jpg) | `POST /api/customers` → 201 Created |
| [`06-put-update-customer.jpg`](doc/06-put-update-customer.jpg) | `PUT /api/customers/7` → 200 |
| [`07-delete-customer.jpg`](doc/07-delete-customer.jpg) | `DELETE /api/customers/6` → 204 No Content |
| [`08-error-404-not-found.jpg`](doc/08-error-404-not-found.jpg) | `GET /api/customers/999` → 404 Not Found |
| [`09-error-400-bad-request.jpg`](doc/09-error-400-bad-request.jpg) | `POST` with invalid data → 400 Bad Request |
| [`10-api-info.jpg`](doc/10-api-info.jpg) | `GET /api/info` → 200 |
| [`11-gui-shows-same-data.jpg`](doc/11-gui-shows-same-data.jpg) | Vaadin GUI showing the changes made through the REST API |
| [`12-statistics.jpg`](doc/12-statistics.jpg) | `GET /api/customers/statistics` → 200 (partner contribution) |

## Team collaboration (Pull Requests)

- Pull Request from my partner Murat (79865) in my repository (`GET /api/customers/statistics`): https://github.com/ozanzaloglu096/First-Java-CRUD-REST/pull/1
- My Pull Request in my partner's repository (murat79865/First-Java-CRUD-REST): https://github.com/murat79865/First-Java-CRUD-REST/pull/1
