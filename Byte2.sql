-- Database 1: CompanyDB
CREATE DATABASE IF NOT EXISTS CompanyDB;
USE CompanyDB;
CREATE TABLE IF NOT EXISTS Employee (
    EmpID INT PRIMARY KEY,
    Name VARCHAR(50),
    Salary DOUBLE
);
INSERT INTO Employee VALUES (101,'Aman',50000), (102,'Ravi',55000), (103,'Sneha',60000);

-- Database 2: ShopDB
CREATE DATABASE IF NOT EXISTS ShopDB;
USE ShopDB;
CREATE TABLE IF NOT EXISTS Product (
    ProductID INT PRIMARY KEY,
    ProductName VARCHAR(50),
    Price DOUBLE,
    Quantity INT
);

-- Database 3: CollegeDB
CREATE DATABASE IF NOT EXISTS CollegeDB;
USE CollegeDB;
CREATE TABLE IF NOT EXISTS Student (
    StudentID INT PRIMARY KEY,
    Name VARCHAR(50),
    Department VARCHAR(50),
    Marks DOUBLE
);
