package com.bloodbank.util;
import java.io.InputStream; import java.sql.Connection; import java.sql.DriverManager; import java.util.Properties;
public class DBConnection {
    private static Connection connection = null;
    public static Connection getConnection() {
        if (connection == null) {
            try {
                Properties props = new Properties();
                try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
                    props.load(in);
                }
                Class.forName(props.getProperty("db.driver"));
                connection = DriverManager.getConnection(
                        props.getProperty("db.url"),
                        props.getProperty("db.username"),
                        props.getProperty("db.password")
                );
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to connect to database", e);
            }
        }
        return connection;
    }
}
