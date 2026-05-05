package com.dao;

import java.sql.*;

public class Connexion {

    private static Connection connexion = null;

    private static void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/SMI2020";
            String user = "root";
            String password = "hicham";

            connexion = DriverManager.getConnection(url, user, password);

            System.out.println("Connexion bien établie ...");
        } catch (Exception ex) {
            System.out.println("Probleme de connexion ..." + ex.getMessage());
        }
    }

    public static Connection getConnexion() {
        if (connexion == null) {
            connect();
        }

        return connexion;
    }
}
