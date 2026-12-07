create database smart_expense_tracker;

use smart_expense_tracker;

-- create table for categories
create table categories(
    category_id int primary key AUTO_INCREMENT,
    category_name varchar(50) not null UNIQUE
);

-- create table for expenses
CREATE TABLE expenses (
    expense_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    category_id INT NOT NULL,
    expense_date DATE NOT NULL,
    description VARCHAR(255),

    CONSTRAINT fk_expense_category
    FOREIGN KEY (category_id)
    REFERENCES categories(category_id),

    CONSTRAINT chk_expense_amount
    CHECK (amount > 0)
);

-- create table for budgets
CREATE TABLE budgets (
    budget_id INT PRIMARY KEY AUTO_INCREMENT,
    category_id INT NOT NULL,
    monthly_limit DECIMAL(10,2) NOT NULL,
    budget_month DATE NOT NULL,

    CONSTRAINT fk_budget_category
    FOREIGN KEY (category_id)
    REFERENCES categories(category_id),

    CONSTRAINT chk_budget_amount
    CHECK (monthly_limit > 0),

    CONSTRAINT uq_category_month
    UNIQUE (category_id, budget_month)
);

-- inserting some default categories
INSERT INTO categories (category_name)
VALUES
('Food'),
('Travel'),
('Shopping'),
('Education'),
('Entertainment'),
('Bills'),
('Healthcare'),
('Others');

show TABLEs;
select * from categories;