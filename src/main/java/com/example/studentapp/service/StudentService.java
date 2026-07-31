package com.example.studentapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentapp.model.Student;
import com.example.studentapp.repository.StudentRepository;

@Service
public class StudentService {


@Autowired
private StudentRepository repo;

public Student saveStudent(Student student) {
    return repo.save(student);
}

public List<Student> getAllStudents() {
    return repo.findAll();
}

public Student updateStudent(Student student) {
    return repo.save(student);
}

public void deleteStudent(int id) {
    repo.deleteById(id);
}


}
