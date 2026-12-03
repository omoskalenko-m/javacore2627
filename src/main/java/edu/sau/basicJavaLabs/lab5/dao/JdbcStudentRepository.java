package edu.sau.basicJavaLabs.lab5.dao;

import edu.sau.basicJavaLabs.lab5.db.ConnectionFactory;
import edu.sau.basicJavaLabs.lab5.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcStudentRepository implements StudentRepository {
    private static final String SELECT_BY_MONTH =
            "SELECT id, last_name, first_name, middle_name, birth_date, grade_book_number "
            + "FROM student WHERE MONTH(birth_date) = ? ORDER BY DAY_OF_MONTH(birth_date)";

    private static final String COUNT_ALL = "SELECT COUNT(*) FROM student";

    private final ConnectionFactory connectionFactory;

    public JdbcStudentRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public List<Student> findByBirthMonth(int month) throws SQLException {
        List<Student> students = new ArrayList<>();
        try (Connection connection = connectionFactory.open();
             PreparedStatement ps = connection.prepareStatement(SELECT_BY_MONTH)) {
            ps.setInt(1, month);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    students.add(new Student(
                            rs.getInt("id"),
                            rs.getString("last_name"),
                            rs.getString("first_name"),
                            rs.getString("middle_name"),
                            rs.getDate("birth_date").toLocalDate(),
                            rs.getString("grade_book_number")
                    ));
                }
            }
        }
        return students;
    }

    @Override
    public int countAll() throws SQLException {
        try (Connection connection = connectionFactory.open();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(COUNT_ALL)) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }
}
