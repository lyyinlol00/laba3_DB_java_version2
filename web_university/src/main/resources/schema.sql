CREATE TABLE IF NOT EXISTS students (
    id              SERIAL PRIMARY KEY,
    first_name      VARCHAR(50)  NOT NULL,
    last_name       VARCHAR(50)  NOT NULL,
    email           VARCHAR(100) NOT NULL UNIQUE,
    birth_date      DATE,
    enrollment_date DATE DEFAULT CURRENT_DATE
);

CREATE TABLE IF NOT EXISTS courses (
    id          SERIAL PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    description TEXT,
    credits     INTEGER NOT NULL CHECK (credits > 0),
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS student_courses (
    id              SERIAL PRIMARY KEY,
    student_id      INTEGER NOT NULL REFERENCES students(id) ON DELETE CASCADE,
    course_id       INTEGER NOT NULL REFERENCES courses(id)  ON DELETE CASCADE,
    grade           NUMERIC(3,2) CHECK (grade >= 0 AND grade <= 5),
    enrollment_date DATE DEFAULT CURRENT_DATE,
    UNIQUE(student_id, course_id)
);

CREATE TABLE IF NOT EXISTS teachers (
    id         SERIAL PRIMARY KEY,
    first_name VARCHAR(50)  NOT NULL,
    last_name  VARCHAR(50)  NOT NULL,
    email      VARCHAR(100) UNIQUE,
    department VARCHAR(100)
);

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'courses' AND column_name = 'teacher_id'
    ) THEN
        ALTER TABLE courses ADD COLUMN teacher_id INTEGER REFERENCES teachers(id);
    END IF;
END $$;

DROP VIEW IF EXISTS student_statistics;
DROP VIEW IF EXISTS student_courses_view;

CREATE VIEW student_courses_view AS
SELECT
    s.id AS student_id,
    s.first_name || ' ' || s.last_name AS "Студент",
    c.course_name                       AS "Курс",
    sc.grade                            AS "Оценка",
    sc.enrollment_date                  AS "Дата записи"
FROM students s
INNER JOIN student_courses sc ON s.id = sc.student_id
INNER JOIN courses c          ON sc.course_id = c.id;

CREATE VIEW student_statistics AS
SELECT
    s.id,
    s.first_name || ' ' || s.last_name AS "Студент",
    COUNT(sc.course_id)                 AS "Количество курсов",
    AVG(sc.grade)                       AS "Средний балл",
    MAX(sc.grade)                       AS "Максимальный балл",
    MIN(sc.grade)                       AS "Минимальный балл"
FROM students s
LEFT JOIN student_courses sc ON s.id = sc.student_id
GROUP BY s.id, s.first_name, s.last_name;
