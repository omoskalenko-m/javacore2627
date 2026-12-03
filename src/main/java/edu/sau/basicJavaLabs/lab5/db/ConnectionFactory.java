package edu.sau.basicJavaLabs.lab5.db;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {
    private static final String CONFIG_FILE = "db.properties";
    private final Properties props = new Properties();

    public ConnectionFactory() {
        try (InputStream in = ConnectionFactory.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (in == null) {
                throw new IllegalStateException("Відсутній файл конфігурації: " + CONFIG_FILE);
            }
            props.load(in);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public Connection open() throws SQLException {
        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password"));
    }

    public String getUrl() { return props.getProperty("db.url"); }
    public String getInitScript() { return props.getProperty("db.init-script"); }
}
