package se.Lexicon;

import java.sql.*;

public class JDBCCheck {
    private static String URL = "jdbc:mysql://localhost:3306/todoit";
    private static String USER = "root";
    private static String PASSWORD = "root";


    public static void main(String[] args) {
        try (
                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);

                Statement statement = connection.createStatement();
        )
        {
            boolean isValid = connection.isValid(0);
            System.out.println("isValid = " + isValid);
            System.out.println("✅ Database connection established successfully!");

            String Query="Select * from person";
            ResultSet resultSet=statement.executeQuery(Query);


        }catch (SQLException e){
            System.err.println("❌ Error connecting to the database: " + e.getMessage());

        }

    }


}
