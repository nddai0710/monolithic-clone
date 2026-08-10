CREATE TABLE IF NOT EXISTS tbl_users (
                                         id BIGSERIAL PRIMARY KEY,
                                         username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    phone_number VARCHAR(255),
    type VARCHAR(50),
    status VARCHAR(50),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS tbl_categories (
                                              id BIGSERIAL PRIMARY KEY,
                                              name VARCHAR(255) NOT NULL,
    description TEXT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS tbl_products (
                                            id BIGSERIAL PRIMARY KEY,
                                            name VARCHAR(255) NOT NULL,
    price NUMERIC(19, 2),
    quantity INT,
    description TEXT,
    status VARCHAR(50),
    category_id BIGINT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES tbl_categories (id)
    );

CREATE TABLE IF NOT EXISTS tbl_orders (
                                          id BIGSERIAL PRIMARY KEY,
                                          user_id BIGINT NOT NULL,
                                          total_amount NUMERIC(19, 2),
    shipping_address TEXT,
    status VARCHAR(50),
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_order_user FOREIGN KEY (user_id) REFERENCES tbl_users (id)
    );

CREATE TABLE IF NOT EXISTS tbl_order_details (
                                                 id BIGSERIAL PRIMARY KEY,
                                                 order_id BIGINT NOT NULL,
                                                 product_id BIGINT NOT NULL,
                                                 price NUMERIC(19, 2),
    quantity INT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    CONSTRAINT fk_detail_order FOREIGN KEY (order_id) REFERENCES tbl_orders (id),
    CONSTRAINT fk_detail_product FOREIGN KEY (product_id) REFERENCES tbl_products (id)
    );