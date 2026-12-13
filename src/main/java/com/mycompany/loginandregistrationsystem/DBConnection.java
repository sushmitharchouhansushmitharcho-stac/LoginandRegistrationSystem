package com.mycompany.loginandregistrationsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.io.InputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() {

        Properties properties = new Properties();

        try (InputStream input = DBConnection.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (input == null) {
                throw new FileNotFoundException(
                        "db.properties not found in src/main/resources!"
                );
            }

            properties.load(input);

            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.username");
            String password = properties.getProperty("db.password");

            if (url == null || user == null || password == null) {
                throw new IllegalArgumentException(
                        "Missing database configuration!"
                );
            }

            Connection con = DriverManager.getConnection(
                    url, user, password
            );

            System.out.println("Database Connected Successfully!");

            return con;

        } catch (Exception e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

            return null;
        }
    }
}
