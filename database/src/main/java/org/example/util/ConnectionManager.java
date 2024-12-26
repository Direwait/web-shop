package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionManager {
    private static final String URL_KEY = "db.url";
    private static final String PASSWORD_KEY = "db.username";
    private static final String USERNAME_KEY = "db.password";

    static {
        loadDriver();
    }

    private ConnectionManager() {
    }

    public static void loadDriver() {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("PostgreSQL Driver not found", e);
        }
    }

    public static Connection open() {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres?user=postgres&password=22666"
/*
                    PropertyUtil.get(URL_KEY),
                    PropertyUtil.get(PASSWORD_KEY),
                    PropertyUtil.get(USERNAME_KEY)
*/
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
