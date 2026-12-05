# Address Book Application - Section 1 UC2

## Overview

This branch adds a REST controller that demonstrates the HTTP methods used by the Address Book API.

## Implemented In This Use Case

- Created `AddressBookController` with `@RestController`.
- Set the base path to `/addressbook`.
- Implemented GET, GET by ID, POST, PUT, and DELETE endpoints.
- Returned responses through `ResponseEntity`.
- Accepted request bodies with `@RequestBody`.
- Added SLF4J logging for every request.
- Added controller unit tests for all five operations.

At this stage the endpoints demonstrate request and response handling only. Contact storage is introduced in Section 2 UC3.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/addressbook/` | Retrieve all contacts |
| GET | `/addressbook/get/{id}` | Retrieve a contact by ID |
| POST | `/addressbook/create` | Create a contact |
| PUT | `/addressbook/update/{id}` | Update a contact |
| DELETE | `/addressbook/delete/{id}` | Delete a contact |

## Tests

- `src/test/java/com/addressbook/AddressBookApplicationTest.java`
- `src/test/java/com/addressbook/controller/AddressBookControllerTest.java`

## How to Run

```bash
mvn spring-boot:run
```

## Author

**Dheeraj Buchha**

GitHub: [Dheeraj-999](https://github.com/Dheeraj-999)