package edu.sau.basicJavaLabs.lab5.dao;

import edu.sau.basicJavaLabs.lab5.model.Student;
import java.sql.SQLException;
import java.util.List;

public interface StudentRepository {
    List<Student> findByBirthMonth(int month) throws SQLException;
    int countAll() throws SQLException;
}
