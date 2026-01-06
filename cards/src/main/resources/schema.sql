CREATE TABLE IF NOT EXISTS cards (
  card_id int NOT NULL AUTO_INCREMENT,
  mobile_no varchar(15) NOT NULL UNIQUE,
  card_no varchar(100) NOT NULL UNIQUE,
  card_type varchar(100) NOT NULL,
  total_limit int NOT NULL,
  amount_used int NOT NULL,
  available_amount int NOT NULL,
  created_at timestamp,
  created_by varchar(20),
  updated_at timestamp,
  updated_by varchar(20),
  PRIMARY KEY (`card_id`)
);