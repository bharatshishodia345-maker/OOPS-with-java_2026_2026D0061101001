# Order Management REST API (Q2)

## Requirements
- JDK 17 or later
- Maven
- XAMPP MySQL running on port 3306
- Database `ecommerce_db` and table `Orders` created using `database.sql`

## Run in VS Code
1. Extract this folder.
2. Open the `OrderManagementAPI` folder in VS Code.
3. Check `src/main/resources/application.properties`. XAMPP default root password is often blank; if yours has a password, enter it there.
4. Open terminal in the folder containing `pom.xml`.
5. Run: `mvn spring-boot:run`
6. Wait until the console says the application has started on port 8080.
7. Import `postman/OrderManagementAPI.postman_collection.json` into Postman.

## API endpoints
- GET `http://localhost:8080/api/orders` — all orders
- GET `http://localhost:8080/api/orders/101` — order by ID
- POST `http://localhost:8080/api/orders` — create order
- PUT `http://localhost:8080/api/orders/101` — update order
- GET `http://localhost:8080/api/orders/filter/Pending` — Pending orders with quantity > 2, price descending
- GET `http://localhost:8080/api/orders/summary/total` — total order value
- DELETE `http://localhost:8080/api/orders/103` — deletes only if status is Cancelled

## Example POST/PUT JSON
{
  "orderId": 104,
  "customerName": "Neha",
  "productName": "Headphones",
  "quantity": 4,
  "unitPrice": 1200.0,
  "status": "Pending"
}

For PUT, `orderId` in JSON is ignored; URL ID is used.

## Screenshots for report
1. VS Code project Explorer showing model, controller, repository and resources.
2. Application console showing Spring Boot started on port 8080.
3. Postman GET all orders response.
4. Postman POST create order response (201 Created).
5. Postman PUT update order response.
6. Postman filter endpoint response.
7. Postman total summary response.
8. Postman DELETE cancelled order response.
9. Postman DELETE non-cancelled order showing blocked response (400 Bad Request).

Use actual screenshots from your own running project; do not use sample/fabricated output.
