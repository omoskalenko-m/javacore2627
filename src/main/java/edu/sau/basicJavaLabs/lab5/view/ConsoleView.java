package edu.sau.basicJavaLabs.lab5.view;

import edu.sau.basicJavaLabs.lab5.model.Student;

import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

public class ConsoleView {
    private static final Locale UA = Locale.forLanguageTag("uk-UA");
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final String LINE = "-".repeat(74);

    public void showGreeting(String url, int count) {
        System.out.println("База даних: " + url);
        System.out.println("Кількість студентів у таблиці: " + count);
    }

    public void askMonth() {
        System.out.print("\nВведіть номер місяця народження (1-12, 0 - вихід): ");
    }

    public void showStudents(Month month, List<Student> students) {
        String monthName = month.getDisplayName(TextStyle.FULL_STANDALONE, UA);
        if (students.isEmpty()) {
            System.out.println("Немає студентів, народжених у місяці: " + monthName);
            return;
        }
        System.out.println("Народилися у місяці \"" + monthName + "\": " + students.size());
        System.out.println(LINE);
        System.out.printf("%-3s | %-34s | %-10s | %s%n", "ID", "Прізвище, ім'я, по батькові", "Дата нар.", "Залікова");
        System.out.println(LINE);
        for (Student s : students) {
            System.out.printf("%-3d | %-34s | %-10s | %s%n",
                    s.id(), s.fullName(), s.birthDate().format(DATE_FORMAT), s.gradeBookNumber());
        }
        System.out.println(LINE);
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
