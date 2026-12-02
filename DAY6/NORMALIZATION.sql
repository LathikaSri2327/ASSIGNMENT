CREATE DATABASE emp;
use  emp;

CREATE TABLE Manager (
    Manager_ID VARCHAR(10) PRIMARY KEY,
    Manager_Name VARCHAR(50)
);

CREATE TABLE Department (
    Dept_ID VARCHAR(10) PRIMARY KEY,
    Dept_Name VARCHAR(50),
    Manager_ID VARCHAR(10),
    FOREIGN KEY (Manager_ID)
    REFERENCES Manager(Manager_ID)
);

CREATE TABLE Employee (
    Emp_ID INT PRIMARY KEY,
    Emp_Name VARCHAR(50),
    Dept_ID VARCHAR(10),
    FOREIGN KEY (Dept_ID)
    REFERENCES Department(Dept_ID)
);

INSERT INTO Manager VALUES
('M01', 'Kumar'),
('M02', 'Raj'),
('M03', 'Bala');

INSERT INTO Department VALUES
('D01', 'IT', 'M01'),
('D02', 'HR', 'M02'),
('D03', 'Finance', 'M03');

INSERT INTO Employee VALUES
(101, 'Arun', 'D01'),
(102, 'Ravi', 'D01'),
(103, 'Priya', 'D02'),
(104, 'Ram', 'D02'),
(105, 'Kavi', 'D03');

SELECT * FROM Manager;

SELECT * FROM Department;

SELECT * FROM Employee;

-- 3NF

SELECT
    E.Emp_ID,
    E.Emp_Name,
    D.Dept_Name,
    M.Manager_Name
FROM Employee E
JOIN Department D
    ON E.Dept_ID = D.Dept_ID
JOIN Manager M
    ON D.Manager_ID = M.Manager_ID;

-- BCNF

CREATE TABLE Supervisor_Project (
    Supervisor VARCHAR(50) PRIMARY KEY,
    Project_ID VARCHAR(10)
);

CREATE TABLE Employee_Supervisor (
    Emp_ID INT,
    Supervisor VARCHAR(50),
    PRIMARY KEY (Emp_ID, Supervisor),
    FOREIGN KEY (Supervisor)
    REFERENCES Supervisor_Project(Supervisor),
    FOREIGN KEY (Emp_ID)
    REFERENCES Employee(Emp_ID)
);

INSERT INTO Supervisor_Project VALUES
('Kumar', 'P01'),
('Raj', 'P02'),
('Bala', 'P03');

INSERT INTO Employee_Supervisor VALUES
(101, 'Kumar'),
(102, 'Kumar'),
(103, 'Raj'),
(104, 'Raj'),
(101, 'Bala');

