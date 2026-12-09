package com.example.Course_enrollment;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EnrollmentController {
    private  final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService){
        this.enrollmentService = enrollmentService;
    }


    @PostMapping("/enrollments")
    public Enrollment enrollStudents(
            @RequestParam Long studentId,
            @RequestParam Long courseId
    ){
        return enrollmentService.enrollStudent(studentId, courseId);
    }
    @GetMapping("/students/{studentId}/enrollments")
    public List<Enrollment> getStudentEnrollments(
        @PathVariable("studentId") Long studentId) {

    return enrollmentService.getEnrollmentsByStudentId(studentId);
    }
    @GetMapping("/courses/{courseId}/enrollments")
    public List<Enrollment> getCourseEnrollments(
            @PathVariable("courseId") Long courseId) {

        return enrollmentService.getEnrollmentsByCourseId(courseId);
    }
}