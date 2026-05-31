package com.example.realestate.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnector {
    private final String dataBaseUrl;
    private final String dataBaseUser;
    private final String dataBasePassword;

    // Конструктор приймає назву файлу бази даних
    public DataBaseConnector(String dataBaseName) {
        // База даних буде створюватися як локальний файл у корені проєкту
        this.dataBaseUrl = "jdbc:h2:file:./" + dataBaseName;
        this.dataBaseUser = "admin";
        this.dataBasePassword = "";
    }

    // Метод, який відкриває і повертає з'єднання
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(dataBaseUrl, dataBaseUser, dataBasePassword);
    }
}