CREATE DATABASE stock_db;

USE stock_db;

CREATE TABLE stock_order (
                             id BIGINT PRIMARY KEY AUTO_INCREMENT,
                             stock_code VARCHAR(10),
                             quantity INT,
                             price DOUBLE,
                             order_type VARCHAR(20)
);

CREATE TABLE account_balance (
                                 username VARCHAR(255) PRIMARY KEY,
                                 cash_available DOUBLE
);

INSERT INTO account_balance(
    username,
    cash_available
)
VALUES
    ('admin', 1000000),

    ('trader01', 50000);