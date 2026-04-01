INSERT INTO students (first_name, last_name, email, birth_date, enrollment_date) VALUES
    ('Иван',    'Иванов',  'ivan.ivanov@example.com',    '2000-05-15', '2022-09-01'),
    ('Мария',   'Петрова', 'maria.petrova@example.com',  '2001-03-20', '2023-09-01'),
    ('Алексей', 'Сидоров', 'alexey.sidorov@example.com', '1999-11-10', '2022-09-01'),
    ('Игорь',   'Новиков', 'igor.novikov@example.com',   '2000-08-12', '2023-09-01'),
    ('Елена',   'Козлова', 'elena.kozlova@example.com',  '2001-01-05', '2024-09-01'),
    ('Дмитрий', 'Белов',   'dmitry.belov@example.com',   '2002-04-20', '2024-09-01')
ON CONFLICT (email) DO NOTHING;

INSERT INTO courses (course_name, description, credits)
SELECT * FROM (VALUES
    ('Базы данных',     'Изучение основ работы с базами данных', 4),
    ('Программирование','Основы программирования на Python',     5),
    ('Математика',      'Высшая математика',                     6)
) AS v(course_name, description, credits)
WHERE NOT EXISTS (SELECT 1 FROM courses c WHERE c.course_name = v.course_name);

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 4.5 FROM students s, courses c
WHERE s.email = 'ivan.ivanov@example.com' AND c.course_name = 'Базы данных'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 5.0 FROM students s, courses c
WHERE s.email = 'ivan.ivanov@example.com' AND c.course_name = 'Программирование'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 4.0 FROM students s, courses c
WHERE s.email = 'maria.petrova@example.com' AND c.course_name = 'Базы данных'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 4.5 FROM students s, courses c
WHERE s.email = 'maria.petrova@example.com' AND c.course_name = 'Математика'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 5.0 FROM students s, courses c
WHERE s.email = 'alexey.sidorov@example.com' AND c.course_name = 'Программирование'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 3.5 FROM students s, courses c
WHERE s.email = 'alexey.sidorov@example.com' AND c.course_name = 'Математика'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 4.0 FROM students s, courses c
WHERE s.email = 'igor.novikov@example.com' AND c.course_name = 'Базы данных'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 4.5 FROM students s, courses c
WHERE s.email = 'igor.novikov@example.com' AND c.course_name = 'Программирование'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 5.0 FROM students s, courses c
WHERE s.email = 'elena.kozlova@example.com' AND c.course_name = 'Базы данных'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO student_courses (student_id, course_id, grade)
SELECT s.id, c.id, 4.5 FROM students s, courses c
WHERE s.email = 'elena.kozlova@example.com' AND c.course_name = 'Математика'
ON CONFLICT (student_id, course_id) DO NOTHING;

INSERT INTO teachers (first_name, last_name, email, department) VALUES
    ('Петр', 'Смирнов', 'petr.smirnov@university.edu',  'Информатика'),
    ('Анна', 'Козлова', 'anna.kozlova@university.edu',  'Математика')
ON CONFLICT (email) DO NOTHING;

UPDATE courses SET teacher_id = (SELECT id FROM teachers WHERE email = 'petr.smirnov@university.edu')
WHERE course_name IN ('Базы данных', 'Программирование');

UPDATE courses SET teacher_id = (SELECT id FROM teachers WHERE email = 'anna.kozlova@university.edu')
WHERE course_name = 'Математика';
