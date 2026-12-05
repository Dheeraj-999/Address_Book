# Address Book Application - Spring Boot REST API

## Project Overview

Address Book Application is a backend REST API built with Spring Boot, Java, and Maven. It demonstrates RESTful web service development, layered architecture, data transfer objects, model mapping, service-layer implementation, exception handling, and in-memory data management.

The application allows users to:

- Retrieve all contacts from the address book.
- Search for a contact using its unique ID.
- Create new contacts.
- Update existing contact details.
- Delete contacts from the address book.
- Receive meaningful error responses for invalid contact requests.

The project follows a layered architecture that separates the controller, service, model, DTO, mapper, and exception-handling components. This improves readability, maintainability, testability, and separation of concerns.

Contact records are currently stored in an in-memory `ArrayList`, so the data is reset whenever the application restarts.

## Technologies Used

- **Programming Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **Testing Framework:** JUnit 5
- **Mocking Framework:** Mockito
- **API Testing Tool:** Postman
- **IDE:** IntelliJ IDEA
- **JDK:** Java 21 or later
- **Server:** Embedded Apache Tomcat
- **Interface:** REST API (JSON)
- **Data Storage:** In-memory ArrayList

## Project Structure

```text
Address_Book/
|
+-- src/
|   +-- main/
|   |   +-- java/
|   |   |   +-- com/addressbook/
|   |   |       +-- AddressBookApplication.java
|   |   |       +-- controller/
|   |   |       |   +-- AddressBookController.java
|   |   |       +-- dto/
|   |   |       |   +-- AddressBookDTO.java
|   |   |       +-- exception/
|   |   |       |   +-- ContactNotFoundException.java
|   |   |       |   +-- GlobalExceptionHandler.java
|   |   |       +-- mapper/
|   |   |       |   +-- AddressBookMapper.java
|   |   |       +-- model/
|   |   |       |   +-- AddressBook.java
|   |   |       +-- service/
|   |   |           +-- AddressBookService.java
|   |   |           +-- AddressBookServiceImpl.java
|   |   +-- resources/
|   |       +-- application.properties
|   +-- test/
|       +-- java/
|           +-- com/addressbook/
|               +-- AddressBookApplicationTest.java
|               +-- controller/
|               |   +-- AddressBookControllerTest.java
|               +-- dto/
|               |   +-- AddressBookDTOTest.java
|               +-- exception/
|               |   +-- ContactNotFoundExceptionTest.java
|               |   +-- GlobalExceptionHandlerTest.java
|               +-- mapper/
|               |   +-- AddressBookMapperTest.java
|               +-- model/
|               |   +-- AddressBookTest.java
|               +-- service/
|                   +-- AddressBookServiceTest.java
|                   +-- AddressBookServiceImplTest.java
+-- pom.xml
+-- README.md
```

## Use Cases Implemented

### Section 1 - UC1: Create Address Book Spring Project

Created the Spring Boot foundation for the Address Book REST API.

**Implemented Features:**

- Created a Spring Boot project using Maven.
- Configured the main application class with `@SpringBootApplication`.
- Configured embedded Apache Tomcat and application properties.
- Established the initial project structure.
- Added an application context loading test using JUnit 5.

**Main Class:** `AddressBookApplication.java`

### Section 1 - UC2: Create REST Controller

Created a REST controller to demonstrate HTTP methods and handle Address Book API requests.

**Implemented Features:**

- Created `AddressBookController` with `@RestController`.
- Configured the base endpoint with `@RequestMapping`.
- Implemented GET, POST, PUT, and DELETE operations.
- Used `ResponseEntity` to return HTTP responses.
- Accepted JSON request bodies with `@RequestBody`.
- Added SLF4J logging.
- Tested the REST endpoints using Postman.

