package com.crudoperation.project.controller;

import com.crudoperation.project.model.Student;
import com.crudoperation.project.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
public class StudentController {
    @Autowired
    StudentRepository studentRepo;

    @GetMapping("/student")
    public List<Student> getAllStudentdata() {
        List<Student> list = studentRepo.findAll();
        return list;
    }
    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id) {
        Student student = studentRepo.findById(id).get();
        return student;

    }

    @PostMapping("/create")
    public void createStudent(@RequestBody Student student) {
        studentRepo.save(student);

    }
    @DeleteMapping("/Delete/{id}")
    public void deleteStudentById(@PathVariable int id) {
        studentRepo.deleteById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudentById(@PathVariable int id, @RequestBody Student updatestudent) {
        Optional<Student> existingstudentoptional = studentRepo.findById(id);

        if(existingstudentoptional.isPresent()) {
            Student existingStudent = existingstudentoptional.get();
            existingStudent.setId(updatestudent.getId());
            existingStudent.setFirstname(updatestudent.getFirstname());
            existingStudent.setLastname(updatestudent.getLastname());
            existingStudent.setGroup(updatestudent.getGroup());
            existingStudent.setEmail(updatestudent.getEmail());
            existingStudent.setRollno(updatestudent.getRollno());

            Student savedStudent = studentRepo.save(existingStudent);
            return ResponseEntity.ok(savedStudent);
        } else {
            return ResponseEntity.notFound().build();
        }

    }
}
