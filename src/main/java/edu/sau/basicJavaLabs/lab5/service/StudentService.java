package edu.sau.basicJavaLabs.lab5.service;

import edu.sau.basicJavaLabs.lab5.dao.StudentRepository;
import edu.sau.basicJavaLabs.lab5.model.Student;

import java.sql.SQLException;
import java.time.Month;
import java.util.List;

public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> findBornIn(Month month) throws SQLException {
        return repository.findByBirthMonth(month.getValue());
    }

    public int countAll() throws SQLException {
        return repository.countAll();
    }
}
