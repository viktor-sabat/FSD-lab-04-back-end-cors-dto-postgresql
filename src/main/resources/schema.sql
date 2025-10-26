DROP TABLE IF EXISTS app_user;
DROP TABLE IF EXISTS course_lecturer;
DROP TABLE IF EXISTS lecturer;
DROP TABLE IF EXISTS course;


CREATE TABLE app_user (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    birth_date DATE,
    role VARCHAR(255) NOT NULL
);

CREATE TABLE lecturer (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    expertise VARCHAR(255)
);

CREATE TABLE course (
    id SERIAL PRIMARY KEY,
    name VARCHAR(25) NOT NULL CHECK (char_length(name) BETWEEN 5 AND 25),
    credits INT NOT NULL CHECK (credits BETWEEN 1 AND 18)
);

CREATE TABLE course_lecturer (
    course_id INT REFERENCES course(id) ON DELETE CASCADE,
    lecturer_id INT REFERENCES lecturer(id) ON DELETE CASCADE,
    PRIMARY KEY (course_id, lecturer_id)
);
