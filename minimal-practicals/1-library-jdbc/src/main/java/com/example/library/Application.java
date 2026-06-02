package com.example.library;

import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;

public class Application {
    private static final String URL = "jdbc:h2:mem:library_db;DB_CLOSE_DELAY=-1;MODE=MySQL";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        initializeDatabase();
        runMenu();
    }

    private static void initializeDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS books (id INT AUTO_INCREMENT PRIMARY KEY, title VARCHAR(255), author VARCHAR(255))");
            stmt.execute("CREATE TABLE IF NOT EXISTS members (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255), email VARCHAR(255) UNIQUE)");
            stmt.execute("CREATE TABLE IF NOT EXISTS transactions (id INT AUTO_INCREMENT PRIMARY KEY, book_id INT, member_id INT, issue_date DATE, return_date DATE)");
            System.out.println("[Database Setup] Tables created successfully.");
        } catch (SQLException e) {
            System.err.println("Setup error: " + e.getMessage());
        }
    }

    private static void runMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== LIBRARY MENU ===");
            System.out.println("1. Add Book       2. View Books      3. Add Member");
            System.out.println("4. Issue Book     5. View Tx Logs    0. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter Author: ");
                        String author = scanner.nextLine();
                        executeWrite("INSERT INTO books (title, author) VALUES (?, ?)", title, author);
                        break;
                    case 2:
                        queryAndPrint("SELECT * FROM books", "ID", "title", "author");
                        break;
                    case 3:
                        System.out.print("Enter Member Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();
                        executeWrite("INSERT INTO members (name, email) VALUES (?, ?)", name, email);
                        break;
                    case 4:
                        System.out.print("Enter Book ID: ");
                        int bId = scanner.nextInt();
                        System.out.print("Enter Member ID: ");
                        int mId = scanner.nextInt();
                        executeWrite("INSERT INTO transactions (book_id, member_id, issue_date) VALUES (?, ?, ?)", 
                                     bId, mId, Date.valueOf(LocalDate.now()));
                        break;
                    case 5:
                        queryAndPrint("SELECT t.id, b.title, m.name, t.issue_date FROM transactions t JOIN books b ON t.book_id = b.id JOIN members m ON t.member_id = m.id", 
                                      "ID", "TITLE", "NAME", "ISSUE_DATE");
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        System.exit(0);
                }
            } catch (SQLException e) {
                System.err.println("Operation failed: " + e.getMessage());
            }
        }
    }

    private static void executeWrite(String sql, Object... params) throws SQLException {
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }
            pstmt.executeUpdate();
            System.out.println("Successful!");
        }
    }

    private static void queryAndPrint(String sql, String... columnLabels) throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- Results ---");
            while (rs.next()) {
                StringBuilder row = new StringBuilder();
                for (String label : columnLabels) {
                    row.append(label).append(": ").append(rs.getObject(label)).append(" | ");
                }
                System.out.println(row);
            }
        }
    }
}
