package org.example;

import java.sql.*;

// TIP To <b>Run</b> code, press <shortcut actionId="Run"/>
// or click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/my_db";
        String username = "postgres";
        String password = "A1@dgjmptxw";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);

            Statement stmt = conn.createStatement(); // c'est pour executer des requettes
            ResultSet rs = stmt.executeQuery("select 1"); // envoie la requete et recuperes les resultats

            if (rs.next()) {
                System.out.println("Test success : " + rs.getInt(1));
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

