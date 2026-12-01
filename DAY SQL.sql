CREATE DATABASE join_practice;
USE join_practice;

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    name VARCHAR(50),
    department_id INT
);

CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50)
);

INSERT INTO students VALUES
(1, 'Kishore', 101),
(2, 'Arun', 102),
(3, 'Ravi', 103),
(4, 'Vijay', NULL),
(5, 'Sam', 105);

INSERT INTO departments VALUES
(101, 'CSE'),
(102, 'AIDS'),
(103, 'ECE'),
(104, 'IT');

SELECT * FROM students;
SELECT * FROM departments;

-- 1.inner joins
SELECT
    students.name,
    departments.department_name
FROM students
INNER JOIN departments
ON students.department_id = departments.department_id;

-- 2.left joins
SELECT
    students.name,
    departments.department_name
FROM students
LEFT JOIN departments
ON students.department_id = departments.department_id;

-- 3.right joins
SELECT
    students.name,
    departments.department_name
FROM students
RIGHT JOIN departments
ON students.department_id = departments.department_id;

-- 4.full outer joins
SELECT
    students.name,
    departments.department_name
FROM students
LEFT JOIN departments
ON students.department_id = departments.department_id

UNION

SELECT
    students.name,
    departments.department_name
FROM students
RIGHT JOIN departments
ON students.department_id = departments.department_id;

-- 5.cross  joins
SELECT
    students.name,
    departments.department_name
FROM students
CROSS JOIN departments;