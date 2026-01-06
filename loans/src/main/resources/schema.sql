CREATE TABLE IF NOT EXISTS loans (
    loan_id int NOT NULL AUTO_INCREMENT,
    mobile_no varchar(20) NOT NULL,
    loan_no varchar(50) NOT NULL,
    loan_type varchar(30) NOT NULL,
    total_loan int NOT NULL,
    amount_paid int NOT NULL,
    outstanding_amount int NOT NULL,
    created_at timestamp,
    created_by varchar(30),
    updated_at timestamp,
    updated_by varchar(30),
    PRIMARY KEY (loan_id)
);