package unit2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.DatabaseMetaData;

public class JDBCDesignAndUsage {
    public static void main(String[] args) {
        // Typical Type 4 Driver Connection String formatting
        String url = "jdbc:mysql://localhost:3306/smc";
        String user = "root";
        String password = "";

        // try-with-resources ensures the connection is automatically closed
        // freeing up database network ports even if an error occurs
        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // Typical Use 1: Verifying Connection
            System.out.println("Connected to database successfully!");

            // Typical Use 2: Retrieving Metadata to understand driver design
            DatabaseMetaData metaData = conn.getMetaData();
            System.out.println("Driver Name: " + metaData.getDriverName());
            System.out.println("Database Product: " + metaData.getDatabaseProductName());




            // Typical Use 3: Transaction Management Setup
            // Disabling auto-commit groups subsequent queries into one transaction
            conn.setAutoCommit(false);

            // ... SQL execution (Statements) would go here ...

            conn.commit(); // Commit the transaction to the database

        } catch (SQLException e) {
            System.err.println("Database operation failed: " + e.getMessage());
        }
    }
}
