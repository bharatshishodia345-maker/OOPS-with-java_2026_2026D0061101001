# Library Management REST API

## Requirements
- JDK 17 or later
- Maven
- Visual Studio Code or IntelliJ IDEA
- Postman

## Run
1. Extract the ZIP file.
2. Open the `LibraryManagementAPI` folder (the folder containing `pom.xml`) in VS Code.
3. Open a terminal in that folder.
4. Run `mvn spring-boot:run`.
5. Wait for the Spring Boot application to start on port 8080.
6. Import `postman/LibraryManagementAPI.postman_collection.json` into Postman.

This practical uses in-memory storage (`ConcurrentHashMap`) because the question does not require a database. Books remain available while the application is running and are cleared when it is restarted.

## Endpoints
Base URL: `http://localhost:8080`

| Method | Endpoint | Purpose |
| GET | /api/books | Retrieve all books |
| GET | /api/books/{id} | Retrieve one book by ID |
| POST | /api/books | Add a new book |
| PUT | /api/books/{id} | Update book details |
| DELETE | /api/books/{id} | Delete a book |

## Example JSON for POST
{
  "id": 1,
  "title": "Java Programming",
  "author": "Herbert Schildt",
  "category": "Programming",
  "availableCopies": 5
}

## Example JSON for PUT
{
  "title": "Core Java",
  "author": "Cay Horstmann",
  "category": "Programming",
  "availableCopies": 8
}

## Expected HTTP responses
- POST success: 201 Created
- GET success: 200 OK
- PUT success: 200 OK
- DELETE success: 200 OK
- Unknown ID: 404 Not Found
- Duplicate ID: 409 Conflict
- Invalid request data: 400 Bad Request

## Screenshots to capture
1. VS Code project structure.
2. Book.java model code.
3. BookController.java controller code.
4. Spring Boot started in terminal.
5. Postman POST response (201).
6. Postman GET all books response.
7. Postman GET book by ID response.
8. Postman PUT update response.
9. Postman DELETE success response.
10. Postman DELETE for missing ID (404).
