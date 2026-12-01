
-- CREATE DATABASE
CREATE DATABASE EmployeeManagements;

USE EmployeeManagements;


-- 1. DEPARTMENT TABLE
CREATE TABLE department (
    dep_id INT PRIMARY KEY,
    dep_name VARCHAR(20)
);

INSERT INTO department
VALUES
(1, "AIDS"),
(2, "IT"),
(3, "AIDS");

SELECT * FROM department;


-- 2. EMPLOYEE TABLE
CREATE TABLE employee (
    emp_id INT PRIMARY KEY,
    dep_id INT,
    emp_name VARCHAR(50),
    salary INT,
    manager_id INT,

    FOREIGN KEY (dep_id)
    REFERENCES department(dep_id),

    FOREIGN KEY (manager_id)
    REFERENCES employee(emp_id)
);

INSERT INTO employee
VALUES
(1003, 3, "rathi", 27000, NULL),
(1001, 1, "sri", 20000, 1003),
(1002, 2, "lathi", 25000, 1003);

SELECT * FROM employee;


-- 3. PROJECT TABLE
CREATE TABLE project (
    pro_id INT PRIMARY KEY,
    pro_name VARCHAR(20)
);

INSERT INTO project
VALUES
(101, "power"),
(102, "cloud"),
(103, "string");

SELECT * FROM project;


-- 4. EMP_PROJECT TABLE
CREATE TABLE emp_project (
    emp_id INT,
    pro_id INT,

    PRIMARY KEY (emp_id, pro_id),

    FOREIGN KEY (emp_id)
    REFERENCES employee(emp_id),

    FOREIGN KEY (pro_id)
    REFERENCES project(pro_id)
);

INSERT INTO emp_project
VALUES
(1001, 101),
(1002, 102),
(1003, 103);

SELECT * FROM emp_project;

INSERT INTO department
VALUES (4, 'HR');

INSERT INTO employee
VALUES (1004, 4, 'kumar', 18000, 1003);

INSERT INTO project
VALUES (104, 'testing');

-- INNER JOIN
SELECT
    e.emp_id,
    e.emp_name,
    d.dep_name
FROM employee e
INNER JOIN department d
ON e.dep_id = d.dep_id;

-- LEFT JOIN

SELECT
    d.dep_id,
    d.dep_name,
    e.emp_name
FROM department d
LEFT JOIN employee e
ON d.dep_id = e.dep_id;

-- RIGHT JOIN

SELECT
    e.emp_name,
    d.dep_name
FROM employee e
RIGHT JOIN department d
ON e.dep_id = d.dep_id;

-- FULL OUTER

SELECT
    e.emp_name,
    d.dep_name
FROM employee e
LEFT JOIN department d
ON e.dep_id = d.dep_id

UNION

SELECT
    e.emp_name,
    d.dep_name
FROM employee e
RIGHT JOIN department d
ON e.dep_id = d.dep_id;

-- MULTITABLE JOIN (THREE TABLE)

SELECT
    e.emp_name,
    d.dep_name,
    e.salary
FROM employee e
INNER JOIN department d
ON e.dep_id = d.dep_id;

SELECT
    e.emp_name,
    ep.pro_id,
    p.pro_name
FROM employee e
INNER JOIN emp_project ep
ON e.emp_id = ep.emp_id
INNER JOIN project p
ON ep.pro_id = p.pro_id;

-- MULTITABLE JOIN(FOUR TABLE)

SELECT
    e.emp_id,
    e.emp_name,
    d.dep_name,
    e.salary,
    p.pro_name
FROM employee e
INNER JOIN department d
ON e.dep_id = d.dep_id

INNER JOIN emp_project ep
ON e.emp_id = ep.emp_id

INNER JOIN project p
ON ep.pro_id = p.pro_id;

-- MULTITABLE LEFT JOIN

SELECT
    e.emp_id,
    e.emp_name,
    d.dep_name,
    p.pro_name
FROM employee e
LEFT JOIN department d
ON e.dep_id = d.dep_id

LEFT JOIN emp_project ep
ON e.emp_id = ep.emp_id

LEFT JOIN project p
ON ep.pro_id = p.pro_id;

-- MULTITABLE RIGHT JOIN

SELECT
    p.pro_id,
    p.pro_name,
    e.emp_name
FROM employee e
RIGHT JOIN emp_project ep
ON e.emp_id = ep.emp_id

RIGHT JOIN project p
ON ep.pro_id = p.pro_id;

-- MULTITABLE FULL OUTER JOIN

SELECT
    e.emp_name,
    p.pro_name
FROM employee e
LEFT JOIN emp_project ep
ON e.emp_id = ep.emp_id
LEFT JOIN project p
ON ep.pro_id = p.pro_id

UNION

SELECT
    e.emp_name,
    p.pro_name
FROM employee e
RIGHT JOIN emp_project ep
ON e.emp_id = ep.emp_id
RIGHT JOIN project p
ON ep.pro_id = p.pro_id;
