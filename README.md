# Address Book Application - Section 2 UC3

## Overview

This branch completes the Address Book API by storing contacts in memory and handling missing contacts with proper HTTP responses.

## Implemented In This Use Case

- Stored contacts in an `ArrayList` inside the service implementation.
- Added automatic ID generation for new contacts.
- Implemented create, read, update, and delete operations against the in-memory list.
- Added `ContactNotFoundException` for missing contacts.
- Added `GlobalExceptionHandler` with `@RestControllerAdvice` to return HTTP 404 responses.
- Added unit tests for every class in the application.

Contact data is temporary and is cleared when the application restarts.

## API Behaviour

| Operation | Method | Endpoint | Status |
|---|---|---|---|
| Get all contacts | GET | `/addressbook/` | 200 OK |
| Get contact by ID | GET | `/addressbook/get/{id}` | 200 OK |
| Create contact | POST | `/addressbook/create` | 201 Created |
| Update contact | PUT | `/addressbook/update/{id}` | 200 OK |
| Delete contact | DELETE | `/addressbook/delete/{id}` | 200 OK |
| Missing contact | GET/PUT/DELETE | Any ID endpoint | 404 Not Found |

## Tests

- `src/test/java/com/addressbook/AddressBookApplicationTest.java`
- `src/test/java/com/addressbook/controller/AddressBookControllerTest.java`
- `src/test/java/com/addressbook/dto/AddressBookDTOTest.java`
- `src/test/java/com/addressbook/exception/ContactNotFoundExceptionTest.java`
- `src/test/java/com/addressbook/exception/GlobalExceptionHandlerTest.java`
- `src/test/java/com/addressbook/mapper/AddressBookMapperTest.java`
- `src/test/java/com/addressbook/model/AddressBookTest.java`
- `src/test/java/com/addressbook/service/AddressBookServiceTest.java`
- `src/test/java/com/addressbook/service/AddressBookServiceImplTest.java`

## How to Run

```bash
mvn spring-boot:run
```

## Author

**Dheeraj Buchha**

GitHub: [Dheeraj-999](https://github.com/Dheeraj-999)