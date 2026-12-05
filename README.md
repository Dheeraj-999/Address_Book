# Address Book Application - Section 2 UC2

## Overview

This branch introduces a service layer so that the controller delegates business logic instead of handling it directly.

## Implemented In This Use Case

- Created the `AddressBookService` interface with the five CRUD operations.
- Implemented the interface in `AddressBookServiceImpl`.
- Used constructor-based dependency injection in the controller.
- Kept the controller focused on HTTP request and response handling.
- Added SLF4J logging in the service layer.
- Added unit tests for the controller and the service.

## Service Operations

| Method | Description |
|---|---|
| `getAllContacts()` | Retrieve all contacts |
| `getContactById(int id)` | Retrieve a contact by ID |
| `createContact(AddressBookDTO dto)` | Create a contact |
| `updateContact(int id, AddressBookDTO dto)` | Update a contact |
| `deleteContact(int id)` | Delete a contact |

## Tests

- `src/test/java/com/addressbook/AddressBookApplicationTest.java`
- `src/test/java/com/addressbook/controller/AddressBookControllerTest.java`
- `src/test/java/com/addressbook/dto/AddressBookDTOTest.java`
- `src/test/java/com/addressbook/model/AddressBookTest.java`
- `src/test/java/com/addressbook/mapper/AddressBookMapperTest.java`
- `src/test/java/com/addressbook/service/AddressBookServiceTest.java`
- `src/test/java/com/addressbook/service/AddressBookServiceImplTest.java`

## How to Run

```bash
mvn spring-boot:run
```

## Author

**Dheeraj Buchha**

GitHub: [Dheeraj-999](https://github.com/Dheeraj-999)