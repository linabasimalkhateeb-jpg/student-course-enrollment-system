CREATE DATABASE university;

USE university;

CREATE TABLE enrollment (
    student_id INT,
    course_id INT,
    enrollment_date DATE,
    PRIMARY KEY(student_id, course_id)
);
