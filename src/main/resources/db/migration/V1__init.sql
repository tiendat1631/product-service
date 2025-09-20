CREATE TABLE products (
    id            BIGINT PRIMARY KEY AUTO_INCREMENT,
    name          VARCHAR(255) NOT NULL,
    sku           VARCHAR(64)  NOT NULL,
    price         DECIMAL(12,2) NOT NULL,
    created_at    TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP     NULL DEFAULT NULL,
    CONSTRAINT uk_products_sku UNIQUE (sku)
);