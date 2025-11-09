package com.anitha.carrental.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DbConfig {
    private static final Properties props = new Properties();

    static {
        try (InputStream in = DbConfig.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) throw new RuntimeException("db.properties not found");
            props.load(in);
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            throw new RuntimeException("Failed to load DB config", e);
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.pass")
            );
        } catch (Exception e) {
            throw new RuntimeException("Could not get DB connection", e);
        }
    }

    public static boolean isAutoCommit() {
        return Boolean.parseBoolean(props.getProperty("db.autoCommit", "true"));
    }
}