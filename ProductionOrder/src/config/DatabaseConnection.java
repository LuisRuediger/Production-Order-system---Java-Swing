package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    public static final String PATH = "jdbc:postgresql://localhost:5432/production_order_db";
    public static final String USER = "postgres";
    public static final String PASSWORD = "postgres";

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(PATH, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
