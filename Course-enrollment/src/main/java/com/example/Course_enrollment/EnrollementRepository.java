package com.example.Course_enrollment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollementRepository extends JpaRepository<Enrollment, Long>{
    List<Enrollment> findByStudent_Id(Long studentId);

    List<Enrollment> findByCourse_Id(Long courseId);

    boolean existsByStudent_IdAndCourse_Id(Long studentId , Long courseId);

    boolean existsByStudent_Id(Long studentId);
    boolean existsByCourse_Id(Long courseId);

    

}
