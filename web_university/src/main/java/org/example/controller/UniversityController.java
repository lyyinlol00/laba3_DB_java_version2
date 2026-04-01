package org.example.controller;

import org.example.service.QueryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class UniversityController {

    private final QueryService queryService;

    public UniversityController(QueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/lr2")
    public String lr2Index() {
        return "lr2/index";
    }

    @GetMapping("/lr3")
    public String lr3Index() {
        return "lr3/index";
    }

    @GetMapping("/query")
    public String runQuery(
            @RequestParam("id") String id,
            @RequestParam(value = "title", required = false) String title,
            Model model) {

        List<Map<String, Object>> rows = runQueryById(id);

        model.addAttribute("title", title != null ? title : id);
        fillModel(model, rows);
        return "result";
    }

    @GetMapping("/olap")
    public String olapIndex(Model model) {
        model.addAttribute("courses",  queryService.olapListCourses());
        model.addAttribute("students", queryService.olapListStudents());
        return "olap/index";
    }

    @GetMapping("/olap/query")
    public String olapQuery(
            @RequestParam("view") String view,
            @RequestParam(value = "courseId",  required = false) Integer courseId,
            @RequestParam(value = "studentId", required = false) Integer studentId,
            Model model) {

        List<Map<String, Object>> rows;
        String title;

        switch (view) {
            case "rollup_course" -> {
                rows  = queryService.olapRollupByCourse();
                title = "OLAP: Roll-up по курсу";
            }
            case "rollup_student" -> {
                rows  = queryService.olapRollupByStudent();
                title = "OLAP: Roll-up по студенту";
            }
            case "rollup_year" -> {
                rows  = queryService.olapRollupByYear();
                title = "OLAP: Roll-up по году";
            }
            case "slice_course" -> {
                rows  = courseId != null ? queryService.olapSliceByCourse(courseId) : List.of();
                title = "OLAP: Срез по курсу";
            }
            case "slice_student" -> {
                rows  = studentId != null ? queryService.olapSliceByStudent(studentId) : List.of();
                title = "OLAP: Срез по студенту";
            }
            case "cube_course_student" -> {
                rows  = queryService.olapCubeCourseStudent();
                title = "OLAP: Курс × Студент";
            }
            default -> {
                rows  = List.of();
                title = "OLAP";
            }
        }

        model.addAttribute("title", title);
        fillModel(model, rows);
        return "result";
    }

    private void fillModel(Model model, List<Map<String, Object>> rows) {
        if (rows.isEmpty()) {
            model.addAttribute("columns",   List.<String>of());
            model.addAttribute("tableRows", List.<List<Object>>of());
        } else {
            Map<String, Object> first   = rows.get(0);
            List<String>        columns = new ArrayList<>(first.keySet());

            List<List<Object>> tableRows = new ArrayList<>();
            for (Map<String, Object> row : rows) {
                List<Object> values = new ArrayList<>();
                for (String col : columns) {
                    values.add(row.get(col));
                }
                tableRows.add(values);
            }

            model.addAttribute("columns",   columns);
            model.addAttribute("tableRows", tableRows);
        }
    }

    private List<Map<String, Object>> runQueryById(String id) {
        return switch (id) {
            case "lr2_all_students" -> queryService.lr2AllStudents();
            case "lr2_columns_aliases"-> queryService.lr2ColumnsAndAliases();
            case "lr2_where_name" -> queryService.lr2WhereByName();
            case "lr2_where_enrollment"-> queryService.lr2WhereEnrollmentDate();
            case "lr2_where_between"-> queryService.lr2WhereBetween();
            case "lr2_where_in"-> queryService.lr2WhereIn();
            case "lr2_where_like"-> queryService.lr2WhereLike();
            case "lr2_order_lastname"-> queryService.lr2OrderByLastName();
            case "lr2_order_enrollment_desc"-> queryService.lr2OrderByEnrollmentDesc();
            case "lr2_limit_offset"-> queryService.lr2LimitOffset();
            case "lr2_count"-> queryService.lr2CountStudents();
            case "lr2_avg_grade"-> queryService.lr2AvgGrade();
            case "lr2_min_max_grade"-> queryService.lr2MinMaxGrade();
            case "lr2_group_by"-> queryService.lr2GroupByCourse();
            case "lr2_having"-> queryService.lr2Having();
            case "lr2_inner_join"-> queryService.lr2InnerJoin();
            case "lr2_left_join"-> queryService.lr2LeftJoin();
            case "lr2_subquery"-> queryService.lr2SubqueryCourse();
            case "lr3_complex_join"-> queryService.lr3ComplexJoin();
            case "lr3_scalar_subquery"-> queryService.lr3ScalarSubquery();
            case "lr3_subquery_having"-> queryService.lr3SubqueryHaving();
            case "lr3_exists" -> queryService.lr3Exists();
            case "lr3_view_courses"-> queryService.lr3ViewStudentCourses();
            case "lr3_view_statistics"-> queryService.lr3ViewStudentStatistics();
            default -> List.of();
        };
    }
}
