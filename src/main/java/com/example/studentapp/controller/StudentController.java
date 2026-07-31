package com.example.studentapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.studentapp.model.Student;
import com.example.studentapp.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {


@Autowired
private StudentService service;

// POST
@PostMapping
public Student addStudent(@RequestBody Student student) {
    return service.saveStudent(student);
}

// GET
@GetMapping
public List<Student> getStudents() {
    return service.getAllStudents();
}

// PUT
@PutMapping
public Student updateStudent(@RequestBody Student student) {
    return service.updateStudent(student);
}

// DELETE
@DeleteMapping("/{id}")
public String deleteStudent(@PathVariable int id) {
    service.deleteStudent(id);
    return "Deleted successfully";
}


}
