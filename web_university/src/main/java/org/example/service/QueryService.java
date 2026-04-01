package org.example.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class QueryService {

    private final JdbcTemplate jdbcTemplate;

    public QueryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // ЛР 2: Выборка и обработка данных

    /** SELECT * FROM students */
    public List<Map<String, Object>> lr2AllStudents() {
        return jdbcTemplate.queryForList("SELECT * FROM students");
    }

    /** Конкретные столбцы с алиасами */
    public List<Map<String, Object>> lr2ColumnsAndAliases() {
        return jdbcTemplate.queryForList(
            "SELECT first_name AS \"Имя\", last_name AS \"Фамилия\", " +
            "email AS \"Электронная почта\" FROM students"
        );
    }

    /** WHERE first_name = 'Иван' */
    public List<Map<String, Object>> lr2WhereByName() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students WHERE first_name = 'Иван'"
        );
    }

    /** WHERE enrollment_date > '2023-01-01' */
    public List<Map<String, Object>> lr2WhereEnrollmentDate() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students WHERE enrollment_date > '2023-01-01'"
        );
    }

    /** WHERE birth_date BETWEEN '2000-01-01' AND '2001-12-31' */
    public List<Map<String, Object>> lr2WhereBetween() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students WHERE birth_date BETWEEN '2000-01-01' AND '2001-12-31'"
        );
    }

    /** WHERE first_name IN ('Иван', 'Мария') */
    public List<Map<String, Object>> lr2WhereIn() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students WHERE first_name IN ('Иван', 'Мария')"
        );
    }

    /** WHERE first_name LIKE 'И%' */
    public List<Map<String, Object>> lr2WhereLike() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students WHERE first_name LIKE 'И%'"
        );
    }

    /** ORDER BY last_name */
    public List<Map<String, Object>> lr2OrderByLastName() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students ORDER BY last_name"
        );
    }

    /** ORDER BY enrollment_date DESC */
    public List<Map<String, Object>> lr2OrderByEnrollmentDesc() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students ORDER BY enrollment_date DESC"
        );
    }

    /** LIMIT 2 OFFSET 2 */
    public List<Map<String, Object>> lr2LimitOffset() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students ORDER BY last_name LIMIT 2 OFFSET 2"
        );
    }

    /** COUNT(*) — всего студентов */
    public List<Map<String, Object>> lr2CountStudents() {
        return jdbcTemplate.queryForList(
            "SELECT COUNT(*) AS \"Всего студентов\" FROM students"
        );
    }

    /** AVG(grade) — средний балл */
    public List<Map<String, Object>> lr2AvgGrade() {
        return jdbcTemplate.queryForList(
            "SELECT AVG(grade) AS \"Средний балл\" FROM student_courses"
        );
    }

    /** MIN и MAX балл */
    public List<Map<String, Object>> lr2MinMaxGrade() {
        return jdbcTemplate.queryForList(
            "SELECT MIN(grade) AS \"Минимальный балл\", " +
            "MAX(grade) AS \"Максимальный балл\" FROM student_courses"
        );
    }

    /** GROUP BY course_id */
    public List<Map<String, Object>> lr2GroupByCourse() {
        return jdbcTemplate.queryForList(
            "SELECT course_id, COUNT(*) AS \"Количество студентов\" " +
            "FROM student_courses GROUP BY course_id"
        );
    }

    /** HAVING COUNT(*) > 1 */
    public List<Map<String, Object>> lr2Having() {
        return jdbcTemplate.queryForList(
            "SELECT course_id, COUNT(*) AS \"Количество студентов\" " +
            "FROM student_courses GROUP BY course_id HAVING COUNT(*) > 1"
        );
    }

    /** INNER JOIN: студенты и курсы */
    public List<Map<String, Object>> lr2InnerJoin() {
        return jdbcTemplate.queryForList(
            "SELECT s.first_name, s.last_name, c.course_name, sc.grade " +
            "FROM students s " +
            "INNER JOIN student_courses sc ON s.id = sc.student_id " +
            "INNER JOIN courses c ON sc.course_id = c.id"
        );
    }

    /** LEFT JOIN: все студенты и курсы */
    public List<Map<String, Object>> lr2LeftJoin() {
        return jdbcTemplate.queryForList(
            "SELECT s.first_name, s.last_name, c.course_name, sc.grade " +
            "FROM students s " +
            "LEFT JOIN student_courses sc ON s.id = sc.student_id " +
            "LEFT JOIN courses c ON sc.course_id = c.id"
        );
    }

    /** Подзапрос: студенты на курсе «Базы данных» */
    public List<Map<String, Object>> lr2SubqueryCourse() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students WHERE id IN (" +
            "  SELECT student_id FROM student_courses WHERE course_id = (" +
            "    SELECT id FROM courses WHERE course_name = 'Базы данных'" +
            "  )" +
            ")"
        );
    }

    // ЛР 3: Сложные запросы и представления

    /** Сложный JOIN: студенты, курсы и преподаватели (три таблицы) */
    public List<Map<String, Object>> lr3ComplexJoin() {
        return jdbcTemplate.queryForList(
            "SELECT s.first_name AS \"Имя студента\", s.last_name AS \"Фамилия студента\", " +
            "c.course_name AS \"Название курса\", " +
            "t.first_name AS \"Имя преподавателя\", t.last_name AS \"Фамилия преподавателя\", " +
            "sc.grade AS \"Оценка\" " +
            "FROM students s " +
            "INNER JOIN student_courses sc ON s.id = sc.student_id " +
            "INNER JOIN courses c ON sc.course_id = c.id " +
            "LEFT JOIN teachers t ON c.teacher_id = t.id " +
            "ORDER BY s.last_name, c.course_name"
        );
    }

    /** Скалярный подзапрос: средний балл каждого студента */
    public List<Map<String, Object>> lr3ScalarSubquery() {
        return jdbcTemplate.queryForList(
            "SELECT s.first_name, s.last_name, " +
            "(SELECT AVG(grade) FROM student_courses WHERE student_id = s.id) AS \"Средний балл\" " +
            "FROM students s"
        );
    }

    /** Подзапрос в HAVING: студенты со средним баллом выше общего среднего */
    public List<Map<String, Object>> lr3SubqueryHaving() {
        return jdbcTemplate.queryForList(
            "SELECT s.first_name, s.last_name, AVG(sc.grade) AS \"Средний балл\" " +
            "FROM students s " +
            "INNER JOIN student_courses sc ON s.id = sc.student_id " +
            "GROUP BY s.id, s.first_name, s.last_name " +
            "HAVING AVG(sc.grade) > (SELECT AVG(grade) FROM student_courses)"
        );
    }

    /** EXISTS: студенты, записанные хотя бы на один курс */
    public List<Map<String, Object>> lr3Exists() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM students s WHERE EXISTS (" +
            "  SELECT 1 FROM student_courses sc WHERE sc.student_id = s.id" +
            ")"
        );
    }

    /** Представление student_courses_view */
    public List<Map<String, Object>> lr3ViewStudentCourses() {
        return jdbcTemplate.queryForList("SELECT * FROM student_courses_view");
    }

    /** Представление student_statistics (средний/мин/макс балл) */
    public List<Map<String, Object>> lr3ViewStudentStatistics() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM student_statistics ORDER BY \"Средний балл\" DESC NULLS LAST"
        );
    }

    // OLAP-куб «Успеваемость»

    public List<Map<String, Object>> olapListCourses() {
        return jdbcTemplate.queryForList(
            "SELECT id, course_name AS \"Название\" FROM courses ORDER BY course_name"
        );
    }

    public List<Map<String, Object>> olapListStudents() {
        return jdbcTemplate.queryForList(
            "SELECT id, (first_name || ' ' || last_name) AS \"Студент\" " +
            "FROM students ORDER BY last_name, first_name"
        );
    }

    public List<Map<String, Object>> olapRollupByCourse() {
        return jdbcTemplate.queryForList(
            "SELECT c.course_name AS \"Курс\", " +
            "COUNT(*) AS \"Записей\", " +
            "ROUND(AVG(sc.grade)::numeric, 2) AS \"Средний балл\", " +
            "MIN(sc.grade) AS \"Мин\", " +
            "MAX(sc.grade) AS \"Макс\" " +
            "FROM student_courses sc " +
            "JOIN courses c ON sc.course_id = c.id " +
            "GROUP BY c.id, c.course_name ORDER BY c.course_name"
        );
    }

    /** Roll-up по студенту: агрегация по каждому студенту */
    public List<Map<String, Object>> olapRollupByStudent() {
        return jdbcTemplate.queryForList(
            "SELECT (s.first_name || ' ' || s.last_name) AS \"Студент\", " +
            "COUNT(*) AS \"Курсов\", " +
            "ROUND(AVG(sc.grade)::numeric, 2) AS \"Средний балл\", " +
            "MIN(sc.grade) AS \"Мин\", " +
            "MAX(sc.grade) AS \"Макс\" " +
            "FROM student_courses sc " +
            "JOIN students s ON sc.student_id = s.id " +
            "GROUP BY s.id, s.first_name, s.last_name ORDER BY s.last_name, s.first_name"
        );
    }

    /** Roll-up по году: агрегация по году записи на курс */
    public List<Map<String, Object>> olapRollupByYear() {
        return jdbcTemplate.queryForList(
            "SELECT EXTRACT(YEAR FROM sc.enrollment_date)::int AS \"Год\", " +
            "COUNT(*) AS \"Записей\", " +
            "ROUND(AVG(sc.grade)::numeric, 2) AS \"Средний балл\" " +
            "FROM student_courses sc " +
            "GROUP BY EXTRACT(YEAR FROM sc.enrollment_date) ORDER BY 1"
        );
    }

    /** Срез по курсу: список студентов и оценок по выбранному курсу */
    public List<Map<String, Object>> olapSliceByCourse(int courseId) {
        return jdbcTemplate.queryForList(
            "SELECT (s.first_name || ' ' || s.last_name) AS \"Студент\", " +
            "sc.grade AS \"Оценка\", " +
            "sc.enrollment_date AS \"Дата записи\" " +
            "FROM student_courses sc " +
            "JOIN students s ON sc.student_id = s.id " +
            "WHERE sc.course_id = ? ORDER BY sc.grade DESC",
            courseId
        );
    }

    /** Срез по студенту: список курсов и оценок выбранного студента */
    public List<Map<String, Object>> olapSliceByStudent(int studentId) {
        return jdbcTemplate.queryForList(
            "SELECT c.course_name AS \"Курс\", " +
            "sc.grade AS \"Оценка\", " +
            "sc.enrollment_date AS \"Дата записи\" " +
            "FROM student_courses sc " +
            "JOIN courses c ON sc.course_id = c.id " +
            "WHERE sc.student_id = ? ORDER BY c.course_name",
            studentId
        );
    }

    /** Грань куба Курс × Студент: все пары с оценкой и датой */
    public List<Map<String, Object>> olapCubeCourseStudent() {
        return jdbcTemplate.queryForList(
            "SELECT c.course_name AS \"Курс\", " +
            "(s.first_name || ' ' || s.last_name) AS \"Студент\", " +
            "sc.grade AS \"Оценка\", " +
            "sc.enrollment_date AS \"Дата\" " +
            "FROM student_courses sc " +
            "JOIN courses c  ON sc.course_id  = c.id " +
            "JOIN students s ON sc.student_id = s.id " +
            "ORDER BY c.course_name, s.last_name"
        );
    }
}
