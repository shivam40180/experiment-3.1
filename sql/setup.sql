-- Create Employee DB and table
CREATE DATABASE IF NOT EXISTS company;
USE company;
CREATE TABLE IF NOT EXISTS Employee (
  EmpID INT PRIMARY KEY,
  Name VARCHAR(50),
  Salary DOUBLE
);
INSERT IGNORE INTO Employee (EmpID, Name, Salary) VALUES (101, 'John', 50000), (102, 'Alice', 60000), (103, 'Bob', 55000);

-- Create Attendance DB and table
CREATE DATABASE IF NOT EXISTS college;
USE college;
CREATE TABLE IF NOT EXISTS Attendance (
  StudentID INT,
  Date DATE,
  Status VARCHAR(10)
);
