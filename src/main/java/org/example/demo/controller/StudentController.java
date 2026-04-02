package org.example.demo.controller;

import org.example.demo.model.StudentDao;
import org.example.demo.repository.StudentRepo;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepo repository;

    public StudentController(StudentRepo repository) {
        this.repository = repository;
    }

    @PostMapping("/add")
    public String addStudent(@RequestBody StudentDao student) {
        int total = student.getMath() + student.getScience() + student.getEnglish() + student.getHindi();
        double percentage = total / 4.0;

        student.setTotal(total);
        student.setPercentage(percentage);

        repository.save(student);
        return "Student record inserted successfully!";
    }
}
