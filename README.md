# Country and City API Service

This is a Spring Boot application that provides APIs to manage countries and cities.

## Requirements
- **Java 17**
- **Maven**
- **Git**
- **API Testing Tool**: Postman, Bruno, etc.

## How to Run
1. Clone the repository.
2. Ensure you have Java 17 installed.
3. Open your terminal, navigate to the project's root directory, and run the application using Maven:
   ```sh
   ./mvnw spring-boot:run
   ```
4. The application will be available at `http://localhost:8080`.

## API Endpoints
- **GET /countries**: Returns a list of all countries.
- **GET /countries/{countryId}/cities**: Returns a paginated list of cities for a specific country.
  - Query parameters: `page` (default: 0), `size` (default: 10).
- **GET /cities/{cityId}**: Returns details for a specific city by its ID.

## How to Use Endpoints

Once the application is running, you can access the endpoints using a web browser or an API testing tool.

### 1. Get all Countries
- **URL**: `http://localhost:8080/countries`
- **Method**: `GET`
- **Example Response**:
  ```json
  [
    {
      "id": 1,
      "name": "France"
    },
    {
      "id": 2,
      "name": "Spain"
    },
    {
      "id": 3,
      "name": "USA"
    }
  ]
  ```

### 2. Get Cities for a specific Country (with Pagination)
- **URL**: `http://localhost:8080/countries/{countryId}/cities`
- **Method**: `GET`
- **Path Parameters**:
  - `{countryId}`: The ID of the country (e.g., `1` for France).
- **Query Parameters**:
  - `page`: (Optional) The page number (0-indexed). Default is `0`.
  - `size`: (Optional) The number of items per page. Default is `10`.
- **Example**: `http://localhost:8080/countries/1/cities?page=0&size=1`
- **Example Response**:
  ```json
  {
    "content": [
      {
        "id": 1,
        "name": "Paris",
        "zipCode": "75000",
        "population": 2148000,
        "description": "The capital of France",
        "country": {
          "id": 1,
          "name": "France"
        }
      }
    ],
    "pageable": {
      "pageNumber": 0,
      "pageSize": 1,
      "sort": {
        "empty": true,
        "sorted": false,
        "unsorted": true
      },
      "offset": 0,
      "paged": true,
      "unpaged": false
    },
    "last": false,
    "totalPages": 2,
    "totalElements": 2,
    "size": 1,
    "number": 0,
    "sort": {
      "empty": true,
      "sorted": false,
      "unsorted": true
    },
    "first": true,
    "numberOfElements": 1,
    "empty": false
  }
  ```

### 3. Get City Details by ID
- **URL**: `http://localhost:8080/cities/{cityId}`
- **Method**: `GET`
- **Path Parameters**:
  - `{cityId}`: The ID of the city (e.g., `1` for Paris).
- **Example**: `http://localhost:8080/cities/1`
- **Example Response**:
  ```json
  {
    "id": 1,
    "name": "Paris",
    "zipCode": "75000",
    "population": 2148000,
    "description": "The capital of France",
    "country": {
      "id": 1,
      "name": "France"
    }
  }
  ```

## OpenAPI / Swagger Documentation
Once the application is running, you can access the Swagger UI at:
[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

The OpenAPI JSON definition is available at:
[http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## Database
The application uses an in-memory **H2 Database**. You can access the H2 console at:
[http://localhost:8080/h2-console](http://localhost://localhost:8080/h2-console)
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **User Name**: `sa`
- **Password**: empty

## Functional Requirements Fulfilled
- [x] **Country Model**: ID, Name.
- [x] **City Model**: ID, Name, ZipCode, Population, Description, Country relation.
- [x] **Endpoints**: 
  - List Countries
  - List Cities by Country (with pagination)
  - City details by ID
- [x] **OpenAPI Specification**: Integrated using Springdoc.
- [x] **Pagination**: Implemented on the cities-by-country endpoint.
- [x] **Java 17**: Project configured to use Java 17.
