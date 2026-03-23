CREATE DATABASE expense_tracker;
USE expense_tracker;

CREATE TABLE expenses(
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100),
    amount DOUBLE,
    category VARCHAR(50),
    expense_date DATE
);

