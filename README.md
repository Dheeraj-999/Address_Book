# Address Book Application - Section 2 UC1

## Overview

This branch introduces the model, DTO, and mapper classes that separate the internal contact representation from the data exchanged over the API.

## Implemented In This Use Case

- Created the `AddressBook` model with `id`, `firstName`, `lastName`, and `phoneNumber`.
- Created `AddressBookDTO` for API requests and responses.
- Created `AddressBookMapper` to convert between the model and the DTO.
- Updated the controller to work with DTOs and models.
- Added unit tests for the DTO, model, mapper, and controller.

## Classes Added

| Class | Responsibility |
|---|---|
| `model/AddressBook.java` | Internal contact representation |
| `dto/AddressBookDTO.java` | API data transfer object |
| `mapper/AddressBookMapper.java` | Model and DTO conversion |

## Tests

- `src/test/java/com/addressbook/AddressBookApplicationTest.java`
- `src/test/java/com/addressbook/controller/AddressBookControllerTest.java`
- `src/test/java/com/addressbook/dto/AddressBookDTOTest.java`
- `src/test/java/com/addressbook/model/AddressBookTest.java`
- `src/test/java/com/addressbook/mapper/AddressBookMapperTest.java`

## How to Run

```bash
mvn spring-boot:run
```

## Author

**Dheeraj Buchha**

GitHub: [Dheeraj-999](https://github.com/Dheeraj-999)