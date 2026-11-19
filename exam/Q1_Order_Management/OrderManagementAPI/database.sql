CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

CREATE TABLE IF NOT EXISTS Orders (
    order_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    product_name VARCHAR(100),
    quantity INT,
    unit_price DOUBLE,
    status VARCHAR(30)
);

-- Optional sample data (run only if these IDs do not already exist)
INSERT INTO Orders VALUES
(101, 'Aman', 'Keyboard', 3, 750.00, 'Pending'),
(102, 'Riya', 'Mouse', 5, 450.00, 'Shipped'),
(103, 'Karan', 'Monitor', 1, 6500.00, 'Cancelled');
