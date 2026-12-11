package com.example.Course_enrollment;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollementRepository enrollementRepository;

    public EnrollmentService(StudentRepository studentRepository ,CourseRepository courseRepository ,EnrollementRepository enrollementRepository ){
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollementRepository = enrollementRepository;
    }
    public Enrollment enrollStudent(Long studentId, Long courseId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Student not found"));
    
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Course not found"));
    
        // Checking is Student is already enrolled 
        if (enrollementRepository.existsByStudent_IdAndCourse_Id(studentId, courseId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Student is already enrolled in this course"
            );
        }
    
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
    
        return enrollementRepository.save(enrollment);
    }

    public List<Enrollment> getEnrollmentsByStudentId(Long studentId) {
        return enrollementRepository.findByStudent_Id(studentId);
    }

    public List<Enrollment> getEnrollmentsByCourseId(Long courseId) {
        return enrollementRepository.findByCourse_Id(courseId);
    }

    public void cancleEnrollement(Long enrollementId){
        Enrollment enrollement = enrollementRepository.findById(enrollementId)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Enrollement is not found"
        ));

        enrollementRepository.delete(enrollement);
    }

}
