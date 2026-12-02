CREATE DATABASE CompanyNormalization;
USE CompanyNormalization;
CREATE TABLE EmployeeDetails (
    EmpID INT,
    EmpName VARCHAR(50),
    DeptID INT,
    DeptName VARCHAR(50),
    HOD VARCHAR(50),
    Salary DECIMAL(10,2)
);

INSERT INTO EmployeeDetails VALUES
(1, 'Swa', 101, 'IT', 'Arun', 600000),
(2, 'Lathi', 102, 'AI & DS', 'Kumar', 600000),
(3, 'Pooja', 103, 'Finance', 'Priya', 80000),
(4, 'Arun', 101, 'IT', 'Arun', 50000);

SELECT * FROM EmployeeDetails;


CREATE TABLE Employee_3NF (
    EmpID INT PRIMARY KEY,
    EmpName VARCHAR(50),
    DeptID INT,
    Salary DECIMAL(10,2)
);

CREATE TABLE Department (
    DeptID INT PRIMARY KEY,
    DeptName VARCHAR(50),
    HOD VARCHAR(50)
);

INSERT INTO Employee_3NF VALUES
(1, 'Swa', 101, 600000),
(2, 'Lathi', 102, 600000),
(3, 'Pooja', 103, 80000),
(4, 'Arun', 101, 50000);

INSERT INTO Department VALUES
(101, 'IT', 'Arun'),
(102, 'AI & DS', 'Kumar'),
(103, 'Finance', 'Priya');

SELECT * FROM Employee_3NF;
SELECT * FROM Department;


CREATE TABLE EmployeeProjectDetails (
    EmpID INT,
    ProjectName VARCHAR(50),
    Manager VARCHAR(50),
    PRIMARY KEY (EmpID, ProjectName)
);

INSERT INTO EmployeeProjectDetails VALUES
(1, 'Spring', 'Arun'),
(2, 'Cloud', 'Kumar'),
(3, 'Spring', 'Arun'),
(4, 'Cloud', 'Kumar');

SELECT * FROM EmployeeProjectDetails;

CREATE TABLE ProjectManager (
    ProjectName VARCHAR(50) PRIMARY KEY,
    Manager VARCHAR(50)
);

CREATE TABLE Employee_Project (
    EmpID INT,
    ProjectName VARCHAR(50),
    PRIMARY KEY (EmpID, ProjectName)
);

INSERT INTO ProjectManager VALUES
('Spring', 'Arun'),
('Cloud', 'Kumar');

INSERT INTO Employee_Project VALUES
(1, 'Spring'),
(2, 'Cloud'),
(3, 'Spring'),
(4, 'Cloud');

SELECT * FROM ProjectManager;
SELECT * FROM Employee_Project;







