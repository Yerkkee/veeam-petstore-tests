# veeam-petstore-tests ![CI](https://github.com/Yerkkee/veeam-petstore-tests/actions/workflows/ci.yml/badge.svg)

Test automation project for the Store section of [Petstore API](https://petstore.swagger.io).
Covers inventory and order endpoints using Java and RestAssured.

## Stack

- Java 17
- RestAssured
- TestNG
- Jackson
- Lombok
- Maven

## How to run

Make sure you have Java 17 and Maven installed.

```
mvn test
```

To run against a different environment:

```
mvn test -Denv=qa
```

By default it uses `dev` environment. Config files are in `src/test/resources`.

## Project structure

The main code is in `src/main/java/com/yerke/petstore`:

- `endpoints/StoreEndpoints.java` - all store API calls in one place
- `models/Order.java` - order object, uses Builder pattern
- `models/ApiErrorResponse.java` - for error responses like 404
- `utils/EnvConfig.java` - reads config based on environment

Tests are in `src/test/java/com/yerke/petstore`:

- `StoreInventoryTest.java` - tests for GET /store/inventory
- `StoreOrderTest.java` - tests for creating, getting and deleting orders
- `StoreOrderNegativeTest.java` - negative cases, invalid IDs, error messages

## What is tested

**Inventory**
- returns 200
- response is not empty
- all counts are non-negative

**Orders**
- place order and check response fields
- get order by id
- delete order

**Negative cases**
- get order with invalid id
- get non-existent order
- get order after it was deleted