**API Endpoints:**

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/addressbook/` | Retrieve all contacts |
| GET | `/addressbook/get/{id}` | Retrieve a contact by ID |
| POST | `/addressbook/create` | Create a new contact |
| PUT | `/addressbook/update/{id}` | Update an existing contact |
| DELETE | `/addressbook/delete/{id}` | Delete a contact |

### Section 2 - UC1: Introduce DTO and Model

Introduced separate model and data transfer object classes to organize contact data and keep internal objects separate from API objects.

**Implemented Features:**

- Created `AddressBook` to represent contact information.
- Created `AddressBookDTO` for API data transfer.
- Used private fields with getters and setters.
- Added constructors for object initialization.
- Implemented `AddressBookMapper` to convert between DTO and model objects.
- Avoided exposing the model directly through the API.
- Added unit tests for the model, DTO, mapper, and controller.

**Model Fields:**

| Field | Type | Description |
|---|---|---|
| id | int | Unique contact identifier |
| firstName | String | First name of the contact |
| lastName | String | Last name of the contact |
| phoneNumber | String | Contact phone number |

### Section 2 - UC2: Introduce Service Layer

Introduced a dedicated service layer to separate business logic from the REST controller.

**Implemented Features:**

- Created the `AddressBookService` interface.
- Implemented business operations in `AddressBookServiceImpl`.
- Moved contact-management operations out of the controller.
- Used constructor-based dependency injection.
- Added SLF4J logging for service operations.
- Added service-layer unit tests using JUnit 5 and Mockito.

**Service Operations:**

| Method | Description |
|---|---|
| `getAllContacts()` | Retrieves all contacts |
| `getContactById(int id)` | Retrieves a contact using its ID |
| `createContact(AddressBookDTO dto)` | Creates a contact |
| `updateContact(int id, AddressBookDTO dto)` | Updates contact details |
| `deleteContact(int id)` | Deletes a contact |

### Section 2 - UC3: Store Address Book Data in Memory

Implemented CRUD operations using an in-memory `ArrayList`.

**Implemented Features:**

- Used `ArrayList<AddressBook>` to store contact records.
- Implemented automatic ID generation.
- Added, retrieved, updated, and deleted contacts in the collection.
- Added `ContactNotFoundException` for missing contacts.
- Implemented global exception handling with `@RestControllerAdvice`.
- Returned appropriate HTTP status codes.
- Added unit tests covering successful and unsuccessful operations.

**Data Storage:** `ArrayList<AddressBook>`

**Custom Exception:** `ContactNotFoundException.java`

**Global Exception Handler:** `GlobalExceptionHandler.java`

**Note:** Contact records are stored in application memory and are lost when the application restarts.

## REST API Reference

Base URL:

```text
http://localhost:8080/addressbook
```

| Operation | Method | Endpoint | Expected Status |
|---|---|---|---|
| Get all contacts | GET | `/` | 200 OK |
| Get contact by ID | GET | `/get/{id}` | 200 OK |
| Create contact | POST | `/create` | 201 Created |
| Update contact | PUT | `/update/{id}` | 200 OK |
| Delete contact | DELETE | `/delete/{id}` | 200 OK |
| Contact not found | GET/PUT/DELETE | Relevant ID endpoint | 404 Not Found |

## Sample API Requests

### Create Contact

**POST** `http://localhost:8080/addressbook/create`

```json
{
    "firstName": "Dheeraj",
    "lastName": "Buchha",
    "phoneNumber": "9876543210"
}
```

### Retrieve All Contacts

**GET** `http://localhost:8080/addressbook/`

### Retrieve Contact by ID

**GET** `http://localhost:8080/addressbook/get/1`

### Update Contact

**PUT** `http://localhost:8080/addressbook/update/1`

```json
{
    "firstName": "Dheeraj",
    "lastName": "Buchha",
    "phoneNumber": "9999999999"
}
```

### Delete Contact

**DELETE** `http://localhost:8080/addressbook/delete/1`

### Contact Not Found

**GET** `http://localhost:8080/addressbook/get/99`

Returns HTTP `404 Not Found` with a descriptive error body.

## Sample API Response

**Create Contact - 201 Created**

```json
{
    "id": 1,
    "firstName": "Dheeraj",
    "lastName": "Buchha",
    "phoneNumber": "9876543210"
}
```

**Retrieve All Contacts - 200 OK**

