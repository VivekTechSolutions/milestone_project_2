-- ================= PRODUCT TABLE =================
CREATE TABLE products (
    product_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name        VARCHAR(100) NOT NULL,
    price       DECIMAL(10,2) NOT NULL
);

-- ================= STOCK TABLE =================
CREATE TABLE stock (
    stock_id   BIGINT PRIMARY KEY AUTO_INCREMENT,
    product_id BIGINT NOT NULL,
    quantity   INT NOT NULL,
    CONSTRAINT fk_stock_product
        FOREIGN KEY (product_id)
        REFERENCES products(product_id)
);

-- ================= ORDERS TABLE =================
CREATE TABLE orders (
    order_id   BIGINT PRIMARY KEY AUTO_INCREMENT,
    product_id BIGINT NOT NULL,
    quantity   INT NOT NULL,
    order_date TIMESTAMP NOT NULL,
    CONSTRAINT fk_order_product
        FOREIGN KEY (product_id)
        REFERENCES products(product_id)
);

-- ================= INDEX =================
CREATE INDEX idx_product_id ON orders(product_id);
