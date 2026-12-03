package edu.sau.basicJavaLabs.lab4;

import edu.sau.basicJavaLabs.lab4.controller.UniversityCreator;
import edu.sau.basicJavaLabs.lab4.json.JsonManager;
import edu.sau.basicJavaLabs.lab4.model.University;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class JsonManagerTest {
    private static final int SUBUNITS_COUNT = 2;

    @TempDir
    Path tempDir;

    private JsonManager jsonManager;
    private University oldUniversity;

    @BeforeEach
    void setUp() {
        jsonManager = new JsonManager();
        oldUniversity = new UniversityCreator(SUBUNITS_COUNT, SUBUNITS_COUNT, SUBUNITS_COUNT, SUBUNITS_COUNT)
                .create("Тестовий університет");
    }

    @Test
    void restoredUniversityEqualsOriginal() throws IOException {
        File file = tempDir.resolve("university.json").toFile();
        jsonManager.writeToFile(oldUniversity, file);

        University newUniversity = jsonManager.readFromFile(file);

        assertTrue(file.length() > 0, "JSON-файл не повинен бути порожнім");
        assertNotSame(oldUniversity, newUniversity);
        assertEquals(oldUniversity, newUniversity);
        assertTrue(oldUniversity.equals(newUniversity));
    }
}
