package com.university;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtil {

    private static final String URL = System.getenv().getOrDefault(
            "UNIVERSITY_DB_URL", "jdbc:mysql://localhost:3306/university_db");
    private static final String USER = System.getenv().getOrDefault(
            "UNIVERSITY_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault(
            "UNIVERSITY_DB_PASSWORD", "YOUR_MYSQL_PASSWORD");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("CREATE TABLE IF NOT EXISTS programs ("
                    + "program_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "program_name VARCHAR(100) NOT NULL, "
                    + "required_units INT NOT NULL)");

            stmt.execute("CREATE TABLE IF NOT EXISTS students ("
                    + "student_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "registration_number VARCHAR(20) UNIQUE NOT NULL, "
                    + "first_name VARCHAR(50) NOT NULL, "
                    + "last_name VARCHAR(50) NOT NULL, "
                    + "email VARCHAR(100) UNIQUE NOT NULL, "
                    + "program_id INT, "
                    + "FOREIGN KEY (program_id) REFERENCES programs(program_id))");

            try (ResultSet rs =
                         stmt.executeQuery("SELECT COUNT(*) FROM programs")) {

                rs.next();

                if (rs.getInt(1) == 0) {
                    stmt.executeUpdate(
                            "INSERT INTO programs (program_name, required_units) "
                            + "VALUES "
                            + "('Bachelor of Computer Science', 56), "
                            + "('Diploma in IT', 24)"
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Database initialization failed: "
                    + e.getMessage());
        }
    }
}