```json
[
    {
        "id": 1,
        "firstName": "Dheeraj",
        "lastName": "Buchha",
        "phoneNumber": "9876543210"
    }
]
```

**Contact Not Found - 404 Not Found**

```json
{
    "error": "Contact Not Found",
    "message": "Contact not found with ID: 99"
}
```

## Maven Dependencies

The project uses Spring Boot Web for REST API development and Spring Boot Test for automated testing.

- `spring-boot-starter-web` - REST controller support and embedded Tomcat.
- `spring-boot-starter-test` - Testing support.
- `junit-jupiter` - Unit testing with JUnit 5.
- `mockito-junit-jupiter` - Mocking support.
- `mysql-connector-j` - MySQL JDBC driver, available for a future database stage.

Dependencies and versions are managed in `pom.xml`.

## How to Run the Project

### Prerequisites

- Java JDK 21 or later.
- IntelliJ IDEA.
- Apache Maven.
- Postman for API testing.

### Execution Steps

**1. Clone the repository**

```bash
git clone https://github.com/Dheeraj-999/Address_Book.git
```

**2. Open the project**

Open the cloned project in IntelliJ IDEA.

**3. Load Maven dependencies**

Allow IntelliJ IDEA to download and configure the required Maven dependencies, or run:

```bash
mvn clean install
```

**4. Run the application**

Execute the `main()` method in:

```text
com.addressbook.AddressBookApplication
```

Or run:

```bash
mvn spring-boot:run
```

**5. Test the REST APIs**

Open Postman and send GET, POST, PUT, and DELETE requests using the endpoints above.

The application runs on:

```text
http://localhost:8080
```

## Run Tests

To execute all automated tests:

```bash
mvn clean test
```

The project uses JUnit 5 and Mockito.

**Testing coverage includes:**

- Spring application context loading.
- Controller endpoint behaviour.
- Service-layer business logic.
- Contact creation and retrieval.
- Contact search by ID.
- Contact update and deletion.
- Handling invalid contact IDs.
- Custom exception handling.
- API response mapping.

## Architecture and Design

| Layer / Package | Responsibility |
|---|---|
| `controller` | Handles incoming HTTP requests and returns API responses |
| `service` | Contains business logic and contact-management operations |
| `model` | Represents the internal contact data structure |
| `dto` | Transfers contact data between API clients and the application |
| `mapper` | Converts model objects into DTOs and DTOs into model objects |
| `exception` | Handles application-specific exceptions and error responses |

This separation keeps each component focused and makes the application easier to maintain, test, and extend.

## Learning Outcomes

- Developing RESTful APIs using Spring Boot.
- Understanding HTTP methods and status codes.
- Creating REST controllers with Spring annotations.
- Handling JSON requests and responses.
- Using `ResponseEntity` for HTTP response management.
- Implementing model and DTO classes.
- Mapping between DTO and model objects.
- Applying layered architecture.
- Implementing service interfaces and service implementations.
- Using constructor-based dependency injection.
- Performing CRUD operations with Java Collections.
- Managing application data with `ArrayList`.
- Generating unique identifiers for records.
- Implementing custom exceptions.
- Handling exceptions globally with `@RestControllerAdvice`.
- Logging application events with SLF4J.
- Writing unit tests with JUnit 5 and Mockito.
- Managing dependencies and builds with Maven.
- Testing REST APIs with Postman.

## Future Enhancements

- Integrate MySQL for permanent contact storage.
- Implement Spring Data JPA and repository-layer operations.
- Add request validation using Jakarta Bean Validation.
- Introduce pagination and sorting for contact retrieval.
- Implement search by contact name and phone number.
- Add authentication and authorization using Spring Security.
- Introduce API documentation using Swagger/OpenAPI.
- Develop a frontend interface for managing contacts.

## Author

**Dheeraj Buchha**

GitHub: [Dheeraj-999](https://github.com/Dheeraj-999)

Repository: Address_Book

This project was developed as a Spring Boot learning project covering Section 1 UC1-UC2 and Section 2 UC1-UC3.