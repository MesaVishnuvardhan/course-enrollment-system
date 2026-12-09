package com.example.Course_enrollment;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity 
@Table (
        name = "enrollment",
        uniqueConstraints = @UniqueConstraint(
            columnNames = {"student_id" , "course_id"}
        )
)
public class Enrollment {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne(optional =  false)
    @JoinColumn(name = "student_id" , nullable = false)
    private  Student student;

    @ManyToOne (optional = false)
    @JoinColumn (name = "course_id" , nullable = false)
    private Course course;

    public Enrollment(){

    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
    

}
