# Database Normalization – Inventory System

## Objective
Ensure minimal redundancy and maintain data integrity using standard normalization rules.

## Normal Forms Applied

### First Normal Form (1NF)
- Atomic values only
- No repeating groups
- Example:
  - Product has single name, single price

### Second Normal Form (2NF)
- No partial dependency
- Non-key attributes depend on full primary key
- Example:
  - Stock quantity depends only on product_id

### Third Normal Form (3NF)
- No transitive dependency
- Product details separated from Orders
- Orders reference products using foreign keys

## Result
- Reduced redundancy
- Improved consistency
- Scalable and maintainable schema
