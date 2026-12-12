
package jdbcpracticals;

import java.sql.*;
import java.util.Scanner;

public class Practical28_30 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.print("Enter MySQL Password: ");
            String password = sc.nextLine();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/",
                "root", password
            );

            Statement stmt = con.createStatement();

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS college");
            stmt.executeUpdate("USE college");

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Student (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50), " +
                "course VARCHAR(50), " +
                "marks DOUBLE)"
            );

            // INSERT
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            int rows = stmt.executeUpdate(
                "INSERT INTO Student VALUES (" +
                id + ", '" + name.replace("'", "''") +
                "', '" + course.replace("'", "''") +
                "', " + marks + ")"
            );

            System.out.println("Rows Inserted: " + rows);

            // SELECT
            ResultSet rs = stmt.executeQuery(
                "SELECT * FROM Student"
            );

            System.out.println("\nStudent Records:");
            System.out.println("ID\tName\tCourse\tMarks");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("name") + "\t" +
                    rs.getString("course") + "\t" +
                    rs.getDouble("marks")
                );
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
