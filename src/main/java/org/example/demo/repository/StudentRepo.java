package org.example.demo.repository;

import org.example.demo.model.StudentDao;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepo {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(StudentDao student) {
        String sql = "INSERT INTO STUDENT (NAME, ADDRESS, MATH, SCIENCE, ENGLISH, HINDI, TOTAL, PERCENTAGE) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                student.getName(),
                student.getAddress(),
                student.getMath(),
                student.getScience(),
                student.getEnglish(),
                student.getHindi(),
                student.getTotal(),
                student.getPercentage());
    }

}
