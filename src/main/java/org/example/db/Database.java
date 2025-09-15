package org.example.db;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;


public class Database {
    private static final Properties props = new Properties();

    static {
        try (InputStream in = Database.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) throw new RuntimeException("No se encontraron propiedades");
            props.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Error cargando configuración", e);
        }
    }
    public static Connection getConnection() {
        try {
            String host = props.getProperty("db.host");
            String port = props.getProperty("db.port", "5432");
            String db = props.getProperty("db.name", "postgres");
            String user = props.getProperty("db.user");
            String pass = props.getProperty("db.password");
            String ssl = props.getProperty("db.sslmode", "require");
            String extra = props.getProperty("db.extra", "");

            String url = String.format("jdbc:postgresql://%s:%s/%s?sslmode=%s", host, port, db, ssl);
            if (!extra.isBlank()) url += "&" + extra;

            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo abrir la conexión", e);
        }
    }
}