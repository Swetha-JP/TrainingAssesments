CREATE DATABASE company;
USE company;

CREATE TABLE dept (
    did INT PRIMARY KEY,
    dname VARCHAR(50)
);

INSERT INTO dept VALUES
(101, 'IT'),
(102, 'AI & DS'),
(103, 'Finance'),
(105, 'HR'),
(104, 'Testing');



CREATE TABLE employee (
    eid INT PRIMARY KEY,
    ename VARCHAR(50),
    salary DECIMAL(10,2),
    did INT,
    FOREIGN KEY (did) REFERENCES dept(did)
);

INSERT INTO employee VALUES
(1, 'swa', 600000, 101),
(2, 'lathi', 600000, 102),
(3, 'pooja', 80000, 103),
(4, 'arun', 50000, 104);


CREATE TABLE project (
    projectid INT PRIMARY KEY,
    projectname VARCHAR(50)
);

INSERT INTO project VALUES
(1, 'Spring'),
(2, 'Cloud'),
(3, 'DBMS'),
(4, 'React');


CREATE TABLE emproject (
    empid INT,
    projectid INT,
    FOREIGN KEY (empid) REFERENCES employee(eid),
    FOREIGN KEY (projectid) REFERENCES project(projectid)
);

INSERT INTO emproject VALUES
(1, 1),
(2, 3),
(3, 3);


SELECT *
FROM employee
INNER JOIN dept
ON employee.did = dept.did;

SELECT *
FROM employee
LEFT JOIN dept
ON employee.did = dept.did;

SELECT *
FROM employee
RIGHT JOIN dept
ON employee.did = dept.did;

SELECT *
FROM employee
LEFT JOIN dept
ON employee.did = dept.did

UNION

SELECT *
FROM employee
RIGHT JOIN dept
ON employee.did = dept.did;



SELECT
    employee.ename,
    dept.dname,
    project.projectname

FROM employee

INNER JOIN dept
ON employee.did = dept.did

INNER JOIN emproject
ON employee.eid = emproject.empid

INNER JOIN project
ON emproject.projectid = project.projectid;









