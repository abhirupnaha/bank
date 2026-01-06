CREATE TABLE IF NOT EXISTS customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(35) NOT NULL,
    email VARCHAR(100) NOT NULL,
    mobile_no VARCHAR(20) NOT NULL UNIQUE,

    created_at timestamp,
    created_by VARCHAR(20),
    updated_at timestamp,
    updated_by VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS accounts (
    account_no INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    account_type VARCHAR(100) NOT NULL,
    branch_address VARCHAR(200) NOT NULL,
    
    created_at timestamp,
    created_by VARCHAR(20),
    updated_at timestamp,
    updated_by VARCHAR(20)
);