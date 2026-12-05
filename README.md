# Address Book Application - Section 1 UC1

## Overview

This branch contains the initial Spring Boot setup for the Address Book application.

## Implemented In This Use Case

- Created a Maven-based Spring Boot project.
- Added the Spring Boot starter dependencies in `pom.xml`.
- Created the application entry point with `@SpringBootApplication`.
- Configured the embedded Tomcat server and application properties.
- Established the base package structure that later use cases build on.
- Added a Spring context loading test.

## Main Class

`src/main/java/com/addressbook/AddressBookApplication.java`

## Test

`src/test/java/com/addressbook/AddressBookApplicationTest.java`

The test verifies that the Spring application context starts without configuration errors.

## How to Run

```bash
mvn spring-boot:run
```

The application starts on:

```text
http://localhost:8080
```

## Author

**Dheeraj Buchha**

GitHub: [Dheeraj-999](https://github.com/Dheeraj-999)