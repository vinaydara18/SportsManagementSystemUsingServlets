package com.codegnan.factories;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

	private static final String URL =
		    "jdbc:mysql://localhost:3306/sports_db";

    private static final String user = "root";
    private static final String password = "VinayD@18";

    public static Connection getConnection()
            throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, user, password);
    }
}
