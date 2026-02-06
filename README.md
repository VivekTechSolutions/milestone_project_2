📦 Milestone 2 – Inventory & Order Management System
=====================================================

📌 Project Overview
--------------------

This project implements a normalized inventory and order management system using Spring Boot, JPA, and MySQL.

Milestone-2 focuses on:

Stock table separation

Proper joins between Orders and Products

Indexing for performance

Correct query behavior

Data normalization validation

✅ Deliverables Summary
-----------------------
✔ Stock Table

Stock is maintained in a separate table

Each product has exactly one stock record

Prevents redundant data storage

Allows inventory control before order placement

✔ Join: Orders + Products

Orders reference products using product_id

Enables fetching complete order + product details

Supports reporting and analytics use cases

✔ Index on productId

Index applied on product_id in orders and stock tables

Improves lookup and join performance

Essential for large-scale datasets

🧠 Normalization Evaluation
-------------------------

Applied Normal Forms
--------------------

1️⃣ First Normal Form (1NF)

All fields contain atomic values

No repeating groups

2️⃣ Second Normal Form (2NF)

No partial dependency

Stock details separated from Product

3️⃣ Third Normal Form (3NF)

No transitive dependency

Product data not duplicated in Orders or Stock

✅ Result: Fully normalized schema with clean relationships.

🔍 Query Correctness Evaluation
---------------------------------

Order Retrieval

Orders are fetched using a join with Products

Ensures no redundant product data storage

Maintains referential integrity

Stock Validation Logic

Orders are allowed only if sufficient stock exists

Stock quantity is reduced after successful order placement

Prevents negative inventory

🌐 API Endpoints & JSON Examples
---------------------------------


🟢 Create Product

POST /api/products

{
  "name": "Laptop",
  "price": 65000
}


Response

{
  "productId": 1,
  "name": "Laptop",
  "price": 65000.00
}

🟢 Add / Update Stock

POST /api/stock

{
  "productId": 1,
  "quantity": 10
}


Response

{
  "stockId": 1,
  "quantity": 10,
  "product": {
    "productId": 1,
    "name": "Laptop",
    "price": 65000.00
  }
}

🟢 Place Order

POST /api/orders

{
  "productId": 1,
  "quantity": 2
}


Response

{
  "orderId": 1,
  "quantity": 2,
  "orderDate": "2026-02-06T08:55:04.7263903",
  "product": {
    "productId": 1,
    "name": "Laptop",
    "price": 65000.00
  }
}

🔴 Order Failure (Insufficient Stock)
---------------------------------------
{
  "error": "Insufficient stock available",
  "status": 400,
  "timestamp": "2026-02-06T09:02:11.321"
}

🟢 Get All Orders

GET /api/orders

[
  {
    "orderId": 1,
    "quantity": 2,
    "orderDate": "2026-02-06T08:55:04.7263903",
    "product": {
      "productId": 1,
      "name": "Laptop",
      "price": 65000.00
    }
  }
]

🟢 Get All Stock

GET /api/stock

[
  {
    "stockId": 1,
    "quantity": 8,
    "product": {
      "productId": 1,
      "name": "Laptop",
      "price": 65000.00
    }
  }
]
