package studentmanagementsystem;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static final String CONFIG_FILE = "config.properties";

    public static Connection getConnection() throws SQLException {

        Properties properties = new Properties();

        try (InputStream input =
                Files.newInputStream(Path.of(CONFIG_FILE))) {

            properties.load(input);

        } catch (IOException e) {

            throw new SQLException(
                    "Database configuration file could not be read.", e
            );
        }

        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        if (url == null || user == null || password == null) {
            throw new SQLException(
                    "Database configuration is incomplete."
            );
        }

        return DriverManager.getConnection(url, user, password);
    }
}