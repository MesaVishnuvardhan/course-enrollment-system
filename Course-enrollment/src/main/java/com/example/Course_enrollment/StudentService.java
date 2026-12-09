package com.example.Course_enrollment;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service 
public class StudentService {

    // private final List<Student> students = new ArrayList<>();

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository =studentRepository;
    }
    public Student addStudent(Student student){
        return studentRepository.save(student);
    }
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student getStudentById(Long StudentId){
        return studentRepository.findById(StudentId)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public Student updateStudent(Long studentId, Student updatestudent){
        return studentRepository.findById(studentId)
        .map(existingStudent -> {
            existingStudent.setName(updatestudent.getName());
            existingStudent.setEmail(updatestudent.getEmail());
            existingStudent.setCourseName(updatestudent.getCourseName());
            // existingStudent.setPhone(student.getPhone());
            // existingStudent.setAddress(student.getAddress());
            return studentRepository.save(existingStudent);
        }).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

}
