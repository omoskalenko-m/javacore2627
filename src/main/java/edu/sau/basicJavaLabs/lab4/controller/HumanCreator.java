package edu.sau.basicJavaLabs.lab4.controller;

import edu.sau.basicJavaLabs.lab4.model.Human;
import edu.sau.basicJavaLabs.lab4.model.Sex;
import java.util.Random;

public class HumanCreator {
    private static final String[] LAST_NAMES = {
            "Москаленко", "Коваленко", "Шевченко", "Бондаренко", "Ткаченко", "Кравченко",
            "Мельник", "Савченко", "Руденко", "Клименко", "Павленко", "Литвиненко"
    };
    private static final String[] MALE_NAMES = {
            "Олексій", "Максим", "Андрій", "Дмитро", "Богдан", "Євген", "Роман", "Іван"
    };
    private static final String[] FEMALE_NAMES = {
            "Ірина", "Олена", "Анна", "Катерина", "Софія", "Юлія", "Марія", "Наталія"
    };
    private static final String[] FATHER_NAMES = {
            "Микола", "Олександр", "Сергій", "Володимир", "Ігор", "Василь"
    };

    private final Random random;

    public HumanCreator(Random random) { this.random = random; }

    public Human create() {
        Sex sex = random.nextBoolean() ? Sex.MALE : Sex.FEMALE;
        String firstName = pick(sex == Sex.MALE ? MALE_NAMES : FEMALE_NAMES);
        String lastName = pick(LAST_NAMES);
        String patronymic = buildPatronymic(pick(FATHER_NAMES), sex);
        return new Human(firstName, lastName, patronymic, sex);
    }

    private String buildPatronymic(String fatherName, Sex sex) {
        return switch (fatherName) {
            case "Микола" -> sex == Sex.MALE ? "Миколайович" : "Миколаївна";
            case "Сергій" -> sex == Sex.MALE ? "Сергійович" : "Сергіївна";
            case "Ігор" -> sex == Sex.MALE ? "Ігорович" : "Ігорівна";
            case "Василь" -> sex == Sex.MALE ? "Васильович" : "Василівна";
            default -> fatherName + (sex == Sex.MALE ? "ович" : "івна");
        };
    }

    private String pick(String[] values) {
        return values[random.nextInt(values.length)];
    }
}
