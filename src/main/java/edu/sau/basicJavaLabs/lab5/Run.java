package edu.sau.basicJavaLabs.lab5;

import edu.sau.basicJavaLabs.lab5.controller.MonthSearchController;
import edu.sau.basicJavaLabs.lab5.dao.JdbcStudentRepository;
import edu.sau.basicJavaLabs.lab5.db.ConnectionFactory;
import edu.sau.basicJavaLabs.lab5.db.SchemaInitializer;
import edu.sau.basicJavaLabs.lab5.service.StudentService;
import edu.sau.basicJavaLabs.lab5.view.ConsoleView;

import java.sql.SQLException;
import java.util.Scanner;

public class Run {
    public static void main(String[] args) {
        ConnectionFactory connectionFactory = new ConnectionFactory();
        ConsoleView view = new ConsoleView();
        StudentService service = new StudentService(new JdbcStudentRepository(connectionFactory));

        try {
            new SchemaInitializer(connectionFactory).run();
            view.showGreeting(connectionFactory.getUrl(), service.countAll());
        } catch (SQLException e) {
            view.showMessage("Не вдалося ініціалізувати базу даних: " + e.getMessage());
            return;
        }

        new MonthSearchController(service, view, new Scanner(System.in)).start();
    }
}
