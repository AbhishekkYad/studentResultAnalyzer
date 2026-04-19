USE student_db;

DROP TABLE IF EXISTS results;

CREATE TABLE results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    sem1_percentage DOUBLE,
    sem2_percentage DOUBLE,
    sem1_grade CHAR(1),
    sem2_grade CHAR(1)
);

