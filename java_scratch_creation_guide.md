# Step-by-Step Guide: Writing the Practicals From Scratch in IntelliJ

If you are required to write the code yourself and create the projects from scratch, this guide walks you through setting up a blank project, importing dependencies, and writing the code step-by-step in **IntelliJ IDEA**.

---

## 📚 Project 1: Console Library Management (Pure JDBC) from Scratch

This is a standalone Java application that uses Maven to manage the database driver, but doesn't use Spring Boot.

### Step 1: Create a New Maven Project in IntelliJ
1. Open IntelliJ IDEA.
2. Click **New Project** (or **File > New > Project...**).
3. Configure the settings:
   - **Name:** `library-management`
   - **Build System:** **Maven**
   - **JDK:** Select **Java 17** or **Java 21**.
   - **Add sample code:** Uncheck this.
4. Click **Create**.

### Step 2: Configure `pom.xml` (Add H2 Database Driver)
Open the generated `pom.xml` file in the root of your project, and add the dependency for the H2 database inside the `<dependencies>` tag:

```xml
<dependencies>
    <!-- H2 Database Engine Driver -->
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <version>2.2.224</version>
    </dependency>
</dependencies>
```
*Note: Make sure to click the **Reload Maven** button in IntelliJ to download the H2 driver.*

### Step 3: Write the Database Config (`DatabaseConfig.java`)
1. In the Project pane, navigate to `src/main/java`.
2. Right-click `java` folder > **New > Package** (e.g., `com.library`).
3. Right-click the new package > **New > Java Class** named `DatabaseConfig`.
4. Write the database connection logic:
```java
package com.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    // In-memory H2 URL. DB_CLOSE_DELAY=-1 keeps the database alive as long as the application runs
    private static final String URL = "jdbc:h2:mem:library_db;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
```

### Step 4: Write the Services and Queries (`LibraryService.java`)
1. Create a new Java Class named `LibraryService`.
2. This class is where you write SQL statements and execute them via JDBC. Here is the template to write:
```java
package com.library;

import java.sql.*;

public class LibraryService {
    
    // Create tables dynamically on start
    public void initializeDatabase() {
        String createBooksTable = "CREATE TABLE IF NOT EXISTS books (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "title VARCHAR(255) NOT NULL, " +
                "author VARCHAR(255) NOT NULL)";
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createBooksTable);
            System.out.println("Tables created successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Insert data (PreparedStatement prevents SQL injection)
    public void addBook(String title, String author) {
        String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.executeUpdate();
            System.out.println("Book added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Read data (ResultSet)
    public void viewBooks() {
        String sql = "SELECT * FROM books";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Title: " + rs.getString("title") + 
                                   " | Author: " + rs.getString("author"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
```

### Step 5: Write the Main Loop (`Application.java`)
1. Create a class named `Application`.
2. Write a `main` method that displays a simple text menu and calls the service methods:
```java
package com.library;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        service.initializeDatabase(); // Set up tables

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Add Book  2. View Books  0. Exit");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            if (choice == 1) {
                System.out.print("Enter Title: ");
                String title = scanner.nextLine();
                System.out.print("Enter Author: ");
                String author = scanner.nextLine();
                service.addBook(title, author);
            } else if (choice == 2) {
                service.viewBooks();
            } else {
                break;
            }
        }
    }
}
```

---

## 🌐 Projects 2, 3, & 4: Spring Boot Applications from Scratch

Spring Boot projects are best bootstrapped using the official **Spring Initializr** (which is integrated directly inside IntelliJ IDEA Ultimate, or accessible via web browser for IntelliJ Community users).

### Step 1: Initialize the Project
1. **Using IntelliJ Ultimate:**
   - **File > New > Project...**
   - Choose **Spring Initializr** on the left menu.
2. **Using IntelliJ Community / Web Browser:**
   - Open [start.spring.io](https://start.spring.io/).
3. Configure settings:
   - **Project:** Maven
   - **Language:** Java
   - **Spring Boot version:** Choose a stable 3.x version.
   - **Packaging:** Jar
   - **Java Version:** 17 or 21
4. **Select Dependencies:**
   * **For Practical 2 & 3 (REST API):**
     * **Spring Web** (for building REST endpoints and Tomcat server).
     * **Spring Data JPA** (for database persistence mapping).
     * **H2 Database** (for in-memory database storage).
   * **For Practical 4 (MVC Dashboard):**
     * Add **Thymeleaf** (in addition to Spring Web, Spring Data JPA, and H2).
5. Click **Generate** (on the web, this downloads a zip file which you extract and open in IntelliJ; in IntelliJ Ultimate, it generates the project automatically).

---

### Step 2: Write Entity Classes (Model Creation)
Create a `model` package and write Java classes mapped to database tables using JPA annotations:

```java
package com.example.demo.model;

import jakarta.persistence.*;

@Entity // Marks this class as a database entity table
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment PK
    private Long id;

    private String name;
    private String email;

    // You MUST provide a no-argument constructor for JPA/Hibernate
    public Employee() {}

    // Constructor to quickly initialize
    public Employee(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
```

---

### Step 3: Create Repository Interfaces (Data Access)
Spring Data JPA automatically creates database queries for you. You only need to define a simple interface:

1. Create a `repository` package.
2. Create a Java Interface named `EmployeeRepository`:
```java
package com.example.demo.repository;

import com.example.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // This interface automatically inherits CRUD methods like save(), findAll(), findById(), and deleteById()!
}
```

---

### Step 4: Create Controllers
Depending on whether you are writing a **REST API** (JSON outputs) or a **Web View Application** (HTML rendering):

#### Option A: Write a REST Controller (Practical 3)
```java
package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Tells Spring to return objects directly as JSON response bodies
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    @GetMapping
    public List<Employee> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Employee create(@RequestBody Employee employee) {
        return repository.save(employee);
    }
}
```

#### Option B: Write an MVC View Controller (Practical 4)
```java
package com.example.demo.controller;

import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // Tells Spring to render HTML views instead of JSON
public class WebController {

    @Autowired
    private EmployeeRepository repository;

    @GetMapping("/employees")
    public String viewEmployeesPage(Model model) {
        // Send data list to the HTML template
        model.addAttribute("employeeList", repository.findAll());
        return "employees"; // Looks for "employees.html" in src/main/resources/templates/
    }
}
```

---

### Step 5: Write the HTML Template (Thymeleaf - Practical 4)
If you chose MVC (Option B above), create the web UI:
1. Navigate to `src/main/resources/templates`.
2. Create an HTML file named `employees.html`.
3. Use Thymeleaf attributes (`th:each`, `th:text`) to dynamically render the data sent by the Controller:
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Employee Management Dashboard</title>
</head>
<body>
    <h1>Employee List</h1>
    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
            </tr>
        </thead>
        <tbody>
            <!-- th:each loops through the list we passed in the controller -->
            <tr th:each="emp : ${employeeList}">
                <td th:text="${emp.id}">ID</td>
                <td th:text="${emp.name}">Name</td>
                <td th:text="${emp.email}">Email</td>
            </tr>
        </tbody>
    </table>
</body>
</html>
```
