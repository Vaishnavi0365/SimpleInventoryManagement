CREATE DATABASE inventory_db;
USE inventory_db;

CREATE TABLE product (
  product_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50),
  category VARCHAR(50),
  quantity INT,
  price DOUBLE
);