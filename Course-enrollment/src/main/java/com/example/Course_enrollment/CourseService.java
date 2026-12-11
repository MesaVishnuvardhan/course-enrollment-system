package com.example.Course_enrollment;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CourseService {

    private final EnrollementRepository enrollementRepository;
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository, EnrollementRepository enrollementRepository){
        this.courseRepository = courseRepository;
        this.enrollementRepository = enrollementRepository;
    }

    public Course addCourse(Course course){
        return courseRepository.save(course);   
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }
    public Course getCourseById(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Course not found"
                        ));
    }
    public Course updateCourse(Long courseId, Course updateCourse){
        return courseRepository.findById(courseId).map(existingCourse -> {
            existingCourse.setTitle(existingCourse.getTitle());
            return courseRepository.save(updateCourse);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
    }

    public void deleteCourse(Long courseId){
        Course course = courseRepository.findById(courseId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
            "Course not found"
        ));
        

        if(enrollementRepository.existsByCourse_Id(courseId)){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Cannot delete Student with existing enrollment"
            );
        }
        courseRepository.delete(course);
    }
}
