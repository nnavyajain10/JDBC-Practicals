
package jdbcpracticals;

import java.sql.*;
import java.util.Scanner;

public class Practical47_49 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.print("Enter MySQL Password: ");
            String password = sc.nextLine();

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root", password
            );

            Statement stmt = con.createStatement();

            // Create Accounts table
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Accounts (" +
                "account_id INT PRIMARY KEY, " +
                "balance DOUBLE)"
            );

            // Insert sample accounts
            stmt.executeUpdate(
                "INSERT IGNORE INTO Accounts VALUES (1, 10000)"
            );

            stmt.executeUpdate(
                "INSERT IGNORE INTO Accounts VALUES (2, 5000)"
            );

            // Start transaction
            con.setAutoCommit(false);

            System.out.print("Enter Sender Account ID: ");
            int sender = sc.nextInt();

            System.out.print("Enter Receiver Account ID: ");
            int receiver = sc.nextInt();

            System.out.print("Enter Amount to Transfer: ");
            double amount = sc.nextDouble();

            if (amount <= 0) {
                throw new SQLException("Amount must be greater than zero");
            }

            // Deduct amount from sender
            PreparedStatement ps = con.prepareStatement(
                "UPDATE Accounts SET balance = balance - ? " +
                "WHERE account_id = ? AND balance >= ?"
            );

            ps.setDouble(1, amount);
            ps.setInt(2, sender);
            ps.setDouble(3, amount);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException(
                    "Sender account not found or insufficient balance"
                );
            }

            // Add amount to receiver
            ps = con.prepareStatement(
                "UPDATE Accounts SET balance = balance + ? " +
                "WHERE account_id = ?"
            );

            ps.setDouble(1, amount);
            ps.setInt(2, receiver);

            rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException("Receiver account not found");
            }

            // Save transaction
            con.commit();

            System.out.println("Transaction Successful!");
            System.out.println("Amount Transferred: " + amount);

            // Display account balances
            ResultSet rs = stmt.executeQuery(
                "SELECT * FROM Accounts"
            );

            System.out.println("\nAccount Details:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("account_id") + "  " +
                    rs.getDouble("balance")
                );
            }

            rs.close();
            ps.close();
            stmt.close();

        } catch (SQLException e) {

            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("Transaction Rolled Back!");
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println("\nSQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("Error Message: " + e.getMessage());

        } catch (Exception e) {
            System.out.println(e.getMessage());

        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

            sc.close();
        }
    }
}
